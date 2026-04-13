/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.myproject;
import com.mycompany.myproject.akademis.MataKuliah;

public class Main {

    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();
        mhs.setNpm("2410020111");
        mhs.setNama("Yulia Nada Zahrah");
        mhs.setIpk(4);
        mhs.setSemester(4);

        // Object MataKuliah
        MataKuliah mk = new MataKuliah();
        mk.setKodeMk("SI01");
        mk.setNamaMk("Pemrograman Berbasis Objek");

        // Output
        System.out.println("=== DATA MAHASISWA ===");
        System.out.println("NPM: " + mhs.getNpm());
        System.out.println("Nama: " + mhs.getNama());
        System.out.println("IPK: " + mhs.getIpk());
        System.out.println("Semester: " + mhs.getSemester());

        System.out.println("\n=== DATA MATA KULIAH ===");
        System.out.println("Kode MK: " + mk.getKodeMk());
        System.out.println("Nama MK: " + mk.getNamaMk());
    }
}
