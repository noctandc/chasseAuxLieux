package com.example.chasseauxlieux

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.ImageView


class Question(private val pcontext: MainActivity, val pnom_image: String, val pnumRepBien: Int, val pnbrRepBad: Int, val pnbrRepGood: Int) {
    val context : MainActivity = pcontext
    val nom_image : String = pnom_image
    val numRepBien : Int = pnumRepBien
    var nbrRepBad : Int = pnbrRepBad
    var nbrRepGood : Int = pnbrRepGood


    @SuppressLint("DiscouragedApi")
    fun afficher(imageView: ImageView){
        val resId = context.resources.getIdentifier(nom_image, "drawable", context.packageName)

        if (resId != 0) {
            imageView.setImageResource(resId)
        } else {
            Log.e("Question", "Image introuvable : $nom_image")
            imageView.setImageResource(R.drawable.img_q17_eu)
        }
    }

    @SuppressLint("MutatingSharedPrefs")
    fun checkAnswer(selectedRegionIndex: Int) {
        val sharedPreferences = context.getSharedPreferences("GameData", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()

        // Récupération du nombre de bonnes et mauvaises réponses enregistrées
        val currentGood = sharedPreferences.getInt("${nom_image}_good", 0)
        val currentBad = sharedPreferences.getInt("${nom_image}_bad", 0)

        // Liste des images trouvées
        val imagesTrouvees = HashSet(sharedPreferences.getStringSet("imagesTrouvees", mutableSetOf()) ?: mutableSetOf())

        if (selectedRegionIndex == numRepBien) {
            context.textMessage.text = "Bonne réponse ! 🎉"

            // Incrémentation du score de bonnes réponses
            val newGood = currentGood + 1
            editor.putInt("${nom_image}_good", newGood)

            // Ajouter cette image à la liste des images trouvées si elle n'y est pas encore
            if (!imagesTrouvees.contains(nom_image)) {
                imagesTrouvees.add(nom_image)
                editor.putStringSet("imagesTrouvees", imagesTrouvees)
            }

        } else {
            context.textMessage.text = "Mauvaise réponse ! ❌"

            // Incrémentation du score de mauvaises réponses
            val newBad = currentBad + 1
            editor.putInt("${nom_image}_bad", newBad)

            // Désactiver les boutons après une mauvaise réponse
            context.desactiverBoutons()
        }

        // Appliquer les modifications
        editor.apply()

        // Relancer l'activité après 3 secondes
        relancerActivite()
    }


    fun relancerActivite(){
        // Attendre 3 secondes avant de relancer l'activité
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(context, MainActivity::class.java)
            context.startActivity(intent)
            context.overridePendingTransition(R.anim.rotate_in, R.anim.rotate_out) // Appliquer l'effet de tourbillon
            context.finish() // Fermer l'ancienne activité pour éviter qu'elle ne s'empile
        }, 3000)
    }



}

