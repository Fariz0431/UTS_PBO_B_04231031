// ============================================================
// Tema 1: KantinPay ITK04231031 - E-Wallet Kantin
// ============================================================

// ====== CLASS: Menu ======
class Menu(
    val idMenu: String,
    val namaMenu: String,
    val harga: Double,
    stokAwal: Int
) {
    var stok: Int = stokAwal
        private set

    fun kurangiStok(): Boolean {
        if (stok <= 0) {
            println("[GAGAL] Stok '$namaMenu' sudah habis!")
            return false
        }
        stok--
        return true
    }

    fun tambahStok(jumlah: Int) {
        if (jumlah <= 0) {
            println("[ERROR] Jumlah stok yang ditambah harus lebih dari 0.")
            return
        }
        stok += jumlah
        println("[INFO] Stok '$namaMenu' berhasil ditambah $jumlah. Total stok: $stok")
    }

    fun infoMenu() {
        println("  - $namaMenu | Harga: Rp ${String.format("%,.0f", harga)} | Stok: $stok")
    }
}

// ====== CLASS: StandMakanan ======
class StandMakanan(
    val idStand: String,
    val namaStand: String
) {
    private val daftarMenu: MutableList<Menu> = mutableListOf()

    fun tambahMenu(menu: Menu) {
        daftarMenu.add(menu)
        println("[STAND] Menu '${menu.namaMenu}' ditambahkan ke $namaStand.")
    }

    fun getDaftarMenu(): List<Menu> = daftarMenu.toList()

    fun cariMenu(idMenu: String): Menu? {
        return daftarMenu.find { it.idMenu == idMenu }
    }

    fun tampilkanMenu() {
        println("\n=== MENU $namaStand ===")
        if (daftarMenu.isEmpty()) {
            println("  (Tidak ada menu)")
        } else {
            daftarMenu.forEach { it.infoMenu() }
        }
    }
}

// ====== CLASS: Mahasiswa ======
class Mahasiswa(
    val id: String,
    val nama: String,
    private val pin: String,
    saldoAwal: Double
) {
    var saldo: Double = saldoAwal
        private set

    private fun verifikasiPin(inputPin: String): Boolean {
        return inputPin == pin
    }

    fun topUpSaldo(jumlah: Double) {
        if (jumlah <= 0) {
            println("[ERROR] Jumlah top up harus lebih dari 0.")
            return
        }
        saldo += jumlah
        println("[INFO] Top up berhasil. Saldo $nama: Rp ${String.format("%,.0f", saldo)}")
    }

    fun beliMenu(menu: Menu, inputPin: String): Boolean {
        println("\n>>> $nama mencoba membeli '${menu.namaMenu}'...")

        if (!verifikasiPin(inputPin)) {
            println("[GAGAL] PIN salah! Transaksi ditolak.")
            return false
        }

        if (saldo < menu.harga) {
            println("[GAGAL] Saldo tidak cukup! Saldo: Rp ${String.format("%,.0f", saldo)}, Harga: Rp ${String.format("%,.0f", menu.harga)}")
            return false
        }

        if (!menu.kurangiStok()) {
            return false
        }

        saldo -= menu.harga
        println("[SUKSES] Pembelian berhasil!")
        println("  Menu  : ${menu.namaMenu}")
        println("  Bayar : Rp ${String.format("%,.0f", menu.harga)}")
        println("  Saldo : Rp ${String.format("%,.0f", saldo)}")
        return true
    }
}

// ====== MAIN FUNCTION (hanya satu!) ======
fun main() {
    println("========== SISTEM KANTINPAY ITK ==========\n")

    val standPakBudi = StandMakanan("STD-01", "Stand Pak Budi")

    val nasiGoreng = Menu("MNU-01", "Nasi Goreng", 15_000.0, stokAwal = 2)
    val ayamGoreng = Menu("MNU-02", "Ayam Goreng", 12_000.0, stokAwal = 1)
    val esJeruk    = Menu("MNU-03", "Es Jeruk",     5_000.0, stokAwal = 0)

    standPakBudi.tambahMenu(nasiGoreng)
    standPakBudi.tambahMenu(ayamGoreng)
    standPakBudi.tambahMenu(esJeruk)
    standPakBudi.tampilkanMenu()

    val andi = Mahasiswa("MHS-01", "Andi", pin = "1234", saldoAwal = 20_000.0)
    val budi = Mahasiswa("MHS-02", "Budi", pin = "5678", saldoAwal = 10_000.0)

    println("\n--- [SIMULASI GAGAL 1] PIN yang dimasukkan salah ---")
    andi.beliMenu(nasiGoreng, inputPin = "0000")

    println("\n--- [SIMULASI GAGAL 2] Saldo Budi tidak cukup ---")
    budi.beliMenu(nasiGoreng, inputPin = "5678")

    println("\n--- [SIMULASI GAGAL 3] Stok Es Jeruk = 0 ---")
    andi.beliMenu(esJeruk, inputPin = "1234")

    println("\n--- [SIMULASI SUKSES 1] Andi beli Nasi Goreng dengan PIN & saldo benar ---")
    andi.beliMenu(nasiGoreng, inputPin = "1234")

    println("\n--- [SIMULASI SUKSES 2] Andi beli Ayam Goreng ---")
    andi.beliMenu(ayamGoreng, inputPin = "1234")

    println("\n--- [SIMULASI GAGAL 4] Budi coba beli Nasi Goreng yang sudah habis ---")
    budi.topUpSaldo(50_000.0)
    budi.beliMenu(nasiGoreng, inputPin = "5678")

    standPakBudi.tampilkanMenu()
}
