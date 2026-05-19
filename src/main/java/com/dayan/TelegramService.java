package com.dayan;

import org.springframework.stereotype.Service;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class TelegramService {

    private static final String TOKEN = "8089764518:AAEkdaPaJbvgsXpe_21XqxOPDD7QWtzoSoA";
    private static final String API_URL = "https://api.telegram.org/bot" + TOKEN + "/sendMessage";

    public void sendMessage(Long chatId, String text) {
        if (chatId == null) return;
        try {
            String encodedText = URLEncoder.encode(text, StandardCharsets.UTF_8);
            String urlStr = API_URL + "?chat_id=" + chatId + "&text=" + encodedText + "&parse_mode=HTML";
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.getResponseCode(); // отправить запрос
            conn.disconnect();
        } catch (Exception e) {
            System.out.println("Telegram ошибка: " + e.getMessage());
        }
    }

    public void notifyShiftAdded(String staffName, String hallName, String workDate, String startTime, String endTime, Long chatId) {
        String msg = "📅 <b>Новая смена назначена!</b>\n\n"
                + "👤 " + staffName + "\n"
                + "🏠 Кабинка: " + hallName + "\n"
                + "📆 Дата: " + workDate + "\n"
                + "⏰ Время: " + startTime.substring(0, 5) + " — " + endTime.substring(0, 5);
        sendMessage(chatId, msg);
    }
}