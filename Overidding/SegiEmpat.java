/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Overidding;

/**
 *
 * @author Rumah Laptop
 */
public class SegiEmpat extends BangunDatar{
    public double panjang, lebar, diagonal;
    public SegiEmpat (double panjang, double lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }
    public void hitungLuas(){
        luas = panjang*lebar;
    }
    public void hitungKeliling(){
        keliling = 2*(panjang+lebar);
    }
    public void hitungDiagonal(){
        diagonal = Math.sqrt((panjang*panjang)+(lebar*lebar));
    }
     public void tampilData(){
         System.out.println("LUAS ="+luas);
         System.out.println("KELILING = "+keliling);
         System.out.println("DIAGONAL = "+diagonal);
         super.tampilData();
     }   
}
