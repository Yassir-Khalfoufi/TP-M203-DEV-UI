package ma.ofppt.ista.alamal

import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)
        val edtNomQuel = findViewById<EditText>(R.id.edtNomQuel)
        val edtMailQuel = findViewById<EditText>(R.id.edtMailQuel)
        val edtTelQuel = findViewById<EditText>(R.id.edtTelQuel)
        val btnQuel = findViewById<Button>(R.id.btnQuel)
        val txtQuel = findViewById<TextView>(R.id.txtQuel)

        btnQuel.setOnClickListener {
            val a = currentFocus
            if (a is EditText)
                txtQuel.text = "Focused element is ${a.hint}"
            else
                txtQuel.text = "no element selected"
        }
    }
}
/*
class ecouteurFocus(val txtView : TextView) : View.OnFocusChangeListener
{
    override fun onFocusChange(v: View?, hasFocus: Boolean) {
        if (hasFocus) {
            v?.setBackgroundColor(Color.parseColor("#FFF1B1"))
            val champSelected = v as EditText
            txtView.text = v.hint
        }
        else
            v?.setBackgroundColor(Color.TRANSPARENT)
    }
}
*/