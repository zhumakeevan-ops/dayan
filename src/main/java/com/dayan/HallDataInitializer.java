package com.dayan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HallDataInitializer implements CommandLineRunner {

    @Autowired
    private HallRepository hallRepository;

    @Override
    public void run(String... args) {
        if (hallRepository.count() > 0) return;

        add("Восточная", 16);
        add("Премиум", 16);
        add("Этно", 16);
        add("Хай-тек", 16);
        add("Банкетный зал", 80);
        add("VIP Classic", 35);
        add("Пишпек", 16);
        add("Азия", 16);
        add("Весенний", 16);
        add("Скандинавский", 16);
        add("Дипломат", 20);
        add("Кыргызстан", 25);
        add("Алмаз", 12);
        add("Италия", 12);
        add("Самарканд", 12);
        add("Национальная", 16);
        add("Арабская", 16);
        add("Европа", 18);
        add("Аристократ", 22);
        add("Этно II", 12);
        add("Версаль", 12);
        add("Изумруд", 12);
        add("VIP Classic II", 16);
        add("Прованс", 18);
    }

    private void add(String name, int capacity) {
        Hall h = new Hall();
        h.setName(name);
        h.setCapacity(capacity);
        hallRepository.save(h);
    }
}
