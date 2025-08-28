package pertemuankedua;

/**
 * Class UINSAsby sebagai subclass dari PerguruanTinggi
 * dan implementasi dari Kegiatan, Kemahasiswaan, Administrasi
 * 
 * @author mursi
 */
public class UINSAsby extends PerguruanTinggi implements Kegiatan, Kemahasiswaan, Administrasi {

    // === Atribut khusus UINSAsby ===
    // fakultas : menyimpan nama fakultas tempat mahasiswa belajar
    private String fakultas;

    // rektor : menyimpan nama rektor yang memimpin universitas
    private String rektor;

    // === Constructor ===
    // nama    : nama universitas (diturunkan dari superclass)
    // alamat  : alamat universitas (diturunkan dari superclass)
    // fakultas: nama fakultas di universitas
    // rektor  : nama rektor universitas
    public UINSAsby(String nama, String alamat, String fakultas, String rektor) {
        super(nama, alamat); // panggil constructor superclass
        this.fakultas = fakultas;
        this.rektor = rektor;
    }

    // === Getter & Setter Fakultas ===
    protected String getFakultas() {
        return fakultas;
    }

    protected void setFakultas(String fakultas) {
        this.fakultas = fakultas;
    }

    // === Getter & Setter Rektor ===
    protected String getRektor() {
        return rektor;
    }

    protected void setRektor(String rektor) {
        this.rektor = rektor;
    }

    // === Implementasi dari interface Kegiatan ===
    public void belajar() {
        System.out.println("Mahasiswa sedang belajar di Perpustakaan.");
    }

    public void mengajar() {
        System.out.println("Dosen sedang mengajar di kelas.");
    }

    public void penelitian() {
        System.out.println("Universitas melaksanakan penelitian.");
    }

    // === Implementasi dari interface Administrasi ===
    public void daftar() {
        System.out.println("Mahasiswa melakukan pendaftaran di Website UINSA.");
    }

    public void bayarUKT() {
        System.out.println("Mahasiswa membayar UKT.");
    }

    public void cetakKartu() {
        System.out.println("Mahasiswa mencetak kartu ujian.");
    }

    // === Implementasi dari interface Kemahasiswaan ===
    public void ikutUKM() {
        System.out.println("Mahasiswa aktif mengikuti UKM kampus.");
    }

    public void lomba() {
        System.out.println("Mahasiswa mengikuti lomba antar universitas.");
    }

    public void pengabdianMasyarakat() {
        System.out.println("Mahasiswa melakukan pengabdian kepada masyarakat.");
    }

    // === Main Method untuk menjalankan program ===
    public static void main(String[] args) {
        // Membuat objek UINSAsby dengan data universitas
        UINSAsby uin = new UINSAsby(
            "UIN Sunan Ampel Surabaya",  // nama universitas
            "Gunung Anyar",             // alamat universitas
            "Sains dan Teknologi",                  // nama fakultas
            "Prof. Akh. Muzakki, M.Ag., Grad.Dip., SEA., M.Phil., Ph.D"      // nama rektor
        );

        // Cetak informasi universitas
        System.out.println("Nama Universitas : " + uin.getNama());
        System.out.println("Alamat Universitas : " + uin.getAlamat());
        System.out.println("Di Fakultas  : " + uin.getFakultas());
        System.out.println("Nama Rektor : " + uin.getRektor());

        System.out.println(" ");
        uin.menerimaMahasiswa();
        uin.mengadakanWisuda();
        uin.menyediakanFasilitas();

        System.out.println(" ");
        uin.belajar();
        uin.mengajar();
        uin.penelitian();

        System.out.println(" ");
        uin.daftar();
        uin.bayarUKT();
        uin.cetakKartu();

        System.out.println(" ");
        uin.ikutUKM();
        uin.lomba();
        uin.pengabdianMasyarakat();
    }
}
