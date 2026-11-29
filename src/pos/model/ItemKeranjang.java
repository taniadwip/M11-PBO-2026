/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos.model;

/**
 *
 * @author Tania
 */
public class ItemKeranjang {
    private final Produk produk;
    private int qty;

    public ItemKeranjang(Produk produk, int qty) {
        this.produk = produk;
        this.qty = qty;
    }

    public Produk getProduk() {
        return produk;
    }

    public int getQty() {
        return qty;
    }

    public void tambahQty(int jumlah) {
        this.qty += jumlah;
    }

    public double getSubtotal() {
        return produk.getHarga() * qty;
    }
}