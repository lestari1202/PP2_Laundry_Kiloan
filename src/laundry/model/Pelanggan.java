package laundry.model;

public class Pelanggan {
    private final String nama;
    private final String noTelp;
    private final String alamat;

    public Pelanggan(String nama, String noTelp, String alamat) {
        this.nama = nama.trim();
        this.noTelp = noTelp.trim();
        this.alamat = alamat.trim();
    }
    public String getNama() { return nama; }
    public String getNoTelp() { return noTelp; }
    public String getAlamat() { return alamat; }
}