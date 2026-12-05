package comp3350.kaiwe.presentation.model;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.NumberPicker;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.controller.PomodoroTimerCreationController;

/**
 * PomodoroTimerCreationFragment
 * Responsible for the current state of the view of pomodoro timer creation
 */

public class PomodoroTimerCreationFragment extends Fragment {

    private PomodoroTimerCreationController pomodoroTimerCreationController;
    private ImageButton imageButtonCreateTimer;
    private NumberPicker numberPickerWorkSessionInput;
    private NumberPicker numberPickerBreakSessionInput;
    private NumberPicker numberPickerNumberSessionsInput;

    public PomodoroTimerCreationFragment() {
        super(R.layout.fragment_pomodoro_timer_creation);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);
        this.imageButtonCreateTimer = view.findViewById(R.id.imageButtonCreateTimer);
        this.numberPickerWorkSessionInput = view.findViewById(R.id.numberPickerWorkSessionInput);
        this.numberPickerBreakSessionInput = view.findViewById(R.id.numberPickerBreakSessionInput);
        this.numberPickerNumberSessionsInput = view.findViewById(R.id.numberPickerNumberSessionsInput);

        updateNumberPickerColours();

        this.pomodoroTimerCreationController = new PomodoroTimerCreationController(
                ((AppManager) requireActivity().getApplicationContext()).getPomodoroTimerManager(),
                this);

        int minPeriodMinutes = this.pomodoroTimerCreationController.getMinPeriodMinutes();
        int maxPeriodMinutes = this.pomodoroTimerCreationController.getMaxPeriodMinutes();
        int maxNumSessions = this.pomodoroTimerCreationController.getMaxNumSessions();

        // Set upper and lower bounds of number pickers
        numberPickerWorkSessionInput.setMinValue(minPeriodMinutes);
        numberPickerWorkSessionInput.setMaxValue(maxPeriodMinutes);

        numberPickerBreakSessionInput.setMinValue(minPeriodMinutes);
        numberPickerBreakSessionInput.setMaxValue(maxPeriodMinutes);

        numberPickerNumberSessionsInput.setMinValue(1);
        numberPickerNumberSessionsInput.setMaxValue(maxNumSessions);

        // Set the default value to the middle of the range
        numberPickerWorkSessionInput.setValue((maxPeriodMinutes + minPeriodMinutes) / 2);
        numberPickerBreakSessionInput.setValue((maxPeriodMinutes + minPeriodMinutes) / 2);
        numberPickerNumberSessionsInput.setValue((maxNumSessions + 1) / 2);
    }

    public void updateNumberPickerColours() {
        for (int i = 0; i < this.numberPickerWorkSessionInput.getChildCount(); i++) {
            View child = numberPickerWorkSessionInput.getChildAt(i);

            if (child instanceof EditText) {
                ((EditText) child).setTextColor(Color.WHITE);
            }
        }
        for (int i = 0; i < this.numberPickerBreakSessionInput.getChildCount(); i++) {
            View child = numberPickerBreakSessionInput.getChildAt(i);

            if (child instanceof EditText) {
                ((EditText) child).setTextColor(Color.WHITE);
            }
        }
        for (int i = 0; i < this.numberPickerNumberSessionsInput.getChildCount(); i++) {
            View child = numberPickerNumberSessionsInput.getChildAt(i);

            if (child instanceof EditText) {
                ((EditText) child).setTextColor(Color.WHITE);
            }
        }
    }

    public ImageButton getCreateTimerButton() {
        return this.imageButtonCreateTimer;
    }

    public NumberPicker getWorkSessionsNumberPicker() {
        return this.numberPickerWorkSessionInput;
    }

    public NumberPicker getBreakSessionsNumberPicker() {
        return this.numberPickerBreakSessionInput;
    }

    public NumberPicker getNumSessionsNumberPicker() {
        return this.numberPickerNumberSessionsInput;
    }

    public int getWorkSessionMinutes() {
        return this.numberPickerWorkSessionInput.getValue();
    }
    public int getBreakSessionMinutes() {
        return this.numberPickerBreakSessionInput.getValue();
    }
    public int getNumSessions() {
        return this.numberPickerNumberSessionsInput.getValue();
    }
}
