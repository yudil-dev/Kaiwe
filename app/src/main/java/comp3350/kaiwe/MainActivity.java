package comp3350.kaiwe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.kaiwe.presentation.DeckDisplayActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button studyButton = findViewById(R.id.study);
        studyButton.setOnClickListener(v -> openDeck());
    }

    private void openDeck() {
        Intent intent = new Intent(this, DeckDisplayActivity.class);
        startActivity(intent);
    }


}