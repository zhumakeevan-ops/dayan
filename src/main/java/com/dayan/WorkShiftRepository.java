package com.dayan;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface WorkShiftRepository extends JpaRepository<WorkShift, Long> {
    List<WorkShift> findByStaffIdAndWorkDateBetweenOrderByWorkDateAscStartTimeAsc(
        Long staffId, LocalDate from, LocalDate to);
    List<WorkShift> findByWorkDateBetweenOrderByWorkDateAscStartTimeAsc(
        LocalDate from, LocalDate to);
}
