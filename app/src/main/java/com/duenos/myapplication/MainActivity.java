
package com.duenos.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // TODO 3
        EditText eventInput = findViewById(R.id.eventInput);
        EditText seatInput = findViewById(R.id.seatInput);
        Button openDetails = findViewById(R.id.openDetails);

        openDetails.setOnClickListener(v -> {

            // TODO 4
            String title = eventInput.getText().toString().trim();

            if (title.isEmpty()) {
                eventInput.setError("Enter an event title");
                return;
            }

            // TODO 5
            String seatsText = seatInput.getText().toString().trim();

            int seats;

            try {
                if (seatsText.isEmpty()) {
                    throw new NumberFormatException();
                }

                seats = Integer.parseInt(seatsText);

                if (seats < 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {
                seatInput.setError(
                        "Enter a whole number of 0 or more"
                );
                return;
            }

            // TODO 6
            Intent intent = new Intent(
                    MainActivity.this,
                    EventDetailsActivity.class
            );

            intent.putExtra(IntentKeys.TITLE, title);
            intent.putExtra(IntentKeys.SEATS, seats);
            intent.putExtra(IntentKeys.VENUE, "National University Manila");

            // TODO 7
            startActivity(intent);
        });
    }
}
