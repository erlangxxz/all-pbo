package pertemuan06;

public class TransaksiBarbershop {

        
    private String namaPelanggan;
    private String layanan;
    private int harga;

    public TransaksiBarbershop(
        String namaPelanggan,
        String layanan,
        int harga
    ) {
        this.namaPelanggan = namaPelanggan;
        this.layanan = layanan;
        this.harga = harga;
    }

    public TransaksiBarbershop() {
        //TODO Auto-generated constructor stub
    }

    public String getNamaPelanggan(){
        return namaPelanggan; 
    }
    public String getlayanan(){
        return layanan;
    }
    public int getharga(){
        return harga;
    }
    public void setNamaPelanggan(String NamaPelanggan ){
        
        this.namaPelanggan = NamaPelanggan; 
    }
     public void setlayanan(String layanan ){
        
        this.layanan = layanan; 
    }
     public void setharga(int harga ){
        
        this.harga = harga; 
     }
  
 }
