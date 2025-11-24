/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataParkir;

/**
 *
 * @author Lapiz
 */
public class TestKendaraan {
    public static void main(String[] args) {
        Kendaraan a = new Kendaraan();

        a.setNoPolisi("N 4444 AD");
        a.setMerk("Toyota Avanza");
        a.setTahun(2022);

        System.out.println("=== DATA KENDARAAN ===");
        System.out.println("No Polisi : " + a.getNoPolisi());
        System.out.println("Merk      : " + a.getMerk());
        System.out.println("Tahun     : " + a.getTahun());
    }
}
