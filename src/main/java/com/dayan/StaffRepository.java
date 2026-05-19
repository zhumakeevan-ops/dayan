package com.dayan;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StaffRepository extends JpaRepository<Staff, Long> {
    List<Staff> findByDepartmentOrderByDisplayOrderAscFullNameAsc(String department);
    List<Staff> findAllByOrderByDepartmentAscDisplayOrderAscFullNameAsc();
    java.util.Optional<Staff> findByLogin(String login);
    List<Staff> findByDepartmentAndLoginIsNull(String department);
}