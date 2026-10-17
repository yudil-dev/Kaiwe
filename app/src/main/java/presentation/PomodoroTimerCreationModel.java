package presentation;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.NumberPicker;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

public class PomodoroTimerCreationModel extends AppCompatActivity {

    private PomodoroTimerCreationController pomodoroTimerCreationController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pomodoro_timer_creation_view);

        AppManager.setContext(this);
        this.pomodoroTimerCreationController = AppManager.setPomodoroTimerCreationActivity(this);

        NumberPicker workSessionMinutes = findViewById(R.id.numberPickerWorkSessionInput);
        workSessionMinutes.setMinValue(this.pomodoroTimerCreationController.getMinPeriodMinutes());
        workSessionMinutes.setMaxValue(this.pomodoroTimerCreationController.getMaxPeriodMinutes());

        NumberPicker breakSessionMinutes = findViewById(R.id.numberPickerBreakSessionInput);
        breakSessionMinutes.setMinValue(this.pomodoroTimerCreationController.getMinPeriodMinutes());
        breakSessionMinutes.setMaxValue(this.pomodoroTimerCreationController.getMaxPeriodMinutes());

        NumberPicker numSessions = findViewById(R.id.numberPickerNumberSessionsInput);
        numSessions.setMinValue(1);
        numSessions.setMaxValue(this.pomodoroTimerCreationController.getMaxNumSessions());
    }

    public ImageButton getCreateTimerButton() {
        return findViewById(R.id.imageButtonCreateTimer);
    }

    public int getWorkSessionMinutes() {
        NumberPicker numberPicker = findViewById(R.id.numberPickerWorkSessionInput);
        return numberPicker.getValue();
    }
    public int getBreakSessionMinutes() {
        NumberPicker numberPicker = findViewById(R.id.numberPickerBreakSessionInput);
        return numberPicker.getValue();
    }

    public int getNumSessions() {
        NumberPicker numberPicker = findViewById(R.id.numberPickerNumberSessionsInput);
        return numberPicker.getValue();
    }

}