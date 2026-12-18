package com.example.wackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/** Collects the player's name and avatar colour, then updates the leaderboard. */
public class PlayerActivity extends AppCompatActivity {
    public static final String EXTRA_FINAL_SCORE = "final_score";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText("Score: " + finalScore);
        rg_avatar.check(R.id.rb_purple);
    }

    public void onClickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError("Please enter your name");
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        int checkedId = rg_avatar.getCheckedRadioButtonId();
        int avatarDrawable;
        // Non-transitive R class fields are not compile-time constants, so use if/else.
        if (checkedId == R.id.rb_grey) {
            avatarDrawable = R.drawable.img_grey_mole;
        } else if (checkedId == R.id.rb_blue) {
            avatarDrawable = R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            avatarDrawable = R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            avatarDrawable = R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_pink) {
            avatarDrawable = R.drawable.img_pink_mole;
        } else {
            avatarDrawable = R.drawable.img_purple_mole;
        }

        Player player = new Player(name, getDrawable(avatarDrawable), finalScore);
        leaderboardInstance.updateLeaderboard(player);

        // State diagram: "Submit" button clicked -> LeaderboardActivity active
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
