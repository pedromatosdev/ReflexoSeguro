package br.com.reflexoseguro;

import android.app.*; import android.os.*; import android.widget.*; import android.content.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView record;
    @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_main);record=findViewById(R.id.record);
        findViewById(R.id.start).setOnClickListener(v->{String p=getSharedPreferences("game",0).getString("player",""); if(p.isEmpty()){EditText e=new EditText(this);e.setHint("Seu apelido");new AlertDialog.Builder(this).setTitle("Como podemos chamar você?").setView(e).setPositiveButton("Continuar",(d,w)->{String name=e.getText().toString().trim();getSharedPreferences("game",0).edit().putString("player",name.isEmpty()?"Jogador":name).apply();startActivity(new Intent(this,GameActivity.class));}).setNegativeButton("Cancelar",null).show();}else startActivity(new Intent(this,GameActivity.class));});
        findViewById(R.id.history).setOnClickListener(v->startActivity(new Intent(this,HistoryActivity.class)));
    }
    @Override protected void onResume(){super.onResume(); if(record!=null) record.setText("Seu recorde: "+getSharedPreferences("game",0).getInt("best",0));}
}
