package com.dayan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/work-shifts")
@CrossOrigin(origins = "*")
public class WorkShiftController {

    @Autowired
    private WorkShiftRepository workShiftRepository;

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private HallRepository hallRepository;

    @Autowired
    private TelegramService telegramService;

    // Все смены за ближайшие 60 дней
    @GetMapping("/full")
    public List<WorkShift> getAll() {
        LocalDate from = LocalDate.now().minusDays(30);
        LocalDate to = LocalDate.now().plusDays(60);
        return workShiftRepository.findByWorkDateBetweenOrderByWorkDateAscStartTimeAsc(from, to);
    }

    // Смены конкретного официанта за ближайшие 60 дней
    @GetMapping("/my")
    public List<WorkShift> getMy(@RequestParam Long staffId) {
        LocalDate from = LocalDate.now().minusDays(1);
        LocalDate to = LocalDate.now().plusDays(60);
        return workShiftRepository.findByStaffIdAndWorkDateBetweenOrderByWorkDateAscStartTimeAsc(staffId, from, to);
    }

    @PostMapping("/add")
    public ResponseEntity<WorkShift> add(@RequestBody WorkShift shift) {
        WorkShift saved = workShiftRepository.save(shift);

        // Отправить уведомление в Telegram
        try {
            staffRepository.findById(shift.getStaffId()).ifPresent(staff -> {
                if (staff.getTelegramChatId() != null) {
                    String hallName = hallRepository.findById(shift.getHallId())
                            .map(Hall::getName).orElse("Кабинка " + shift.getHallId());
                    telegramService.notifyShiftAdded(
                            staff.getFullName(),
                            hallName,
                            shift.getWorkDate().toString(),
                            shift.getStartTime().toString(),
                            shift.getEndTime().toString(),
                            staff.getTelegramChatId()
                    );
                }
            });
        } catch (Exception e) {
            System.out.println("Ошибка уведомления Telegram: " + e.getMessage());
        }

        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (!workShiftRepository.existsById(id)) {
            return ResponseEntity.status(404).body("Смена не найдена");
        }
        workShiftRepository.deleteById(id);
        return ResponseEntity.ok("Удалено");
    }
}