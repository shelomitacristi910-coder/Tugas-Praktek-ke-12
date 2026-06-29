import java.util.List;

public class MainApp {
    public static void main(String[] args) {

        HeroDAO dao = new HeroDAO();

        // ===================== UPDATE =====================
        // Mengedit level hero dengan ID 1 agar levelnya naik menjadi 100
        System.out.println("===== UPDATE LEVEL HERO =====");
        dao.updateLevel(1, 100);

        // ===================== DELETE =====================
        // Menghapus hero dengan ID 2 dari database
        System.out.println("\n===== HAPUS HERO =====");
        dao.hapusHero(2);

        // ===================== READ (Bukti Perubahan) =====================
        // Mengambil semua hero untuk membuktikan data benar-benar sudah berubah
        System.out.println("\n===== DAFTAR HERO SETELAH UPDATE & DELETE =====");
        List<String> daftarHero = dao.ambilSemuaHero();
        for (String hero : daftarHero) {
            System.out.println(hero);
        }
    }
}
