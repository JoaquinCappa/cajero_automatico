package infraestructura;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import com.example.tubanco.R;

public class MainActivity extends Activity {

    TextView bienvenida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bienvenida = findViewById(R.id.tvBienvenida);

        String nombre = getIntent().getStringExtra("nombre");
        bienvenida.setText("Bienvenido/a, " + nombre);
    }
}

