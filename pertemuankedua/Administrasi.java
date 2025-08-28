/*
 * Interface Administrasi berisi aktivitas administrasi mahasiswa di kampus.
 */
package pertemuankedua;

/**
 *
 * @author mursi
 */
public interface Administrasi {
    
    // Method untuk proses pendaftaran mahasiswa baru
    void daftar();
    
    // Method untuk proses pembayaran UKT (Uang Kuliah Tunggal)
    void bayarUKT();
    
    // Method untuk proses pencetakan kartu ujian atau kartu tanda mahasiswa
    void cetakKartu();
}
