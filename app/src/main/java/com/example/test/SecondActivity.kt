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
import com.example.test.databinding.ActivitySecondBinding
import android.content.SharedPreferences

import com.google.android.material.snackbar.Snackbar


class SecondActivity : AppCompatActivity() {
    private lateinit var prefs: SharedPreferences
    private val KEY_TEXT = "text"

    private lateinit var binding: ActivitySecondBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefs = getSharedPreferences("app", MODE_PRIVATE)
        val text = intent.getStringExtra(KEY_TEXT) ?: ""
        binding.textVertical.text = toVertical(text)
        val countC = calculateConsonants(text)
        val countV = calculateVowels(text)

        binding.consonne.text = "Consonne: $countC"
        binding.voyelle.text = "Voyelle: $countV"
    }

    private fun toVertical(text: String): String {
        val newText = StringBuilder()
        for (x in text) {
            if (x != ' ') {
                newText.append(x).append("\n")
            }

        }
        return newText.toString()
    }

    private fun calculateConsonants(text: String): Int {
        var count = 0
        for (x in text.lowercase()) {
            if (x in 'a'..'z') {
                if (x !in "aeiouy") {
                    count++

                }
            }

        }
        return count
    }

    private fun calculateVowels(text: String): Int {
        var count = 0
        for (x in text.lowercase()) {
            if (x in 'a'..'z') {

                if (x in "aeiouy") {
                    count++
                }

            }
        }
        return count
    }
}









