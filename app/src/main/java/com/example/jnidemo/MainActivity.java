package com.example.jnidemo;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private NativeSecurityManager drk_securityManager = new NativeSecurityManager();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView drk_tvStatus = findViewById(R.id.drk_tvStatus);
        TextView drk_tvHello = findViewById(R.id.drk_tvHello);
        TextView drk_tvFact = findViewById(R.id.drk_tvFact);

        int drk_status = drk_securityManager.getSecurityStatus();

        if (drk_status != NativeSecurityManager.STATUS_OK) {
            drk_tvStatus.setTextColor(Color.RED);
            
            switch (drk_status) {
                case NativeSecurityManager.STATUS_TRACE_DETECTED:
                    drk_tvStatus.setText("ALERTE : Debug / ptrace détecté");
                    break;
                case NativeSecurityManager.STATUS_MAPS_SUSPICIOUS:
                    drk_tvStatus.setText("ALERTE : Signatures suspectes (Frida/Magisk)");
                    break;
                case NativeSecurityManager.STATUS_MULTIPLE_SIGNALS:
                    drk_tvStatus.setText("ALERTE CRITIQUE : Environnement compromis");
                    break;
                default:
                    drk_tvStatus.setText("Etat sécurité : Suspect");
            }

            drk_tvHello.setText("Fonction native sensible désactivée");
            drk_tvFact.setText("Calcul natif bloqué");
        } else {
            drk_tvStatus.setText("Etat sécurité : OK");
            drk_tvStatus.setTextColor(Color.parseColor("#2E7D32"));

            drk_tvHello.setText(helloFromJNI());

            int drk_result = factorial(10);
            if (drk_result >= 0) {
                drk_tvFact.setText("Factoriel de 10 = " + drk_result);
            } else {
                drk_tvFact.setText("Erreur factoriel");
            }
        }
    }

    public native String helloFromJNI();
    public native int factorial(int n);
}
