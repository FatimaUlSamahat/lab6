package com.example.lab5_starter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.util.Log;
import androidx.appcompat.app.AlertDialog;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements CityDialogFragment.CityDialogListener {

    private Button addCityButton;
    public FirebaseFirestore db;
    private CollectionReference citiesR;
    private ListView cityListView;

    private ArrayList<City> cityArrayList;
    private ArrayAdapter<City> cityArrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Set views
        addCityButton = findViewById(R.id.buttonAddCity);
        cityListView = findViewById(R.id.listviewCities);

        // create city array
        cityArrayList = new ArrayList<>();
        cityArrayAdapter = new CityArrayAdapter(this, cityArrayList);
        cityListView.setAdapter(cityArrayAdapter);
        db = FirebaseFirestore.getInstance();
        citiesR = db.collection("cities");
//        addDummyData();
        citiesR.addSnapshotListener((value,error)->{
            if (error!=null){
                Log.e("Firestore","Listen failed",error);
                return;
            }
            if (value==null)
            {
                return;
            }
            cityArrayList.clear();
            for(QueryDocumentSnapshot doc: value)
            {
                City c = doc.toObject(City.class);
                if(c.getName()!=null&&c.getProvince()!=null)
                {
                    cityArrayList.add(c);
                }
            }
            cityArrayAdapter.notifyDataSetChanged();
        });
        // set listeners
        addCityButton.setOnClickListener(view -> {
            CityDialogFragment cityDialogFragment = new CityDialogFragment();
            cityDialogFragment.show(getSupportFragmentManager(),"Add City");
        });

        cityListView.setOnItemClickListener((adapterView, view, i, l) -> {
            City city = cityArrayAdapter.getItem(i);
            CityDialogFragment cityDialogFragment = CityDialogFragment.newInstance(city);
            cityDialogFragment.show(getSupportFragmentManager(),"City Details");
        });
        cityListView.setOnItemLongClickListener((parent,view,pos,id)->{
            City citytoD= cityArrayAdapter.getItem(pos);
            new AlertDialog.Builder(MainActivity.this).setTitle("Delete City").setMessage("Delete "+citytoD.getName()+"?").setPositiveButton("Delete",(dialog,which)->deleteCity(citytoD)).setNegativeButton("Cancel",null).show();
            return true;
        });

    }

    @Override
    public void updateCity(City city, String title, String year) {
        String oldN = city.getName();
        city.setName(title);
        city.setProvince(year);
        String newN = city.getName();
        if (oldN!=null &&!oldN.equals(newN))
        {
            citiesR.document(oldN).delete().addOnFailureListener(e->Log.e("Firestore","Old doc delete failed",e));
        }
        citiesR.document(newN).set(city).addOnFailureListener(e->Log.e("Firestore","Update failed",e));

        // Updating the database using delete + addition
    }

    @Override
    public void addCity(City city){
        citiesR.document(city.getName()).set(city).addOnFailureListener(e->Log.e("Firestore","Add failed", e));

    }

    public void addDummyData(){
        City m1 = new City("Edmonton", "AB");
        City m2 = new City("Vancouver", "BC");
        cityArrayList.add(m1);
        cityArrayList.add(m2);
        cityArrayAdapter.notifyDataSetChanged();
    }
    public void deleteCity(City city)
    {
        citiesR.document(city.getName()).delete().addOnFailureListener(e->Log.e("Firestore","Delete failed",e));
    }

}