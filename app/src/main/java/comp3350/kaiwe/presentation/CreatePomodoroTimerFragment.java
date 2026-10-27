package comp3350.kaiwe.presentation;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.NumberPicker;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

public class CreatePomodoroTimerFragment extends Fragment {

    private PomodoroTimerCreationController pomodoroTimerCreationController;
    private ImageButton imageButtonCreateTimer;
    private NumberPicker numberPickerWorkSessionInput;
    private NumberPicker numberPickerBreakSessionInput;
    private NumberPicker numberPickerNumberSessionsInput;


    public CreatePomodoroTimerFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_pomodoro_timer_creation, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        this.imageButtonCreateTimer = view.findViewById(R.id.imageButtonCreateTimer);
        this.numberPickerWorkSessionInput = view.findViewById(R.id.numberPickerWorkSessionInput);
        this.numberPickerBreakSessionInput = view.findViewById(R.id.numberPickerBreakSessionInput);
        this.numberPickerNumberSessionsInput = view.findViewById(R.id.numberPickerNumberSessionsInput);

        this.pomodoroTimerCreationController = ((AppManager) requireActivity().getApplicationContext()).setPomodoroTimerCreationActivity(this);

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

    @Override
    public void onDestroy() {
        super.onDestroy();
        pomodoroTimerCreationController.modelInactive();
    }

    public ImageButton getCreateTimerButton() {
        return this.imageButtonCreateTimer;
    }

    // Transfer to the Pomodoro running screen
    public void switchToRunningTimer() {
//        Intent intent = new Intent(this, PomodoroTimerActivity.class);
//        startActivity(intent);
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