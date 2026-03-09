fun main() {

    val daftarMahasiswa = listOf(
        NilaiMahasiswa("2024001", "Ridho Semetzs", "Pemrograman", 85),
        NilaiMahasiswa("2024002", "Zulhan Farhan", "Pemrograman", 92),
        NilaiMahasiswa("2024003", "Burhan Setiawan", "Pemrograman", 68),
        NilaiMahasiswa("2024004", "Dani Rumzidiran", "Pemrograman", 45),
        NilaiMahasiswa("2024005", "Sumanto Sumenep", "Pemrograman", 77),
        NilaiMahasiswa("2024006", "Kartono Mulyono", "Pemrograman", 81),
        NilaiMahasiswa("2024007", "Bahlil Linggis", "Pemrograman", 73),
        NilaiMahasiswa("2024008", "Hadi Kurniawan", "Pemrograman", 66),
        NilaiMahasiswa("2024009", "Intan Permata", "Pemrograman", 90),
        NilaiMahasiswa("2024010", "Jokobi Susilo", "Pemrograman", 59)
    )

    println("===== DATA NILAI MAHASISWA =====")

    println("No    NIM        Nama            MataKuliah      Nilai")
    daftarMahasiswa.forEachIndexed { index, m ->
        println("${index+1}     ${m.nim}    ${m.nama}      ${m.mataKuliah}     ${m.nilai}")
    }

    // Filter lulus
    val lulus = daftarMahasiswa.filter { it.nilai >= 70 }

    // Filter tidak lulus
    val tidakLulus = daftarMahasiswa.filter { it.nilai < 70 }

    // Rata-rata nilai
    val rataRata = daftarMahasiswa.map { it.nilai }.average()

    // Nilai tertinggi
    val tertinggi = daftarMahasiswa.maxByOrNull { it.nilai }

    // Nilai terendah
    val terendah = daftarMahasiswa.minByOrNull { it.nilai }

    println("\n===== STATISTIK =====")
    println("Total Mahasiswa : ${daftarMahasiswa.size}")
    println("Rata-rata Nilai : $rataRata")
    println("Nilai Tertinggi : ${tertinggi?.nilai} (${tertinggi?.nama})")
    println("Nilai Terendah  : ${terendah?.nilai} (${terendah?.nama})")

    println("\n===== MAHASISWA LULUS =====")
    lulus.forEachIndexed { index, m ->
        println("${index+1}. ${m.nama} - ${m.nilai} (${getGrade(m.nilai)})")
    }

    // Sorting
    val ascending = daftarMahasiswa.sortedBy { it.nilai }
    val descending = daftarMahasiswa.sortedByDescending { it.nilai }

    // Group berdasarkan grade
    val grupGrade = daftarMahasiswa.groupBy { getGrade(it.nilai) }

    println("\n===== JUMLAH PER GRADE =====")
    grupGrade.forEach { (grade, mahasiswa) ->
        println("Grade $grade : ${mahasiswa.size} mahasiswa")
    }

    // Cari mahasiswa berdasarkan nama
    val keyword = "Bahlil"
    val hasilCari = daftarMahasiswa.filter { it.nama.contains(keyword, ignoreCase = true) }

    println("\n===== HASIL PENCARIAN \"$keyword\" =====")
    hasilCari.forEach {
        println("${it.nama} - ${it.nilai}")
    }
}