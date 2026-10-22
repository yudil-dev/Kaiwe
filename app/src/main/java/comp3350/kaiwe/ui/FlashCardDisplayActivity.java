package comp3350.kaiwe.ui;

import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.NavigationBarController;

public class FlashCardDisplayActivity extends AppCompatActivity {


    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        BottomNavigationView navigationBar = findViewById(R.id.navigationBarPractice);
        navigationBar.setSelectedItemId(R.id.nav_practice);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer, R.id.nav_practice);
    }

}
