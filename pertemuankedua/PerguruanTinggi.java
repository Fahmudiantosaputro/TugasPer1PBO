package pertemuankedua;

/**
 * Superclass PerguruanTinggi
 * Menyimpan data umum untuk semua perguruan tinggi.
 * Kelas ini nantinya akan diwariskan ke subclass (misalnya UINSAsby).
 * 
 * @author mursi
 */ 
public class PerguruanTinggi {

    // === Atribut umum ===
    // nama   : menyimpan nama perguruan tinggi
    private String nama;

    // alamat : menyimpan alamat perguruan tinggi
    private String alamat;

    // === Constructor ===
    // nama   : parameter untuk inisialisasi nama universitas
    // alamat : parameter untuk inisialisasi alamat universitas
    public PerguruanTinggi(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    // === Getter & Setter ===
    // Method untuk mengambil dan mengubah nilai atribut

    /**
     * @return nama perguruan tinggi
     */
    protected String getNama() {
        return nama;
    }

    /**
     * @param nama perguruan tinggi untuk diset
     */
    protected void setNama(String nama) {
        this.nama = nama;
    }

    /**
     * @return alamat perguruan tinggi
     */
    protected String getAlamat() {
        return alamat;
    }

    /**
     * @param alamat perguruan tinggi untuk diset
     */
    protected void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    // === Method umum Perguruan Tinggi ===
    public void menerimaMahasiswa() {
        System.out.println(getNama() + " menerima mahasiswa baru 2025.");
    }

    public void mengadakanWisuda() {
        System.out.println(getNama() + " mengadakan acara wisuda.");
    }

    public void menyediakanFasilitas() {
        System.out.println(getNama() + " menyediakan fasilitas belajar.");
    }
}
