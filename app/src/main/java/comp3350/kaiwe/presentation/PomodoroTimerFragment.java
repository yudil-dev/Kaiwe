package comp3350.kaiwe.presentation;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import comp3350.kaiwe.R;

public class PomodoroTimerFragment extends Fragment {

    private Fragment activeSettingsFragment;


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

        FragmentManager childManager = getChildFragmentManager();

        this.activeSettingsFragment = new PomodoroTimerCreationFragment();

        childManager.beginTransaction()
                .add(R.id.pomodoro_timer_container,
                        this.activeSettingsFragment)
                .commit();
    }

    public void switchToRunningTimer() {
        FragmentManager childManager = getChildFragmentManager();

        this.activeSettingsFragment = new PomodoroTimerRunningFragment();

        childManager.beginTransaction()
                .replace(R.id.pomodoro_timer_container, this.activeSettingsFragment)
                .commit();
    }

    public void switchToCreateTimer() {
        FragmentManager childManager = getChildFragmentManager();

        this.activeSettingsFragment = new PomodoroTimerCreationFragment();

        childManager.beginTransaction()
                .replace(R.id.pomodoro_timer_container, this.activeSettingsFragment)
                .commit();
    }

}