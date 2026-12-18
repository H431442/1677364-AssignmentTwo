package com.example.wackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/** Displays the five highest scores from the Leaderboard singleton. */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        for (int i = 1; i <= 5; i++) {
            int avatarId = getResources().getIdentifier("iv_leaderboard_avatar" + i, "id", getPackageName());
            int nameId = getResources().getIdentifier("tv_leaderboard_name" + i, "id", getPackageName());
            int scoreId = getResources().getIdentifier("tv_leaderboard_score" + i, "id", getPackageName());
            ImageView avatar = findViewById(avatarId);
            TextView name = findViewById(nameId);
            TextView score = findViewById(scoreId);

            if (i <= players.size()) {
                Player player = players.get(i - 1);
                avatar.setImageDrawable(player.getPlayerAvatar());
                name.setText(player.getPlayerName());
                score.setText(String.valueOf(player.getPlayerScore()));
            } else {
                avatar.setImageResource(R.drawable.img_grey_mole);
                name.setText("");
                score.setText("");
            }
        }
    }
}
