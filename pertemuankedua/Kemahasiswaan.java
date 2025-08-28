/*
 * Interface Kemahasiswaan berisi aktivitas-aktivitas
 * yang biasanya dilakukan oleh mahasiswa di kampus
 */
package pertemuankedua;

/**
 *
 * @author mursi
 */
public interface Kemahasiswaan {
    
    // Method untuk kegiatan mahasiswa ikut organisasi/Unit Kegiatan Mahasiswa (UKM)
    void ikutUKM();
    
    // Method untuk kegiatan mahasiswa mengikuti lomba, baik internal maupun antar universitas
    void lomba();
    
    // Method untuk kegiatan mahasiswa melakukan pengabdian masyarakat 
    // seperti KKN, bakti sosial, dan kegiatan sosial lain
    void pengabdianMasyarakat();
}
