package cib.erpipa.fitness.data

import android.content.Context

class Profile {

    var nom: String = ""
    var email: String = ""
    var dataNacimiento: String = ""
    var genero: String = ""
    var peso: Double = 0.0
    var altura: Int = 0
    var objetivo: String = ""

    fun llegirNom(context: Context): String {
        nom = SharedPreferencesManager.getInstance(context).getString("nom", "")
        return nom
    }

    fun guardarNom(context: Context, nouNom: String) {
        nom = nouNom
        SharedPreferencesManager.getInstance(context).putString("nom", nouNom)
    }

    fun llegirPerfil(context: Context) {
        val prefs = SharedPreferencesManager.getInstance(context)
        nom = prefs.getString("nom", "")
        email = prefs.getString("email", "")
        dataNacimiento = prefs.getString("dataNacimiento", "")
        genero = prefs.getString("genero", "")
        peso = prefs.getFloat("peso", 0f).toDouble()
        altura = prefs.getInt("altura", 0)
        objetivo = prefs.getString("objetivo", "")
    }
    // añadida nueva rama el pibe

    fun guardarPerfil(context: Context) {
        val prefs = SharedPreferencesManager.getInstance(context)
        prefs.putString("nom", nom)
        prefs.putString("email", email)
        prefs.putString("dataNacimiento", dataNacimiento)
        prefs.putString("genero", genero)
        prefs.putFloat("peso", peso.toFloat())
        prefs.putInt("altura", altura)
        prefs.putString("objetivo", objetivo)
    }
}
