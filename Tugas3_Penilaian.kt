fun main() {

    println("===== SISTEM PENILAIAN =====")
    println()

    print("Masukkan Nama Mahasiswa: ")
    val nama = readLine()!!

    print("Masukkan Nilai UTS (0-100): ")
    val uts = readLine()!!.toInt()

    print("Masukkan Nilai UAS (0-100): ")
    val uas = readLine()!!.toInt()

    print("Masukkan Nilai Tugas (0-100): ")
    val tugas = readLine()!!.toInt()

    val nilaiAkhir = Sistem_penilaian.hitungNilaiAkhir(uts, uas, tugas)

    val gradeInfo = Sistem_penilaian.konversiGrade(nilaiAkhir)
    val grade = gradeInfo.first
    val keterangan = gradeInfo.second

    val status = Sistem_penilaian.statusKelulusan(nilaiAkhir)

    println()
    println("===== HASIL PENILAIAN =====")
    println("Nama        : $nama")
    println("Nilai UTS   : $uts (Bobot 30%)")
    println("Nilai UAS   : $uas (Bobot 40%)")
    println("Nilai Tugas : $tugas (Bobot 30%)")
    println("-----------------------------")
    println("Nilai Akhir : $nilaiAkhir")
    println("Grade       : $grade")
    println("Keterangan  : $keterangan")
    println("Status      : $status")

    println()

    if (status == "LULUS") {
        println("Selamat! Anda dinyatakan LULUS.")
    } else {
        println("Maaf, Anda dinyatakan TIDAK LULUS.")
    }
}