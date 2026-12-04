package ma.ofppt.ista.alamal.tp.s03

import android.os.Bundle
import android.os.strictmode.WebViewMethodCalledOnWrongThreadViolation
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import ma.ofppt.ista.alamal.R

// TP S03 — écran MainActivity : à vous de jouer
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tp03_activity_main)

        val edtNom = findViewById<EditText>(R.id.edtNom)
        val edtCin = findViewById<EditText>(R.id.edtCin)
        val edtTel = findViewById<EditText>(R.id.edtTel)
        val edtMdp  = findViewById<EditText>(R.id.edtMdp)
        val btn = findViewById<Button>(R.id.btnEnrg)

        btn.setOnClickListener {
            val nom = edtNom.toString().trim()
            if (nom.isEmpty()) {
                edtNom.error =
                }
        }

    }
}
