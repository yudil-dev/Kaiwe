package comp3350.kaiwe.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.FlashCardManager;
import comp3350.kaiwe.model.FlashCard;

public class FlashCardDisplayActivity extends AppCompatActivity implements IFlashCardDisplay {
    private FlashCardDisplayController controller;
    private TextView promptTextView;
    private TextView answerTextView;


    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.flashcard_display_activity);

        promptTextView = findViewById(R.id.prompt_text);
        answerTextView = findViewById(R.id.answer_text);

        controller = new FlashCardDisplayController(this, AppManager.getFlashCardManager());

        Button revealAnswerButton = findViewById(R.id.reveal_answer_button);
        revealAnswerButton.setOnClickListener(v -> controller.onRevealAnswerClicked());

        controller.init();
    }

    public void revealAnswer(String answer) {
        answerTextView.setText(answer);
        answerTextView.setVisibility(View.VISIBLE);
    }

    public void showPrompt(String prompt) {
        promptTextView.setText(prompt);
        answerTextView.setVisibility(View.INVISIBLE);
    }
}
