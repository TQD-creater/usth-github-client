package com.usth.githubclient.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.usth.githubclient.R;
import com.usth.githubclient.fragments.UserProfileFragment;

public class UserProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, new UserProfileFragment())
                .commit();
    }
}
