package ma.ofppt.ista.alamal.tp.s02

import android.icu.util.Calendar
import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.DatePickerDialog
import ma.ofppt.ista.alamal.R

// TP S02 — écran MainActivity : à vous de jouer
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tp02_activity_main)

        var dateChoisie = ""
        val grpForfait = findViewById<RadioGroup>(R.id.grpForfait)
        val chkImpression = findViewById<CheckBox>(R.id.chkImpression)
        val btnDate = findViewById<Button>(R.id.btnDate)
        val txtDate = findViewById<TextView>(R.id.txtDate)
        val btnReserver = findViewById<Button>(R.id.btnReserver)
        val txtInfo = findViewById<TextView>(R.id.txtInfo)
        val c = Calendar.getInstance()
        val annee = c.get(Calendar.YEAR)
        val mois = c.get(Calendar.MONTH)
        val jour = c.get(Calendar.DAY_OF_MONTH)
        btnDate.setOnClickListener {
            DatePickerDialog(this, { _, a, m, j ->
                dateChoisie = "$annee/${mois + 1}, $jour"
                txtDate.text = getString(R.string.tp02_date_choisie, dateChoisie)
            }, annee, mois, jour).show()
        }
    }
}
