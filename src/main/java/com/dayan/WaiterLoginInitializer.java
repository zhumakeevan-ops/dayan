package com.dayan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class WaiterLoginInitializer implements CommandLineRunner {

    private static final String WAITER_DEPT = "Сервис (Официанты)";

    @Autowired
    private StaffRepository staffRepository;

    @Override
    public void run(String... args) {
        for (Staff s : staffRepository.findByDepartmentAndLoginIsNull(WAITER_DEPT)) {
            int num = s.getDisplayOrder() != null ? s.getDisplayOrder() : s.getId().intValue();
            s.setLogin("waiter" + num);
            s.setPassword("dayan" + num);
            staffRepository.save(s);
        }
    }
}
