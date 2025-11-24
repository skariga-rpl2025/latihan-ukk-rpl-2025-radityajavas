/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataKaryawan;

/**
 *
 * @author Lapiz
 */
public class TestKaryawan {
    
    public static void main(String[] args) {
        Karyawan a = new Karyawan();

        a.setNIP("K001");
        a.setNama("Budi Hartono");
        a.setDivisi("Marketing");

        System.out.println("=== DATA KARYAWAN ===");
        System.out.println("NIP     : " + a.getNIP());
        System.out.println("Nama    : " + a.getNama());
        System.out.println("Divisi  : " + a.getDivisi());
    }
}
