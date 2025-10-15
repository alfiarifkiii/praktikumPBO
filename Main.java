package tugas2;

public class Main {

    public static void main(String[] args) {
        
        System.out.println("INCREMENT");
        Increment increment = new Increment(5, 5);
        increment.output();
        
        System.out.println("\n PERSEGI PANJANG");
        PersegiPanjang persegipanjang = new PersegiPanjang(50, 45);
        persegipanjang.output();
        
        System.out.println("\n PERSAMAAN KUADRAT");
        persamaanKuadrat persamaankuadrat = new persamaanKuadrat(2, 10, 5);
        persamaankuadrat.output();
        
        System.out.println("\n OPERASI MATEMATIKA");
        OperasiMatematika operasimatematika = new OperasiMatematika(22, 33);
        operasimatematika.output();
        
        System.out.println("\n SEGITIGA");
        Segitiga segitiga = new Segitiga(6, 8);
        segitiga.output();
        
        System.out.println("\n BELAJAR JAVA");
        BelajarJava belajarjava = new BelajarJava("Saya Belajar Java");
        belajarjava.output();
        
        System.out.println("\n JARAK BUMI");
        JarakBumi jarakbumi = new JarakBumi(384400, 152100000);
        jarakbumi.output();
        
        System.out.println("\n KONVERSI SUHU");
        KonversiSuhu konversisuhu = new KonversiSuhu(10, 15, 5);
        konversisuhu.output();
        
    }
}

