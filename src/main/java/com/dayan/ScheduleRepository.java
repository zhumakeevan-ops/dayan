package com.dayan;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByHallId(Long hallId);
    List<Schedule> findByStaffId(Long staffId);
    List<Schedule> findByDayOfWeek(String dayOfWeek);
}