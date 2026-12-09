package comp3350.kaiwe.presentation.model;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.pomodoro.IPomodoroTimerNotifier;
import comp3350.kaiwe.presentation.controller.PomodoroTimerRunningController;

/**
 * PomodoroTimerFragment
 * Responsible for the current state of the view of the pomodoro timer tab
 */

public class PomodoroTimerFragment extends Fragment implements IPomodoroTimerNotifier {

    private Fragment activeSettingsFragment;
    private PomodoroTimerRunningController runningController;

    public PomodoroTimerFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_pomodoro_timer, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        // Display creation screen on first display
        FragmentManager childManager = getChildFragmentManager();
        this.activeSettingsFragment = new PomodoroTimerCreationFragment();

        childManager.beginTransaction()
                .add(R.id.pomodoro_timer_container,
                        this.activeSettingsFragment)
                .commit();
    }

    public void setRunningController(PomodoroTimerRunningController runningController) {
        this.runningController = runningController;
    }

    // Toggle Pomodoro screen to timer creation
    public void runningTimerStarted() {
        FragmentManager childManager = getChildFragmentManager();
        this.activeSettingsFragment = new PomodoroTimerRunningFragment();

        childManager.beginTransaction()
                .replace(R.id.pomodoro_timer_container, this.activeSettingsFragment)
                .commit();
    }

    // Toggle Pomodoro screen to running timer
    public void createTimerStarted() {
        FragmentManager childManager = getChildFragmentManager();
        this.activeSettingsFragment = new PomodoroTimerCreationFragment();

        childManager.beginTransaction()
                .replace(R.id.pomodoro_timer_container, this.activeSettingsFragment)
                .commit();
    }

    public void periodUpdated(boolean onWorkPeriod) {
       if (this.runningController != null) {
           this.runningController.updatePeriod(onWorkPeriod);
       }
    }

    public void sessionCompleted() {
        if (this.runningController != null) {
            this.runningController.sessionComplete();
        }
    }

    public void timerUpdated(long minutes, long seconds) {
        if (this.runningController != null) {
            this.runningController.updateTimer(minutes, seconds);
        }
    }
}