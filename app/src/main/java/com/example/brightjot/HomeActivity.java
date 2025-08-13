package com.example.brightjot;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.brightjot.Fragment.MusicFragment;
import com.example.brightjot.Fragment.ChatFragment;
import com.example.brightjot.Fragment.NotesFragment;
import com.example.brightjot.Fragment.ProfileFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    public boolean Doubletap = false;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.homemain);

        preferences = PreferenceManager.getDefaultSharedPreferences(HomeActivity.this);
        editor = preferences.edit();

        boolean isFisrtTime = preferences.getBoolean("isfirsttime",true);
        if (isFisrtTime)
        {
            welcome();
        }
        bottomNavigationView = findViewById(R.id.homebottomnavmenu);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);
    }

    private void welcome() {
        AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("BrightJot");
        ad.setMessage("Welcome To BrightJot");
        ad.setPositiveButton("Thank You", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
               dialog.cancel();
            }
        }).create().show();
        editor.putBoolean("isfirsttime",false).commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.homemenu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menulocatin)
        {
            Intent intent = new Intent(HomeActivity.this,MapsActivity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.menusetting) {
            Toast.makeText(HomeActivity.this, "Setting Is Under Work", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == R.id.menuaboutus) {
            Intent intent = new Intent(HomeActivity.this,AboutUsActivity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.menucontactus) {
            Toast.makeText(HomeActivity.this, "Contact Us Is Under Work", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == R.id.menulogout) {
            AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
            ad.setTitle("logout");
            ad.setMessage("You Are Logging Out !!");
            ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });

            ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    Intent intent = new Intent(HomeActivity.this,LoginActivity.class);
                    editor.putBoolean("islogin",false).commit();
                    startActivity(intent);
                    finish();
                }
            }).create().show();
        }
        return true;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (Doubletap)
        {
            finishAffinity();
        }
        else
        {
            Toast.makeText(HomeActivity.this, "Press Again To Exit", Toast.LENGTH_SHORT).show();
            Doubletap = true;
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    Doubletap = false;
                }
            },2000);
        }
    }

    MusicFragment musicFragment = new MusicFragment();
    ChatFragment chatFragment = new ChatFragment();
    NotesFragment notesFragment = new NotesFragment();
    ProfileFragment profileFragment = new ProfileFragment();
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.bottomNavChat)
            {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeframelayout,chatFragment).commit();
        } else if (item.getItemId() == R.id.bottomNavMusic)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeframelayout, musicFragment).commit();
        } else if (item.getItemId() == R.id.bottomNavNotes)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeframelayout,notesFragment).commit();
        } else if (item.getItemId() == R.id.bottomNavProfile)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeframelayout,profileFragment).commit();
        }
        return true;
    }

}