import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HeroDAO {

    // ===================== CREATE =====================
    public void tambahHero(String nama, int level) {
        String sql = "INSERT INTO hero (nama, level) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // ? pertama diisi dengan nilai nama hero (tipe String)
            pst.setString(1, nama);
            // ? kedua diisi dengan nilai level hero (tipe int)
            pst.setInt(2, level);

            pst.executeUpdate();
            System.out.println("Hero berhasil ditambahkan: " + nama);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== READ =====================
    public List<String> ambilSemuaHero() {
        List<String> daftarHero = new ArrayList<>();
        String sql = "SELECT * FROM hero";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                int id       = rs.getInt("id");
                String nama  = rs.getString("nama");
                int level    = rs.getInt("level");
                daftarHero.add("ID: " + id + " | Nama: " + nama + " | Level: " + level);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return daftarHero;
    }

    // ===================== UPDATE =====================
    public void updateLevel(int id_target, int level_baru) {
        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // ? pertama diisi dengan nilai level_baru yang ingin diset ke kolom level
            pst.setInt(1, level_baru);
            // ? kedua diisi dengan id_target sebagai kondisi WHERE untuk memilih hero yang ingin diupdate
            pst.setInt(2, id_target);

            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Hero dengan ID " + id_target + " berhasil diupdate! Level baru: " + level_baru);
            } else {
                System.out.println("Hero dengan ID " + id_target + " tidak ditemukan.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== DELETE =====================
    public void hapusHero(int id_target) {
        String sql = "DELETE FROM hero WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // ? diisi dengan id_target sebagai kondisi WHERE untuk menentukan hero mana yang akan dihapus dari database
            pst.setInt(1, id_target);

            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Hero dengan ID " + id_target + " berhasil dihapus!");
            } else {
                System.out.println("Hero dengan ID " + id_target + " tidak ditemukan.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
} 