object Sistem_penilaian {

    fun hitungNilaiAkhir(uts: Int, uas: Int, tugas: Int): Double {
        return (uts * 0.3) + (uas * 0.4) + (tugas * 0.3)
    }

    fun konversiGrade(nilai: Double): Pair<String, String> {
        return when (nilai) {
            in 85.0..100.0 -> Pair("A", "Sangat Baik")
            in 75.0..84.9 -> Pair("B", "Baik")
            in 65.0..74.9 -> Pair("C", "Cukup")
            in 60.0..64.9 -> Pair("D", "Kurang")
            else -> Pair("E", "Sangat Kurang")
        }
    }

    fun statusKelulusan(nilai: Double): String {
        return if (nilai >= 60) "LULUS" else "TIDAK LULUS"
    }
}