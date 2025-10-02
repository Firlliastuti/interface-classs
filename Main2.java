/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bangundatar2;

/**
 *
 * @author ASUS
 */
public class Main2 {
    public static void main(String [] argv){
        SegiEmpat2 se = new SegiEmpat2();
        se.lebar = 10;
        se.panjang = 10;
       
        
        se.hitungKeliling();
        se.hitungLuas();
        System.out.println("Luas Sebelum diperbesar = "+se.luas);
        System.out.println("Keliling sebelum diperbesar = "+se.keliling);
        se.perbesar();
        se.hitungKeliling();
        se.hitungLuas();
        
        System.out.println("Luas setelah diperbesar = "+se.luas);
        System.out.println("Keliling setelah diperbesar = "+se.keliling);
        
    }
}
