package com.example.brightjot;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.InputType;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.CompoundButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    ImageView ivlogin;
    EditText etusernamelogin, etpasswordlogin;
    CheckBox cbshowpasslogin;
    Button btnlogin;
    TextView registerlogin;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.loginmain); // Make sure your XML file is named loginmain.xml

        setTitle("Login Activity");

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        if (preferences.getBoolean("islogin", false))
        {
            Intent intent = new Intent(LoginActivity.this,HomeActivity.class);
            startActivity(intent);

        }

        ivlogin = findViewById(R.id.ivlogin);
        etusernamelogin = findViewById(R.id.etusernamelogin);
        etpasswordlogin = findViewById(R.id.etpasswordlogin);
        cbshowpasslogin = findViewById(R.id.cbshowpasslogin);
        btnlogin = findViewById(R.id.btnlogin);
        registerlogin = findViewById(R.id.registerlogin);

        cbshowpasslogin.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (isChecked)
                {
                    etpasswordlogin.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                else
                {
                    etpasswordlogin.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }

            }
        });

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (etusernamelogin.getText().toString().isEmpty())
                {
                    etusernamelogin.setError("Plese Enter Username");
                } else if (etusernamelogin.getText().toString().length() <=8) {
                  etusernamelogin.setError("Atleast 8 Characters");
                } else if (etpasswordlogin.getText().toString().isEmpty()) {
                  etpasswordlogin.setError("Plese Enter Password");
                } else if (etpasswordlogin.getText().toString().length() <=8) {
                  etpasswordlogin.setError("Atleast 8 Characters");
                } else {
                    Toast.makeText(LoginActivity.this, "Login Success", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this,HomeActivity.class);
                    editor.putBoolean("islogin",true).commit();
                    editor.putString("username",etusernamelogin.getText().toString()).commit();
                    startActivity(intent);
                }
            }
        });

        registerlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this,RegisterActivity.class);
                startActivity(intent);
            }
        });
    }
}
