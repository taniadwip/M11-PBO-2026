/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos.service;

/**
 *
 * @author Tania
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pos.model.ItemKeranjang;
import pos.model.Produk;
import pos.util.FormatterUtil;

public class PosService {
    private final List<Produk> daftarProduk = new ArrayList<>();
    private final List<ItemKeranjang> keranjang = new ArrayList<>();

    public PosService() {
        muatProdukAwal();
    }

    private void muatProdukAwal() {
        daftarProduk.add(new Produk("P001", "Air Mineral 600ml", 3000));
        daftarProduk.add(new Produk("P002", "Kopi Sachet", 5000));
        daftarProduk.add(new Produk("P003", "Roti isi", 8000));
        daftarProduk.add(new Produk("P004", "Snack Keripik", 6000));
        daftarProduk.add(new Produk("P005", "Minuman Botol", 12000));
    }

    public List<Produk> getDaftarProduk() {
        return Collections.unmodifiableList(daftarProduk);
    }

    public Produk getProdukByIndex(int index) {
        if (index < 0 || index >= daftarProduk.size()) {
            return null;
        }
        return daftarProduk.get(index);
    }

    public List<ItemKeranjang> getKeranjang() {
        return Collections.unmodifiableList(keranjang);
    }

    public void tambahKeKeranjang(Produk produk, int qty) {
        if (produk == null || qty <= 0) {
            throw new IllegalArgumentException("Produk harus dipilih dan Qty minimal 1.");
        }

        for (ItemKeranjang item : keranjang) {
            if (item.getProduk().getId().equals(produk.getId())) {
                item.tambahQty(qty);
                return;
            }
        }
        keranjang.add(new ItemKeranjang(produk, qty));
    }

    public double hitungTotal() {
        double total = 0;
        for (ItemKeranjang item : keranjang) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int hitungPoints() {
        return (int) (hitungTotal() / 1000);
    }

    public String prosesCheckout() {
        if (keranjang.isEmpty()) {
            throw new IllegalStateException("Keranjang masih kosong.");
        }

        double total = hitungTotal();
        int points = hitungPoints();

        StringBuilder struk = new StringBuilder();
        struk.append("===== STRUK PENJUALAN =====\n");
        struk.append("Toko: Warung Jajan\n");
        struk.append("================================\n");
        struk.append(String.format("%-4s %-14s %3s %10s\n", "ID", "Nama", "Qty", "Subtotal"));

        for (ItemKeranjang item : keranjang) {
            struk.append(String.format(
                "%-4s %-14s %3d %10s\n",
                item.getProduk().getId(),
                item.getProduk().getNama(),
                item.getQty(),
                FormatterUtil.formatRupiah(item.getSubtotal())
            ));
        }

        struk.append("================================\n");
        struk.append(String.format("%-12s %s\n", "TOTAL:", FormatterUtil.formatRupiah(total)));
        struk.append("POINTS DIDAPAT: ").append(points).append(" (1 point per Rp 1000)\n");
        struk.append("================================\n");
        struk.append("Terima kasih! Silakan kunjungi kembali.\n");

        keranjang.clear();
        return struk.toString();
    }
}