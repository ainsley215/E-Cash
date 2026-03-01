# 💰 E-Cash - Aplikasi Kasir dengan Barcode & RFID

<div align="center">
  <img src="src/Figma/Group%20561.png" alt="E-Cash Logo" width="500"/>
  <h3>Sistem Kasir Canggih dengan Teknologi Barcode dan RFID</h3>
  <p>Aplikasi desktop berbasis Java untuk manajemen toko modern</p>
</div>

---

## ✨ Fitur Unggulan

### 📱 Teknologi Modern
| Fitur | Keterangan |
|-------|------------|
| **📷 Barcode Scanner** | Scan produk menggunakan barcode 1D/2D |
| **📡 RFID Reader** | Deteksi otomatis dengan tag RFID |
| **🎯 Real-time** | Update stok langsung saat transaksi |
| **🔔 Notifikasi** | Peringatan stok menipis |

### 👥 Manajemen Pengguna
- Login multi-level (Admin, Kasir, Gudang)
- Password terenkripsi
- Hak akses berbeda tiap level
- Log aktivitas pengguna

### 📦 Manajemen Produk
- **Input produk** dengan barcode/RFID tag
- **Kelola stok** otomatis
- **Harga jual & beli** terpisah
- **Kategori produk** untuk pengelompokan
- **Gambar produk** (opsional)

### 🤝 Manajemen Supplier
- Data lengkap supplier
- Riwayat pembelian per supplier
- Kontak dan alamat

### 💳 Transaksi Penjualan
- **Scan barcode** → langsung masuk keranjang
- **Tap RFID** → otomatis terdeteksi
- Hitung total otomatis
- Cetak struk
- Riwayat transaksi lengkap

### 📥 Transaksi Pembelian
- Restok barang dari supplier
- Update stok otomatis
- **Trigger database** untuk update stok
- Riwayat pembelian

### 📊 Laporan & Statistik
- Laporan penjualan harian/bulanan
- Grafik produk terlaris
- Rekap laba rugi
- Export ke Excel/PDF

---

## 🛠️ Teknologi & Tools

### Core Technologies
| Komponen | Teknologi |
|----------|-----------|
| **Bahasa** | Java (JDK 8+) |
| **GUI** | Java Swing |
| **Database** | MySQL / MariaDB |
| **Koneksi** | JDBC |

### Hardware Integration
| Perangkat | Library |
|-----------|---------|
| **Barcode Scanner** | Barcode4J 2.1.0 |
| | Barbecue 1.5-beta1 |
| **RFID Reader** | Java Serial Communication |
| **Printer Struk** | POS58 (EPSON compatible) |

---

## 🎥 Demo Aplikasi

### Video Tutorial & Demo Fitur

<div align="center">
  <a href="https://youtu.be/cQDmOKRKp6E?si=6dRCorbpmFzzjJM6">
    <img src="\src\Figma\Halaman_utama.png" alt="Video Demo E-Cash" width="800" style="border-radius: 10px; box-shadow: 0 4px 8px rgba(0,0,0,0.2);"/>
    <br>
    <strong>▶️ Klik untuk menonton video demo lengkap (YouTube)</strong>
  </a>
</div>

### 📋 Daftar Isi Video

| Waktu | Fitur | Deskripsi |
|-------|-------|-----------|
| **00:00** | Intro | Pengenalan aplikasi E-Cash |
| **01:30** | 🔐 Login Demo | Multi-level user (Admin, Kasir, Gudang) |
| **03:45** | 🏠 Dashboard | Overview dan navigasi utama |
| **05:20** | 📦 Manajemen Produk | Tambah produk dengan barcode |
| **08:10** | 💳 Transaksi Jual | Scan barcode & hitung otomatis |
| **11:30** | 📡 RFID Reader | Demo deteksi RFID tag |
| **14:45** | 🧾 Cetak Struk | Print struk dengan POS58 |
| **17:20** | 📊 Laporan | Lihat grafik penjualan |
| **20:00** | Outro | Kesimpulan dan pengembangan |

---

## 📸 Cuplikan Layar

<div align="center">
  <table>
    <tr>
      <td align="center"><strong>🔐 Halaman Login</strong></td>
      <td align="center"><strong>📦 Halaman Produk</strong></td>
    </tr>
    <tr>
      <td><img src="src/Figma/Halaman_login.png" width="300"/></td>
      <td><img src="src/Figma/Halaman_produk.png" width="300"/></td>
    </tr>
  </table>
</div>

---

## 🚀 Cara Install & Jalankan

### 📋 Prasyarat
1. **XAMPP / Laragon** (MySQL server)
2. **Java JDK 8 atau lebih baru**
3. **NetBeans IDE** (opsional)

### 🔧 Langkah Instalasi

#### 1. Clone Repository
```bash
git clone https://github.com/ainsley215/E-Cash.git
cd E-Cash
