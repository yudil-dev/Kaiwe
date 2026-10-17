package presentation;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.NumberPicker;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

public class PomodoroTimerCreationModel extends AppCompatActivity {

    private PomodoroTimerCreationController pomodoroTimerCreationController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pomodoro_timer_creation_view);

        this.pomodoroTimerCreationController = AppManager.setPomodoroTimerCreationActivity(this);

    }

    public ImageButton getCreateTimerButton() {
        return findViewById(R.id.imageButtonCreateTimer);
    }

//    public int getWorkSessionMinutes() {
//        //return findViewById(R.id.numberPickerNumberSessionsInput).get
//    }
}