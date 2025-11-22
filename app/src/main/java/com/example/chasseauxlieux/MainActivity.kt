package com.example.chasseauxlieux

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var fenetre: ConstraintLayout
    // déclaration image
    private lateinit var iv_gris: ImageView
    private lateinit var iv_color: ImageView
    private lateinit var iv_niv1: ImageView
    private lateinit var iv_niv2: ImageView
    private lateinit var iv_niv3: ImageView
    private lateinit var iv_niv4: ImageView

    //liste
    private lateinit var liste_questions: ArrayList<Question>

    //
    internal lateinit var textMessage: TextView
    private lateinit var gestionnaireCapteur: GestionnaireCapteur
    private var nbrGrattage : Int = 0
    private var imageTotalementVisible = false

    // déclaration des boutons
    private lateinit var btnEurope: Button
    private lateinit var btnAfrique: Button
    private lateinit var btnAsie: Button
    private lateinit var btnOceanie: Button
    private lateinit var btnSudAmerique: Button
    private lateinit var btnNordAmerique: Button



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Récupération des éléments du layout
        iv_gris = findViewById(R.id.iv_gris)
        iv_niv1 = findViewById(R.id.iv_niv1)
        iv_niv2 = findViewById(R.id.iv_niv2)
        iv_niv3 = findViewById(R.id.iv_niv3)
        iv_niv4 = findViewById(R.id.iv_niv4)
        iv_color = findViewById(R.id.iv_color)
        textMessage = findViewById(R.id.textMessage)
        fenetre = findViewById(R.id.fenetre)

        // initialisation des questions
        val q1 = Question(this, "img_q1_oceanie", 5, 0, 0)
        val q2 = Question(this, "img_q2_oceanie", 5, 0, 0)
        val q3 = Question(this, "img_q3_oceanie", 5, 0, 0)
        val q4 = Question(this, "img_q4_oceanie", 5, 0, 0)
        val q5 = Question(this, "img_q5_afrique", 6, 0, 0)
        val q6 = Question(this, "img_q6_afrique", 6, 0, 0)
        val q7 = Question(this, "img_q7_afrique", 6, 0, 0)
        val q8 = Question(this, "img_q8_afrique", 6, 0, 0)
        val q9 = Question(this, "img_q9_afrique", 6, 0, 0)
        val q10 = Question(this, "img_q10_anord", 3, 0, 0)
        val q11 = Question(this, "img_q11_anord", 3, 0, 0)
        val q12 = Question(this, "img_q12_anord", 3, 0, 0)
        val q13 = Question(this, "img_q13_anord", 3, 0, 0)
        val q14 = Question(this, "img_q14_asud", 4, 0, 0)
        val q15 = Question(this, "img_q15_asud", 4, 0, 0)
        val q16 = Question(this, "img_q16_asud", 4, 0, 0)
        val q17 = Question(this, "img_q17_eu", 2, 0, 0)
        val q18 = Question(this, "img_q18_eu", 2, 0, 0)
        val q19 = Question(this, "img_q19_eu", 2, 0, 0)
        val q20 = Question(this, "img_q20_eu", 2, 0, 0)
        val q21 = Question(this, "img_q21_asie", 1, 0, 0)
        val q22 = Question(this, "img_q22_asie", 1, 0, 0)
        val q23 = Question(this, "img_q23_asie", 1, 0, 0)
        val q24 = Question(this, "img_q24_asie", 1, 0, 0)


        liste_questions = arrayListOf(
            q1,
            q2,
            q3,
            q4,
            q5,
            q6,
            q7,
            q8,
            q9,
            q10,
            q11,
            q12,
            q13,
            q14,
            q15,
            q16,
            q17,
            q18,
            q19,
            q20,
            q21,
            q22,
            q23,
            q24
        )

        //choix de la question
        val questionAleatoire = liste_questions.random()
        questionAleatoire.afficher(iv_color)


        //récupération des boutons et initialisation
        btnEurope = findViewById(R.id.btnEurope)
        btnAfrique = findViewById(R.id.btnAfrique)
        btnAsie = findViewById(R.id.btnAsie)
        btnOceanie = findViewById(R.id.btnOceanie)
        btnSudAmerique = findViewById(R.id.btnSudAmerique)
        btnNordAmerique = findViewById(R.id.btnNordAmerique)
        gestionnaireCapteur = GestionnaireCapteur(this)

        // désactiver les boutons temporairement
        desactiverBoutons()


        // Récupérer le bouton
        val btnMenu: Button = findViewById(R.id.btnMenu)

        // Ajouter un listener pour le clic
        btnMenu.setOnClickListener {
            // Lorsque l'utilisateur clique, ouvrir MenuActivity
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Actions lors du clic sur un bouton
            btnEurope.setOnClickListener {
                if (imageTotalementVisible) questionAleatoire.checkAnswer(
                    2
                )
            } //Europe
            btnAfrique.setOnClickListener {
                if (imageTotalementVisible) questionAleatoire.checkAnswer(
                    6
                )
            } //Afrique
            btnAsie.setOnClickListener {
                if (imageTotalementVisible) questionAleatoire.checkAnswer(
                    1
                )
            } //Asie
            btnOceanie.setOnClickListener {
                if (imageTotalementVisible) questionAleatoire.checkAnswer(
                    5
                )
            } //Oceanie
            btnSudAmerique.setOnClickListener {
                if (imageTotalementVisible) questionAleatoire.checkAnswer(
                    4
                )
            } //Amérique du sud
            btnNordAmerique.setOnClickListener {
                if (imageTotalementVisible) questionAleatoire.checkAnswer(
                    3
                )
            } //Amérique du nord


            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }

    }


    fun gratte() {
        Log.i("Lafet", "Début du grattage")

        nbrGrattage = nbrGrattage + 1

        if (nbrGrattage == 1){
            iv_gris.visibility = View.INVISIBLE
            Log.i("Lafet", "gris disparu")
        } else if (nbrGrattage == 2){
            iv_niv1.visibility = View.INVISIBLE
            Log.i("Lafet", "niv1 disparu")
        } else if (nbrGrattage == 3) {
            iv_niv2.visibility = View.INVISIBLE
            Log.i("Lafet", "niv2 disparu")
        } else if (nbrGrattage == 4) {
            iv_niv3.visibility = View.INVISIBLE
            Log.i("Lafet", "niv3 disparu")
            imageTotalementVisible = true //image visible
            activerBoutons()
        } else {
            fenetre.removeView(iv_niv4)
            Log.i("Lafet", "iv_gris supprimé après la disparition complète des autres")
        }

    }

     fun activerBoutons() { 
         btnEurope.isEnabled = true
         btnAfrique.isEnabled = true
         btnAsie.isEnabled = true
         btnOceanie.isEnabled = true
         btnSudAmerique.isEnabled = true
         btnNordAmerique.isEnabled = true
    }

    fun desactiverBoutons() {
        btnEurope.isEnabled = false
        btnAfrique.isEnabled = false
        btnAsie.isEnabled = false
        btnOceanie.isEnabled = false
        btnSudAmerique.isEnabled = false
        btnNordAmerique.isEnabled = false
    }



    override fun onPause() {
        gestionnaireCapteur.stop()
        super.onPause()
        VideoActivity.musicPlayer?.pause()
    }

    override fun onResume() {
        gestionnaireCapteur.start()
        super.onResume()
        VideoActivity.musicPlayer?.start()
    }
}