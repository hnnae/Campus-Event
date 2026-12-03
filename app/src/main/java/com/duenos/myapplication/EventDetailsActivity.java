
package com.duenos.myapplication;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EventDetailsActivity extends AppCompatActivity {

    private TextView eventTitle;
    private TextView seatCount;
    private TextView venueText;
    private Button openMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_details);

        // TODO 8
        Intent intent = getIntent();

        String title = intent.getStringExtra(IntentKeys.TITLE);
        int seats = intent.getIntExtra(IntentKeys.SEATS, -1);
        String venue = intent.getStringExtra(IntentKeys.VENUE);

        // TODO 9
        eventTitle = findViewById(R.id.eventTitle);
        seatCount = findViewById(R.id.seatCount);
        venueText = findViewById(R.id.venueText);

        if (title == null || title.trim().isEmpty()) {
            title = "Untitled event";
        }

        eventTitle.setText(title);

        if (seats < 0) {
            seatCount.setText("Seats unavailable");
        } else {
            seatCount.setText("Seats: " + seats);
        }

        if (venue == null || venue.trim().isEmpty()) {
            venueText.setText("Venue unavailable");
        } else {
            venueText.setText(venue);
        }

        // TODO 10
        openMap = findViewById(R.id.openMap);

        boolean venueAvailable =
                venue != null && !venue.trim().isEmpty();

        openMap.setEnabled(venueAvailable);

        // TODO 11
        openMap.setOnClickListener(v -> {

            Uri locationUri = Uri.parse(
                    "geo:0,0?q=" + Uri.encode(venue)
            );

            Intent mapIntent = new Intent(
                    Intent.ACTION_VIEW,
                    locationUri
            );

            try {
                startActivity(mapIntent);

            } catch (ActivityNotFoundException e) {
                Toast.makeText(
                        EventDetailsActivity.this,
                        "No map app available.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
