package exoCalculatrice;

// ===== Classe logique : Calculateur.java =====
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;


/**
 * Classe qui gère UNIQUEMENT la logique de calcul
 */
public class Calculateur {

    private double nombre1;
    private String operateur;
    private boolean attenteSecondNombre;

    public Calculateur() {
        reset();
    }

    public void setNombre(double n) {
        if (!attenteSecondNombre) {
            nombre1 = n;
        } else {
            nombre1 = calculer(nombre1, n, operateur);
            attenteSecondNombre = false;
        }
    }

    public void setOperateur(String op) {
        operateur = op;
        attenteSecondNombre = true;
    }

    public double getResultat() {
        return nombre1;
    }

    private double calculer(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b == 0 ? 0 : a / b;
            default: return b;
        }
    }

    public void reset() {
        nombre1 = 0;
        operateur = "";
        attenteSecondNombre = false;
    }
}
