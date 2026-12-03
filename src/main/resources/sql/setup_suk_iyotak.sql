-- Jalankan setelah memilih database sukiyotak_uas di pgAdmin.
-- Semua foreign key di bawah membentuk relasi antar tabel aplikasi.

CREATE SEQUENCE IF NOT EXISTS suk_penjualan_nota_seq START WITH 1;

CREATE TABLE IF NOT EXISTS suk_menu (
    id BIGSERIAL PRIMARY KEY,
    nama VARCHAR(80) NOT NULL UNIQUE,
    harga_tiny INTEGER NOT NULL CHECK (harga_tiny >= 0),
    harga_monster INTEGER NOT NULL CHECK (harga_monster >= 0),
    stok INTEGER NOT NULL DEFAULT 0 CHECK (stok >= 0)
);

CREATE TABLE IF NOT EXISTS suk_penjualan (
    id BIGSERIAL PRIMARY KEY,
    nomor_nota VARCHAR(40) NOT NULL UNIQUE,
    waktu TIMESTAMP NOT NULL,
    nama_toko VARCHAR(80) NOT NULL,
    lokasi_toko VARCHAR(120) NOT NULL,
    alamat_toko VARCHAR(180) NOT NULL,
    kasir VARCHAR(80) NOT NULL,
    jenis_order VARCHAR(24) NOT NULL,
    subtotal NUMERIC(12,2) NOT NULL CHECK (subtotal >= 0),
    pajak NUMERIC(12,2) NOT NULL CHECK (pajak >= 0),
    pembulatan NUMERIC(12,2) NOT NULL DEFAULT 0,
    total NUMERIC(12,2) NOT NULL CHECK (total >= 0)
);

CREATE TABLE IF NOT EXISTS suk_detail_penjualan (
    id BIGSERIAL PRIMARY KEY,
    penjualan_id BIGINT NOT NULL REFERENCES suk_penjualan(id) ON DELETE CASCADE,
    menu_id BIGINT NOT NULL REFERENCES suk_menu(id) ON UPDATE CASCADE,
    nama_minuman VARCHAR(80) NOT NULL,
    ukuran CHAR(1) NOT NULL CHECK (ukuran IN ('T','M')),
    level_gula VARCHAR(16) NOT NULL,
    level_es VARCHAR(16) NOT NULL,
    jumlah INTEGER NOT NULL CHECK (jumlah > 0),
    harga NUMERIC(12,2) NOT NULL CHECK (harga >= 0),
    gratis BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS suk_payment_method (
    id BIGSERIAL PRIMARY KEY,
    penjualan_id BIGINT NOT NULL UNIQUE REFERENCES suk_penjualan(id) ON DELETE CASCADE,
    nama_metode VARCHAR(32) NOT NULL,
    penyedia VARCHAR(80) NOT NULL
);

CREATE TABLE IF NOT EXISTS suk_voucher (
    id BIGSERIAL PRIMARY KEY,
    kode VARCHAR(32) NOT NULL UNIQUE,
    nama VARCHAR(100) NOT NULL,
    menu_gratis_id BIGINT NOT NULL REFERENCES suk_menu(id) ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS suk_penjualan_voucher (
    id BIGSERIAL PRIMARY KEY,
    penjualan_id BIGINT NOT NULL REFERENCES suk_penjualan(id) ON DELETE CASCADE,
    voucher_id BIGINT NOT NULL REFERENCES suk_voucher(id),
    UNIQUE (penjualan_id, voucher_id)
);

INSERT INTO suk_menu(nama, harga_tiny, harga_monster, stok) VALUES
('Darmi Plain',14000,17000,48), ('Darmi Moka',15000,18000,50),
('Darmi Anggur',15000,18000,50), ('Darmi Cokelat',17000,20000,50),
('Darmi Vanilla',17000,20000,57), ('Darmi Taro',19000,22000,50),
('Darmi Greentea',19000,22000,50), ('Darmi ChocoOat',16000,19000,50),
('Darmi Regal',17000,20000,50), ('Darmi Cheese',17000,20000,50),
('Darmi Cookies',17000,20000,50), ('Darmi Cadbury',22000,25000,50),
('Darmi Melon',17000,20000,50), ('Darmi Pisang',17000,20000,50),
('Darmi Strawberry',19000,22000,50), ('Darmi Lychee',21000,24000,50),
('Darmi Mangga',21000,24000,50), ('Darmi Almond',22000,25000,50)
ON CONFLICT (nama) DO NOTHING;

INSERT INTO suk_voucher(kode, nama, menu_gratis_id)
SELECT 'FREE-PLAIN', 'Promo Gratis Darmi Plain', id
FROM suk_menu WHERE nama = 'Darmi Plain'
ON CONFLICT (kode) DO NOTHING;
