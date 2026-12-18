package com.example.wackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Encapsulates the complete Whack-a-Mole game loop:
 *  - a Handler posts a Runnable that reveals a random mole every MOLE_DISPLAY_TIME
 *  - a CountDownTimer ends the game after GAME_DURATION (30 seconds)
 *  - tapping a visible mole awards one point and hides it immediately
 *
 * Uses a Handler (Appendix E.1) rather than blocking the UI thread, and a
 * CountDownTimer (Appendix E.2) for the fixed 30-second round.
 * Corresponds to the GameLogic class in Appendix D (UML Class Diagram).
 */
public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    private int currentScore = 0;
    private int timeRemaining = 30;
    private int currentMoleIndex = -1;

    private final Handler moleHandler = new Handler();
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();

    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning = false;
    private final Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        for (int i = 0; i < moleViews.size(); i++) {
            final Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);
            // Register the tap listener once so scoring uses only UML-listed members.
            moleViews.get(i).setOnClickListener(v -> onMoleTapped(mole));
        }
        updateScoreText();
        timerTextView.setText("Timer: " + timeRemaining);
    }

    /** Start both the 30-second countdown and the repeating mole loop. */
    public void startGame() {
        isGameRunning = true;
        currentScore = 0;
        currentMoleIndex = -1;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000L);
                timerTextView.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText("Timer: 0");
                isGameRunning = false;
                stopMoleLoop();
                hideMole();

                // State diagram: "Countdown timer finishes" -> PlayerActivity active
                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
                context.startActivity(intent);
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };
        gameTimer.start();
    }

    public void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                hideMole();
                int nextIndex = random.nextInt(moles.size());
                // Avoid repeating the same hole twice in a row.
                if (moles.size() > 1 && nextIndex == currentMoleIndex) {
                    nextIndex = (nextIndex + 1) % moles.size();
                }
                showMole(nextIndex);
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    public void stopMoleLoop() {
        isGameRunning = false;
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
        if (gameTimer != null) {
            gameTimer.cancel();
        }
    }

    /** Reveal a mole in the given hole (0..8). */
    public void showMole(int index) {
        hideMole();
        if (index < 0 || index >= moles.size()) {
            return;
        }
        Mole mole = moles.get(index);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
        mole.setVisible(true);
        currentMoleIndex = index;
    }

    /** Hide the currently visible mole, if any. */
    public void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            Mole mole = moles.get(currentMoleIndex);
            mole.getImageView().setImageResource(R.drawable.img_without_mole);
            mole.setVisible(false);
        }
        currentMoleIndex = -1;
    }

    public void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    /** Award one point only when a visible mole is tapped. */
    private void onMoleTapped(Mole mole) {
        if (!isGameRunning || !mole.isVisible()) {
            return;
        }
        currentScore++;
        updateScoreText();
        hideMole();
    }
}
