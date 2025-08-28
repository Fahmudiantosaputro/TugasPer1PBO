/*
 * Interface Kegiatan berisi aktivitas utama yang ada di perguruan tinggi.
 */
package pertemuankedua;

/**
 *
 * @author mursi
 */
interface Kegiatan {
    
    // Method untuk aktivitas mahasiswa dalam proses belajar
    void belajar();
    
    // Method untuk aktivitas dosen dalam mengajar mahasiswa
    void mengajar();
    
    // Method untuk aktivitas perguruan tinggi dalam melakukan penelitian
    void penelitian();
}
