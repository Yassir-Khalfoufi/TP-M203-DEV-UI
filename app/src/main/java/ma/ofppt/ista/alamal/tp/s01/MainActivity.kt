package ma.ofppt.ista.alamal.tp.s01

import android.os.Bundle
import android.provider.Settings.Global.getString
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.TypedArrayUtils.getString
import ma.ofppt.ista.alamal.R

// TP S01 — écran MainActivity : à vous de jouer
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tp01_activity_main)

        var dateChoisie = ""
        val grpF = findViewById<RadioGroup>(R.id.grpForfait)

//        val btnEntrer = findViewById<Button>(R.id.btnEntrer)
//        val txtSalut = findViewById<TextView>(R.id.txtSalut)
//        val edtPrenom = findViewById<EditText>(R.id.edtPrenom)
//
//        btnEntrer.setOnClickListener {
//            val nom = edtPrenom.toString().trim()
//            if (nom.isEmpty()) {
//                edtPrenom.error = "Saissez Votre nom"
//                edtPrenom.requestFocus()
//                txtSalut.text = ""
//            }
//            else
//                txtSalut.text = getString(R.string.tp01_bonjour)
//        }
    }
}
