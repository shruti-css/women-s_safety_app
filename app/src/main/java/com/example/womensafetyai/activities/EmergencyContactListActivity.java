package com.example.womensafetyai.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.womensafetyai.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

public class EmergencyContactListActivity extends AppCompatActivity {

    TextView contact1, contact2, contact3;
    Button editBtn;

    FirebaseAuth mAuth;
    DatabaseReference db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_contact_list);

        contact1 = findViewById(R.id.c1);
        contact2 = findViewById(R.id.c2);
        contact3 = findViewById(R.id.c3);
        editBtn = findViewById(R.id.editBtn);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseDatabase.getInstance().getReference("users");

        loadContacts();

        editBtn.setOnClickListener(v ->
                startActivity(new Intent(this, EmergencyContactActivity.class)));
    }

    private void loadContacts() {

        String userId = mAuth.getCurrentUser().getUid();

        db.child(userId).addListenerForSingleValueEvent(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot snapshot) {

                contact1.setText("👩 " + snapshot.child("contact1").getValue(String.class));
                contact2.setText("👨 " + snapshot.child("contact2").getValue(String.class));
                contact3.setText("👩‍🦰 " + snapshot.child("contact3").getValue(String.class));
            }

            @Override
            public void onCancelled(DatabaseError error) { }
        });
    }
}