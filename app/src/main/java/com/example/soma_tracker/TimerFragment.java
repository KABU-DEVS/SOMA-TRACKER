package com.example.soma_tracker;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class TimerFragment extends Fragment {

    private TextView timerDisplay;
    private TextView timerStatus;
    private AutoCompleteTextView subjectPicker;
    private TextInputEditText workDurationInput;
    private TextInputEditText breakDurationInput;
    private MaterialButton btnStartPause;

    private CountDownTimer countDownTimer;
    private boolean isTimerRunning;
    private long timeLeftInMillis;
    private boolean isWorkMode = true;

    private static final String PREFS_NAME = "SomaTrackerPrefs";
    private static final String KEY_SESSIONS = "saved_sessions";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_timer, container, false);

        timerDisplay = view.findViewById(R.id.timer_display);
        timerStatus = view.findViewById(R.id.timer_status);
        subjectPicker = view.findViewById(R.id.subject_picker);
        workDurationInput = view.findViewById(R.id.work_duration_input);
        breakDurationInput = view.findViewById(R.id.break_duration_input);
        btnStartPause = view.findViewById(R.id.btn_start_pause);
        MaterialButton btnStop = view.findViewById(R.id.btn_stop);

        setupSubjectPicker();

        btnStartPause.setOnClickListener(v -> {
            if (isTimerRunning) {
                pauseTimer();
            } else {
                startTimer();
            }
        });

        btnStop.setOnClickListener(v -> stopTimer());

        updateCountDownText();

        return view;
    }

    private void setupSubjectPicker() {
        String[] subjects = {"Mathematics", "Physics", "Computer Science", "History", "Literature"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, subjects);
        subjectPicker.setAdapter(adapter);
    }

    private void startTimer() {
        if (countDownTimer == null) {
            String durationStr;
            if (isWorkMode && workDurationInput.getText() != null) {
                durationStr = workDurationInput.getText().toString();
            } else if (!isWorkMode && breakDurationInput.getText() != null) {
                durationStr = breakDurationInput.getText().toString();
            } else {
                durationStr = "";
            }
            int durationMin = isWorkMode ? 25 : 5;
            try {
                if (!durationStr.isEmpty()) {
                    durationMin = Integer.parseInt(durationStr);
                }
            } catch (NumberFormatException e) {
                // Keep default
            }
            timeLeftInMillis = durationMin * 60000L;
        }

        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateCountDownText();
            }

            @Override
            public void onFinish() {
                isTimerRunning = false;
                if (isWorkMode) {
                    saveSession();
                    Toast.makeText(getContext(), R.string.session_saved, Toast.LENGTH_SHORT).show();
                    switchToBreak();
                } else {
                    switchToWork();
                }
            }
        }.start();

        isTimerRunning = true;
        btnStartPause.setText(R.string.timer_pause);
        btnStartPause.setIconResource(android.R.drawable.ic_media_pause);
        workDurationInput.setEnabled(false);
        breakDurationInput.setEnabled(false);
    }

    private void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isTimerRunning = false;
        btnStartPause.setText(R.string.timer_start);
        btnStartPause.setIconResource(android.R.drawable.ic_media_play);
    }

    private void stopTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
        isTimerRunning = false;
        isWorkMode = true;
        timerStatus.setText(R.string.work_time);
        timeLeftInMillis = 0;
        updateCountDownText();
        btnStartPause.setText(R.string.timer_start);
        btnStartPause.setIconResource(android.R.drawable.ic_media_play);
        workDurationInput.setEnabled(true);
        breakDurationInput.setEnabled(true);
    }

    private void switchToBreak() {
        isWorkMode = false;
        timerStatus.setText(R.string.break_time);
        countDownTimer = null;
        startTimer();
    }

    private void switchToWork() {
        isWorkMode = true;
        timerStatus.setText(R.string.work_time);
        countDownTimer = null;
        stopTimer();
    }

    private void updateCountDownText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;

        String timeLeftFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        timerDisplay.setText(timeLeftFormatted);
    }

    private void saveSession() {
        String subject = "General";
        if (subjectPicker.getText() != null) {
            String selected = subjectPicker.getText().toString();
            if (!selected.isEmpty()) {
                subject = selected;
            }
        }
        
        int durationMin = 25;
        if (workDurationInput.getText() != null) {
            String durationStr = workDurationInput.getText().toString();
            try {
                if (!durationStr.isEmpty()) {
                    durationMin = Integer.parseInt(durationStr);
                }
            } catch (NumberFormatException ignored) {}
        }

        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String currentSessions = prefs.getString(KEY_SESSIONS, "");
        String newSession = subject + " - " + durationMin + " mins at " + System.currentTimeMillis() + ";";
        prefs.edit().putString(KEY_SESSIONS, currentSessions + newSession).apply();
    }
}