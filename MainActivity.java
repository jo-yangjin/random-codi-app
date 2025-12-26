package com.cookandroid.what_should_i_wear_today;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private ImageView imageView;
    private Button randomButton;
    private Spinner seasonSpinner;
    private ImageButton favoriteButton;

    private String selectedSeason = "봄";
    private int currentImageResId;

    private SharedPreferences prefs;
    private static final String PREF_NAME = "FavoritePrefs";
    private static final String KEY_FAVORITES = "favorites";


    // 계절별 코디 이미지 배열
    private int[] springOutfits = {
            R.drawable.coordi_spring1,
            R.drawable.coordi_spring2,
            R.drawable.coordi_spring3,
            R.drawable.coordi_spring4,
            R.drawable.coordi_spring5,
            R.drawable.coordi_spring6,
            R.drawable.coordi_spring7,
            R.drawable.coordi_spring8,
            R.drawable.coordi_spring9
    };

    private int[] summerOutfits = {
            R.drawable.coordi_summer1,
            R.drawable.coordi_summer2,
            R.drawable.coordi_summer3,
            R.drawable.coordi_summer4,
            R.drawable.coordi_summer5,
            R.drawable.coordi_summer6,
            R.drawable.coordi_summer7,
            R.drawable.coordi_summer8,
            R.drawable.coordi_summer9
    };

    private int[] autumnOutfits = {
            R.drawable.coordi_autumn1,
            R.drawable.coordi_autumn2,
            R.drawable.coordi_autumn3,
            R.drawable.coordi_autumn4,
            R.drawable.coordi_autumn5,
            R.drawable.coordi_autumn6,
            R.drawable.coordi_autumn7,
            R.drawable.coordi_autumn8,
            R.drawable.coordi_autumn9
    };

    private int[] winterOutfits = {
            R.drawable.coordi_winter1,
            R.drawable.coordi_winter2,
            R.drawable.coordi_winter3,
            R.drawable.coordi_winter4,
            R.drawable.coordi_winter5,
            R.drawable.coordi_winter6,
            R.drawable.coordi_winter7,
            R.drawable.coordi_winter8,
            R.drawable.coordi_winter9
    };

    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        randomButton = findViewById(R.id.randomButton);
        seasonSpinner = findViewById(R.id.seasonSpinner);
        favoriteButton = findViewById(R.id.favoriteButton);

        prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        seasonSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedSeason = parent.getItemAtPosition(position).toString();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        randomButton.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                int[] selectedOutfits = getOutfitsBySeason(selectedSeason);
                int index = new Random().nextInt(selectedOutfits.length);
                currentImageResId = selectedOutfits[index];
                imageView.setImageResource(currentImageResId);
                updateFavoriteIcon();
            }
        });

        favoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                toggleFavorite(currentImageResId);
            }
        });
    }

    private int[] getOutfitsBySeason(String season) {
        switch (season) {
            case "여름": return summerOutfits;
            case "가을": return autumnOutfits;
            case "겨울": return winterOutfits;
            case "봄":
            default: return springOutfits;
        }
    }

    private void toggleFavorite(int imageResId) {
        Set<String> favorites = new HashSet<>(prefs.getStringSet(KEY_FAVORITES, new HashSet<>()));
        String key = String.valueOf(imageResId);
        if (favorites.contains(key)) {
            favorites.remove(key);
            Toast.makeText(this, "즐겨찾기 제거됨", Toast.LENGTH_SHORT).show();
        } else {
            favorites.add(key);
            Toast.makeText(this, "즐겨찾기 추가됨", Toast.LENGTH_SHORT).show();
        }
        prefs.edit().putStringSet(KEY_FAVORITES, favorites).apply();
        updateFavoriteIcon();
    }

    private void updateFavoriteIcon() {
        Set<String> favorites = prefs.getStringSet(KEY_FAVORITES, new HashSet<>());
        String key = String.valueOf(currentImageResId);
        if (favorites.contains(key)) {
            favoriteButton.setImageResource(R.drawable.ic_star); // 찜됨 아이콘
        } else {
            favoriteButton.setImageResource(R.drawable.ic_star_border); // 찜 아님 아이콘
        }
    }
}