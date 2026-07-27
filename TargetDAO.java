import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TargetDAO {

    public void simpanTarget(Target t) {
        String sql = "INSERT INTO bounty_list (nama_target, harga_bounty) VALUES (?, ?)";
        
        try (Connection conn = database.getConnection();
             // [UAS] - Bukti Pemahaman: Penggunaan PreparedStatement dengan placeholder (?) untuk mencegah celah keamanan SQL Injection
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, t.getNamaTarget());
            stmt.setInt(2, t.getHargaBounty());
            stmt.executeUpdate();

            // Panggil SecurityLogger setelah berhasil menyimpan ke database
            SecurityLogger.getInstance().catatLog("Berhasil menambahkan target bounty: " + t.getNamaTarget());

        } catch (SQLException e) {
            e.printStackTrace();
            SecurityLogger.getInstance().catatLog("Gagal menambahkan target: " + e.getMessage());
        }
    }

    public List<Target> getAllTargets() {
        List<Target> list = new ArrayList<>();
        String sql = "SELECT * FROM bounty_list";

        try (Connection conn = database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Target t = new Target(
                    rs.getInt("id"),
                    rs.getString("nama_target"),
                    rs.getInt("harga_bounty")
                );
                list.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}