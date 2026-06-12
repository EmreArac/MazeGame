package com.example.mazegame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {

    private int currentRow, currentCol;

    private Button btnLeft, btnRight, btnUp, btnDown;
    private TextView tvCoords;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        btnLeft  = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);
        btnUp    = findViewById(R.id.btnUp);
        btnDown  = findViewById(R.id.btnDown);
        tvCoords = findViewById(R.id.tvCoords);

        int[] start = MazeData.findStartRoom();
        currentRow = start[0];
        currentCol = start[1];

        updateRoom();

        btnLeft.setOnClickListener(v  -> tryMove(MazeData.LEFT));
        btnRight.setOnClickListener(v -> tryMove(MazeData.RIGHT));
        btnUp.setOnClickListener(v    -> tryMove(MazeData.UP));
        btnDown.setOnClickListener(v  -> tryMove(MazeData.DOWN));
    }

    private void tryMove(int direction) {
        if (MazeData.canMove(currentRow, currentCol, direction)) {
            currentRow += MazeData.rowDelta(direction);
            currentCol += MazeData.colDelta(direction);
            updateRoom();
        }
    }

    private void updateRoom() {
        tvCoords.setText("Room: [" + currentRow + ", " + currentCol + "]");

        setButtonState(btnLeft,  MazeData.canMove(currentRow, currentCol, MazeData.LEFT));
        setButtonState(btnRight, MazeData.canMove(currentRow, currentCol, MazeData.RIGHT));
        setButtonState(btnUp,    MazeData.canMove(currentRow, currentCol, MazeData.UP));
        setButtonState(btnDown,  MazeData.canMove(currentRow, currentCol, MazeData.DOWN));

        if (MazeData.isEndRoom(currentRow, currentCol)) {
            Intent intent = new Intent(this, ResultActivity.class);
            startActivity(intent);
            finish();
        }
    }

    private void setButtonState(Button btn, boolean available) {
        if (available) {
            btn.setBackgroundColor(0xFF4CAF50);
            btn.setEnabled(true);
        } else {
            btn.setBackgroundColor(0xFF555555);
            btn.setEnabled(false);
        }
    }
}