/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abiyyu;

/**
 *
 * @author Rumah Laptop
 */
public class Tabungan {
    private int saldo;

    // Constructor
    public Tabungan(int initSaldo) {
        saldo = initSaldo;
    }

    // Method untuk mendapatkan saldo saat ini
    public int getSaldo() {
        return saldo;
    }

    // Method untuk menyimpan uang ke tabungan
    public void simpanUang(int jumlah) {
        saldo += jumlah;
    }

    // Method untuk mengambil uang dari tabungan
    public boolean ambilUang(int jumlah) {
        if (jumlah <= saldo) {
            saldo -= jumlah;
            return true;
        } else {
            return false;
        }
    }
}
