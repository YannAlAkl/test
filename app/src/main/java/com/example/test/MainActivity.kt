//Activité 1 — Écran de saisie (Test)
//Afficher un écran avec :
//Un champ de texte (EditText) pour saisir un texte (une phrase ou un mot).
//Un bouton « Continuer ».
//Quand l’utilisateur clique sur « Continuer » :
//Vérifier que le champ n’est pas vide (après trim()).
//Si le champ est vide → afficher une erreur (ex. Snackbar ou Toast) : « Texte obligatoire ».
//Sinon :
//Enregistrer le texte dans SharedPreferences (Prefs).
//Ouvrir l’Activité 2 en envoyant aussi le texte via un Intent extra.
//Activité 2 — Affichage + calculs (Vertical)
//Afficher l’information verticalement (un résultat par ligne), par exemple :
//Le texte reçu
//Le nombre de voyelles
//Le nombre de consonnes
//À l’ouverture de l’activité :
//Récupérer le texte envoyé par l’Intent.
//Si aucun texte n’est reçu, récupérer le dernier texte sauvegardé dans SharedPreferences.
//Calculs à faire sur le texte :
//Compter les voyelles (a, e, i, o, u, y) en ignorant la casse (A = a).
//Compter les consonnes (lettres de l’alphabet qui ne sont pas des voyelles).
//Ignorer les espaces, chiffres et symboles.


package com.example.test

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.test.databinding.ActivityMainBinding
import android.content.SharedPreferences

import com.google.android.material.snackbar.Snackbar


class MainActivity : AppCompatActivity() {
    private lateinit  var prefs: SharedPreferences

    private  val KEY_TEXT = "text"

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefs =getSharedPreferences("app",MODE_PRIVATE )
        binding.btnContinuer.setOnClickListener {
            boutonContinuer()
        }
    }
    private fun boutonContinuer() {
        val text = binding.contentText.text.toString().trim()
        if (text.isEmpty()) {
            Snackbar.make(binding.root, "Veuillez remplir le champ texte ", Snackbar.LENGTH_SHORT)
                .show()
            return
        }
        saveData(text)
        goToSecondActivity(text)
    }
    private fun saveData(text: String){

        prefs.edit()
            .putString(KEY_TEXT,text)
            .apply()

    }
    private fun goToSecondActivity(text: String){
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra(KEY_TEXT,text)
        startActivity(intent)
    }
}

