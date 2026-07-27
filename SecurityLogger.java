import java.util.ArrayList;
import java.util.List;

public class SecurityLogger {
    private static SecurityLogger instance;
    private List<String> logList;

    // [UAS] - Bukti Pemahaman: Constructor diubah menjadi private untuk mencegah pembuatan instance langsung dari luar class (Prinsip Singleton Gang of Four)
    private SecurityLogger() {
        logList = new ArrayList<>();
    }

    // Thread-safe Singleton Instance Access
    public static synchronized SecurityLogger getInstance() {
        if (instance == null) {
            instance = new SecurityLogger();
        }
        return instance;
    }

    // Thread-safe method untuk pencatatan log
    public synchronized void catatLog(String aksi) {
        logList.add(aksi);
        System.out.println("[SECURITY LOG]: " + aksi);
    }

    public synchronized List<String> getLogList() {
        return new ArrayList<>(logList);
    }
}