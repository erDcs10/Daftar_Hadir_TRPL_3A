package id.ac.pnm.daftarhadirtrpl3a

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val textViewUsername: TextView = findViewById<TextView>(R.id.textViewUsername)

    val email:String = intent.getStringExtra(LoginActivity.KEY_USERNAME) ?: ""
        textViewUsername.text = "Hello, $email"

        val recycleView: RecyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recycleView.layoutManager = LinearLayoutManager(this)

        val dataListMahasiswa = mutableListOf<Mahasiswa>()
        dataListMahasiswa.add(
            Mahasiswa(
                "ALAN HERVA IKHSAN SAPUTRA",
                "244311001", status = Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "ALVIAN DWIKY PUTRA SANTOSO",
                "244311002", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "ALVINA NUR LAILA ANGGRAINI",
                "244311003", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "ANGGI WAHYU SAPUTRA",
                "244311004", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "ARIE DWI SULISTYO",
                "244311005", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "AZZA AULIYAUL FITRI",
                "244311006", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "DAVIN RAFAEL SURYATMOKO",
                "244311007", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "DEA RIFTYA ANANDA",
                "244311008", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "DHEANDRA KHAIRUNNISA PAMBUDI",
                "244311009", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "DILA ALIF REGITA",
                "244311010", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "DZAKWAN DARIS FAKHRUDDIN",
                "244311011", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "EDWIN NUR CAHYO",
                "244311012", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "ERLANGGA DEANDA CHANDRA SETYA",
                "244311013", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "FATHUR ROSHIN HADDINANTA",
                "244311014", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "JIMLI DWI ASSIDDIQI",
                "244311015", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "JULYO FIRNANDA",
                "244311016", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "KEVIN RAFAEL SURYATMOKO",
                "244311017", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "MUHAMMAD RIFQI MAULANA",
                "244311018", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "MUHAMMAD ROFIQUL ANAM",
                "244311019", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "MUHAMMAD ROSYID RIDLO ABDILLAH",
                "244311020", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "MUHSYAM FAHRIEL SEPTIANSYAH",
                "244311021", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "NADIA TIFARA SIDIQ",
                "244311022", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "PRIMA AFDA MUKHLISAN",
                "244311024", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "RAYYAN AFIF",
                "244311025", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "RIZA HANAFI",
                "244311026", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "SATRIYO WICAKSONO YUNAN MUBAROK",
                "244311027", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "SUQYA ROHMATIN",
                "244311028", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "TAKERU PUTRA NOJIMA",
                "244311029", Status.HADIR
            )
        )

        dataListMahasiswa.add(
            Mahasiswa(
                "VICKY RIZKYANTO",
                "244311030", Status.HADIR
            )
        )


        recycleView.adapter = MahasiswaAdapter(dataListMahasiswa)

    }
}