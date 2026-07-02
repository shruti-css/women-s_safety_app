package com.example.womensafetyai.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.womensafetyai.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class EmergencyContactActivity extends AppCompatActivity {

    EditText contact1, contact2, contact3;
    Button saveBtn;

    FirebaseAuth mAuth;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_contact);

        // Initialize UI
        contact1 = findViewById(R.id.contact1);
        contact2 = findViewById(R.id.contact2);
        contact3 = findViewById(R.id.contact3);
        saveBtn = findViewById(R.id.saveBtn);

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        // Load existing contacts
        loadExistingContacts();

        // Save button
        saveBtn.setOnClickListener(v -> saveContacts());
    }

    // 🔄 Load data from Firebase (Auto-fill fields)
    private void loadExistingContacts() {

        if (mAuth.getCurrentUser() == null) return;

        String userId = mAuth.getCurrentUser().getUid();

        databaseReference.child(userId)
                .addListenerForSingleValueEvent(new ValueEventListener() {

                    @Override
                    public void onDataChange(DataSnapshot snapshot) {

                        if (snapshot.exists()) {

                            contact1.setText(snapshot.child("contact1").getValue(String.class));
                            contact2.setText(snapshot.child("contact2").getValue(String.class));
                            contact3.setText(snapshot.child("contact3").getValue(String.class));
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        Toast.makeText(EmergencyContactActivity.this,
                                "Failed to load contacts",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // 💾 Save contacts to Firebase
    private void saveContacts() {

        String c1 = contact1.getText().toString().trim();
        String c2 = contact2.getText().toString().trim();
        String c3 = contact3.getText().toString().trim();

        // Validation
        if (c1.isEmpty() && c2.isEmpty() && c3.isEmpty()) {
            Toast.makeText(this, "Add at least one contact", Toast.LENGTH_SHORT).show();
            return;
        }

        if (mAuth.getCurrentUser() == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = mAuth.getCurrentUser().getUid();

        // Save to Firebase
        databaseReference.child(userId).child("contact1").setValue(c1);
        databaseReference.child(userId).child("contact2").setValue(c2);
        databaseReference.child(userId).child("contact3").setValue(c3);

        Toast.makeText(this, "Contacts Saved Successfully", Toast.LENGTH_SHORT).show();

        // Go back to list screen
        startActivity(new Intent(this, EmergencyContactListActivity.class));
        finish();
    }
}