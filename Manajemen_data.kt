data class NilaiMahasiswa(
    val nim: String,
    val nama: String,
    val mataKuliah: String,
    val nilai: Int
)

fun getGrade(nilai: Int): String {
    return when (nilai) {
        in 85..100 -> "A"
        in 75..84 -> "B"
        in 65..74 -> "C"
        in 50..64 -> "D"
        else -> "E"
    }
}