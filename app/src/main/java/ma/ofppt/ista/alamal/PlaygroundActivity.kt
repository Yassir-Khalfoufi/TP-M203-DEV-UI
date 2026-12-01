package ma.ofppt.ista.alamal

import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        /*val edtMdp = findViewById<EditText>(R.id.mdp)
        val check = findViewById<CheckBox>(R.id.checkbox)

        check.setOnCheckedChangeListener { _, estActive ->
            if (check.isChecked)
                edtMdp.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD //1 + 144 = 145
            else {
                //edtMdp.inputType = 1 + 128
                edtMdp.inputType =
                    InputType.TYPE_TEXT_VARIATION_PASSWORD or InputType.TYPE_CLASS_TEXT
            }
        }*/
        val edtNom = findViewById<EditText>(R.id.edtNomFocus)
        val edtTele = findViewById<EditText>(R.id.edtTelFocus)
        val txtView = findViewById<TextView>(R.id.txtFocus)
        edtNom.onFocusChangeListener = View.OnFocusChangeListener{v, hasFocus ->
            if (hasFocus){
                txtView.text = "Vous avez cliquer sur le champ de prenom"
                edtNom.setBackgroundColor(6)
            }

            }
    }
}
class a : View.OnFocusChangeListener
{
    override fun onFocusChange(v: View?, hasFocus: Boolean) {
        if (hasFocus) {

        }//la couleur jaune
        else{
            //transparent
        }
    }
}