package id.ac.pnm.daftarhadirtrpl3a

data class Mahasiswa(
    val name:String,
    val nim:String,
    val status: Status //0: Hadir, 1" Alfa, 2: Sakit, 3: Izin
)

enum class Status{
    HADIR,
    ALFA,
    SAKIT,
    IZIN
}
