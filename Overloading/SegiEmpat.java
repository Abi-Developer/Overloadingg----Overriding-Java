/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Overloading;

/**
 *
 * @author Rumah Laptop
 */
public class SegiEmpat extends BangunDatar{
    public double panjang, lebar, diagonal;
    public void hitungLuas(){
       luas = panjang*lebar; 
    }
    public void hitunLuas(double panjang, double lebar){
        this.panjang = panjang;
        this.lebar = lebar;
        luas = panjang*lebar;
    }
    public void hitungKeiling(){
         keliling = 2*(panjang+lebar);
    }
    public void hitunDiagonal(){
        diagonal = Math.sqrt((panjang*panjang)+(lebar*lebar));
    }
    public void hitungDiagonal(double panjang, double lebar){
        this.panjang = panjang;
        this.lebar = lebar;
        diagonal = Math.sqrt((panjang*panjang)+(lebar*lebar));
    }
    public void tampilData(){
        System.out.println("PANJANG ="+panjang);
        System.out.println("LEBAR = "+lebar);
        System.out.println("DIAGONAL ="+diagonal);
        super.tampilData();
    }
}
