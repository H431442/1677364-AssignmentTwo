package com.example.wackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/** Hosts the 3x3 mole grid and delegates all gameplay to GameLogic. */
public class GameActivity extends AppCompatActivity {
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ArrayList<ImageView> moleViews = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            int id = getResources().getIdentifier("iv_without_mole_0" + i, "id", getPackageName());
            moleViews.add(findViewById(id));
        }

        TextView scoreText = findViewById(R.id.tv_score_text);
        TextView timerText = findViewById(R.id.tv_timer_text);
        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameLogic != null) {
            gameLogic.stopMoleLoop();
        }
    }
}
