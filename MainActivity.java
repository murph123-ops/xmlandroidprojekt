import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    private EditText etLiczby;
    private Button btnSortuj;
    private Button btnWyczysc;
    private TextView tvWynik;
    private TextView tvBlad;
    private int[] liczby = new int[10];
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etLiczby = findViewById(R.id.etLiczby);
        btnSortuj = findViewById(R.id.btnSortuj);
        btnWyczysc = findViewById(R.id.btnWyczysc);
        tvWynik = findViewById(R.id.tvWynik);
        tvBlad = findViewById(R.id.tvBlad);
        btnSortuj.setOnClickListener(v -> {
            String tekst = etLiczby.getText().toString().trim();
            if (tekst.isEmpty()) {
                tvBlad.setText("Blad: Podaj 10 liczb calkowitych!");
                tvWynik.setText("");
                return;
            }
            String[] elementy = tekst.split("[,\\s]+");
            if (elementy.length != 10) {
                tvBlad.setText("Blad: Musisz podac dokladnie 10 liczb!");
                tvWynik.setText("");
                return;
            }
            try {
                for (int i = 0; i < 10; i++) {
                    liczby[i] = Integer.parseInt(elementy[i]);
                }

            } catch (NumberFormatException e) {
                tvBlad.setText("Blad: Wszystkie wartosci musza byc liczbami calkowitymi!");
                tvWynik.setText("");
                return;
            }
            for (int i = 0; i < liczby.length - 1; i++) {
                for (int j = 0; j < liczby.length - 1 - i; j++) {
                    if (liczby[j] < liczby[j + 1]) {
                        int pomocnicza = liczby[j];
                        liczby[j] = liczby[j + 1];
                        liczby[j + 1] = pomocnicza;
                    }
                }
            }
            StringBuilder wynik = new StringBuilder();
            for (int i = 0; i < liczby.length; i++) {
                wynik.append(liczby[i]);
                if (i < liczby.length - 1) {
                    wynik.append(", ");
                }
            }
            tvWynik.setText("Posortowane liczby:\n" + wynik.toString());
            tvBlad.setText("");
        });
        btnWyczysc.setOnClickListener(v -> {
            etLiczby.setText("");
            tvWynik.setText("");
            tvBlad.setText("");
            for (int i = 0; i < liczby.length; i++) {
                liczby[i] = 0;
            }
        });
    }
}
