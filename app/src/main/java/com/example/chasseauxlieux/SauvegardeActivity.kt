package com.example.chasseauxlieux

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SauvegardeActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private var imagesTrouvees: Set<String> = emptySet() // Liste des images trouvées

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sauvegarde)

        // Récupération du score depuis SharedPreferences
        sharedPreferences = getSharedPreferences("GameData", Context.MODE_PRIVATE)
        val scoreNbImageTrouve = sharedPreferences.getStringSet("imagesTrouvees", mutableSetOf())?.size ?: 0

        // Affichage du score
        val tvScore: TextView = findViewById(R.id.tvScore)
        tvScore.text = "Images trouvées : $scoreNbImageTrouve"

        // Récupération du TextView pour afficher les détails des scores par image
        imagesTrouvees = sharedPreferences.getStringSet("imagesTrouvees", mutableSetOf()) ?: emptySet()

        // Construction de l'affichage des scores détaillés
        updateScoreDisplay()


        // Bouton retour au menu
        val btnMenu: Button = findViewById(R.id.btnMenu)
        btnMenu.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
        }

        // Bouton réinitialiser le score
        val btnReset: Button = findViewById(R.id.btnReset)
        btnReset.setOnClickListener {
            resetGameData()
        }

        // Ajustement des marges pour les insets système
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun updateScoreDisplay() {
        val scoreNbImageTrouve = imagesTrouvees.size
        findViewById<TextView>(R.id.tvScore).text = "Images trouvées : $scoreNbImageTrouve"

        val scoreContainer = findViewById<LinearLayout>(R.id.scoreContainer)
        scoreContainer.removeAllViews() // On vide avant de re-remplir

        for (image in imagesTrouvees) {
            val good = sharedPreferences.getInt("${image}_good", 0)
            val bad = sharedPreferences.getInt("${image}_bad", 0)

            // Création du layout pour chaque image et score
            val entryLayout = LinearLayout(this)
            entryLayout.orientation = LinearLayout.HORIZONTAL
            entryLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            // Ajout de l'image
            val imageView = ImageView(this)
            val resId = resources.getIdentifier(image, "drawable", packageName)
            if (resId != 0) {
                imageView.setImageResource(resId)
            } else {
                imageView.setImageResource(R.drawable.img_q17_eu) // Image par défaut
            }

            // Obtenir la largeur de l'écran
            val displayMetrics = resources.displayMetrics
            val screenWidth = displayMetrics.widthPixels

            // Définir la taille de l'image à 80% de la largeur de l'écran
            val imageWidth = (screenWidth * 0.8).toInt() // 80% de la largeur de l'écran
            val imageHeight = (imageWidth * 0.6).toInt() // Ratio hauteur/largeur de 0.6

            // Créer les LayoutParams avec centrage
            val layoutParams = LinearLayout.LayoutParams(imageWidth, imageHeight)
            layoutParams.gravity = Gravity.CENTER_HORIZONTAL // Centre horizontalement
            layoutParams.setMargins(10, 10, 10, 10) // Marges uniformes

            imageView.layoutParams = layoutParams
            imageView.scaleType = ImageView.ScaleType.FIT_CENTER // Ajuste l'image dans les dimensions

            // Ajout du texte avec les scores
            val textView = TextView(this)
            textView.text = "\n ✅ $good ❌ $bad"
            textView.textSize = 18f
            textView.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            // Ajout des éléments au layout
            entryLayout.addView(imageView)
            entryLayout.addView(textView)

            // Ajout au conteneur principal
            scoreContainer.addView(entryLayout)
        }
    }


    fun resetGameData() {
        val editor = sharedPreferences.edit()

        // Supprimer les scores des images
        for (image in imagesTrouvees) {
            editor.remove("${image}_good")
            editor.remove("${image}_bad")
        }

        // Réinitialiser la liste des images trouvées
        editor.remove("imagesTrouvees")
        editor.commit()

        // Mettre à jour la variable imagesTrouvees
        imagesTrouvees = emptySet()

        // Mise à jour de l'affichage
        updateScoreDisplay()
    }
}
