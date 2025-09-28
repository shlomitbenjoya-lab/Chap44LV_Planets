package shlomit.benjoya.chap44lv_planets;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener{
    ArrayList<String> planets; //list of planets
    private ListView lvPlanets;//list view variable to hold the list of planets
    TTSManager ttsManager=null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ttsManager = new TTSManager(this);

        lvPlanets = (ListView) findViewById( R.id.lvPlanets );
        //ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, planets);

        planets = new ArrayList<>();
        planets.add("Jupiter");
        planets.add("Saturn");
        planets.add("Uranus");
        planets.add("Neptune");
        planets.add("Mercury");
        planets.add("Venus");
        planets.add("Earth");
        planets.add("Mars");
        //Q: what will happen if we write the next line of code above creating the planet obj?
        ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, planets);
        lvPlanets.setAdapter(adapter);
        lvPlanets.setOnItemClickListener(this);

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        ttsManager.shutdown();
    }


    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
        //Toast.makeText(this, adapterView.getItemAtPosition(position).toString(), Toast.LENGTH_LONG).show();
        speakOnClick(adapterView, view, position);
    }

    public void speakOnClick(AdapterView<?> adapterView, View v, int position) {

        String text = adapterView.getItemAtPosition(position).toString();
        ttsManager.speak(text,true);
    }

}