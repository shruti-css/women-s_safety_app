package com.example.womensafetyai.utils;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.widget.Toast;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import androidx.core.app.ActivityCompat;
import com.google.firebase.auth.FirebaseAuth;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class LocationHelper {

    public static void getLocationAndSendSMS(Activity activity) {

        FusedLocationProviderClient fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(activity);

        if (ActivityCompat.checkSelfPermission(activity,
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(activity,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    101);
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(activity, location -> {

                    if (location != null) {

                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();

                        String message =
                                "🚨 HELP! I am in danger\n\nLocation:\nhttps://maps.google.com/?q="
                                        + latitude + "," + longitude;

                        sendSMSToFirebaseContacts(activity,message);
                    } else {

                        Toast.makeText(activity,
                                "Location not available",
                                Toast.LENGTH_LONG).show();

                        // send SMS without location
                        SMSHelper.sendSMS(activity,
                                "8452059757",
                                "🚨 HELP! I am in danger. Location unavailable.");
                    }

                });
    }
    public static void startLiveTracking(Activity activity) {

        FusedLocationProviderClient fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(activity);

        if (ActivityCompat.checkSelfPermission(activity,
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(activity,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    101);
            return;
        }

        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(5000);

        LocationCallback locationCallback = new LocationCallback() {

            @Override
            public void onLocationResult(LocationResult locationResult) {

                double latitude = locationResult.getLastLocation().getLatitude();
                double longitude = locationResult.getLastLocation().getLongitude();

                String message =
                        "🚨 HELP! I am in danger\n\nLocation:\nhttps://maps.google.com/?q="
                                + latitude + "," + longitude;

                sendSMSToFirebaseContacts(activity,message);

                // STOP LOCATION UPDATES
                fusedLocationClient.removeLocationUpdates(this);
            }
        };

        fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                Looper.getMainLooper()
        );
    }
    private static void sendSMSToFirebaseContacts(Activity activity, String message){

        FirebaseAuth mAuth = FirebaseAuth.getInstance();

        String userId = mAuth.getCurrentUser().getUid();

        DatabaseReference db = FirebaseDatabase
                .getInstance()
                .getReference("users")
                .child(userId);

        db.addListenerForSingleValueEvent(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot snapshot) {

                for(DataSnapshot contact : snapshot.getChildren()){

                    String phone = contact.getValue(String.class);

                    if(phone != null && !phone.isEmpty()){

                        SMSHelper.sendSMS(activity, phone, message);

                    }
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });
    }
}