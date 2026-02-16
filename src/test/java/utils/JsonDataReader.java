package utils;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonDataReader {

    private static final String USERS_FILE_PATH = "src/test/resources/users.json";
    private static List<User> users;

    // Static block: Class yüklendiğinde JSON dosyasını oku
    static {
        try {
            FileReader reader = new FileReader(USERS_FILE_PATH);
            JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();

            Gson gson = new Gson();
            users = new ArrayList<>();

            // JSON array'deki her user'ı User object'e çevir
            jsonObject.getAsJsonArray("users").forEach(element -> {
                users.add(gson.fromJson(element, User.class));
            });

            reader.close();

            System.out.println("✅ users.json dosyası okundu. Toplam kullanıcı: " + users.size());

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("❌ users.json dosyası okunamadı! Path: " + USERS_FILE_PATH);
        }
    }

    /**
     * ID'ye göre kullanıcı al
     * @param id Kullanıcı ID'si
     * @return User object
     */
    public static User getUserById(String id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("❌ Kullanıcı bulunamadı: " + id));
    }

    /**
     * Tüm kullanıcıları al
     * @return Kullanıcı listesi
     */
    public static List<User> getAllUsers() {
        return users;
    }

    /**
     * Başarılı olması gereken kullanıcıları al
     */
    public static List<User> getSuccessUsers() {
        List<User> successUsers = new ArrayList<>();
        for (User user : users) {
            if ("Success".equals(user.getExpected())) {
                successUsers.add(user);
            }
        }
        return successUsers;
    }

    /**
     * Başarısız olması gereken kullanıcıları al
     */
    public static List<User> getFailUsers() {
        List<User> failUsers = new ArrayList<>();
        for (User user : users) {
            if ("Fail".equals(user.getExpected())) {
                failUsers.add(user);
            }
        }
        return failUsers;
    }

    /**
     * JSON'dan kaç kullanıcı yüklendiğini göster
     */
    public static int getUserCount() {
        return users.size();
    }
}