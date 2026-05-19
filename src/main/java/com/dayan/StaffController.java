package com.dayan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/staff")
@CrossOrigin(origins = "*")
public class StaffController {

    @Autowired
    private StaffRepository staffRepository;

    @GetMapping("/list")
    public List<Staff> getAll() {
        return staffRepository.findAllByOrderByDepartmentAscDisplayOrderAscFullNameAsc();
    }

    @GetMapping("/by-department")
    public List<Staff> getByDepartment(@RequestParam String department) {
        return staffRepository.findByDepartmentOrderByDisplayOrderAscFullNameAsc(department);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String login = body.get("login");
        String password = body.get("password");
        if (login == null || password == null) {
            return ResponseEntity.badRequest().build();
        }
        return staffRepository.findByLogin(login.trim())
            .filter(s -> password.equals(s.getPassword()))
            .map(s -> {
                Map<String, Object> out = new HashMap<>();
                out.put("id", s.getId());
                out.put("fullName", s.getFullName());
                out.put("role", s.getRole());
                out.put("department", s.getDepartment());
                out.put("displayOrder", s.getDisplayOrder());
                return ResponseEntity.ok(out);
            })
            .orElse(ResponseEntity.status(401).build());
    }

    @PostMapping("/add")
    public ResponseEntity<Staff> add(@RequestBody Staff staff) {
        return ResponseEntity.ok(staffRepository.save(staff));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Staff> update(@PathVariable Long id, @RequestBody Staff body) {
        return staffRepository.findById(id)
            .map(s -> {
                s.setFullName(body.getFullName());
                s.setRole(body.getRole());
                s.setDepartment(body.getDepartment());
                s.setBirthYear(body.getBirthYear());
                s.setExperienceYears(body.getExperienceYears());
                s.setGender(body.getGender());
                s.setDisplayOrder(body.getDisplayOrder());
                s.setScrollLayout(body.isScrollLayout());
                s.setTelegramChatId(body.getTelegramChatId());
                return ResponseEntity.ok(staffRepository.save(s));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (!staffRepository.existsById(id)) {
            return ResponseEntity.status(404).body("Сотрудник не найден");
        }
        staffRepository.deleteById(id);
        return ResponseEntity.ok("Удалено");
    }
}