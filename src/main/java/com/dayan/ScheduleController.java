package com.dayan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin(origins = "*")
public class ScheduleController {

    @Autowired
    private ScheduleRepository scheduleRepository;
    @Autowired
    private StaffRepository staffRepository;
    @Autowired
    private HallRepository hallRepository;

    @GetMapping("/list")
    public List<Schedule> getAll() {
        return scheduleRepository.findAll();
    }

    @GetMapping("/by-hall")
    public List<Schedule> byHall(@RequestParam Long hallId) {
        return scheduleRepository.findByHallId(hallId);
    }

    @GetMapping("/by-staff")
    public List<Map<String, Object>> byStaff(@RequestParam Long staffId) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Schedule sch : scheduleRepository.findByStaffId(staffId)) {
            Map<String, Object> row = new HashMap<>();
            row.put("id", sch.getId());
            row.put("staffId", sch.getStaffId());
            row.put("hallId", sch.getHallId());
            row.put("dayOfWeek", sch.getDayOfWeek());
            row.put("shift", sch.getShift());
            hallRepository.findById(sch.getHallId())
                .ifPresent(h -> row.put("hallName", h.getName()));
            result.add(row);
        }
        return result;
    }

    /** Для админки: расписание с именами */
    @GetMapping("/full")
    public List<Map<String, Object>> getFull() {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Schedule sch : scheduleRepository.findAll()) {
            Map<String, Object> row = new HashMap<>();
            row.put("id", sch.getId());
            row.put("staffId", sch.getStaffId());
            row.put("hallId", sch.getHallId());
            row.put("dayOfWeek", sch.getDayOfWeek());
            row.put("shift", sch.getShift());
            staffRepository.findById(sch.getStaffId())
                .ifPresent(s -> row.put("staffName", s.getFullName()));
            hallRepository.findById(sch.getHallId())
                .ifPresent(h -> row.put("hallName", h.getName()));
            result.add(row);
        }
        return result;
    }

    @PostMapping("/add")
    public ResponseEntity<Schedule> add(@RequestBody Schedule schedule) {
        return ResponseEntity.ok(scheduleRepository.save(schedule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (!scheduleRepository.existsById(id)) {
            return ResponseEntity.status(404).body("Запись не найдена");
        }
        scheduleRepository.deleteById(id);
        return ResponseEntity.ok("Удалено");
    }
}
