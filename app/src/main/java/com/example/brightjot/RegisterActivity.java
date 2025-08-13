package com.example.brightjot;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    ImageView ivregister;
    EditText etusername, etemail, etpassword;
    Button btnregister;
    TextView tvloginhere;
    CheckBox cbshowpassregister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.registermain); // Your XML file name

        setTitle("Register Activity");

        ivregister = findViewById(R.id.ivregister);
        etusername = findViewById(R.id.etusername);
        etemail = findViewById(R.id.etemail);
        etpassword = findViewById(R.id.etpassword);
        btnregister = findViewById(R.id.btnregister);
        tvloginhere = findViewById(R.id.tvloginhere);
        cbshowpassregister = findViewById(R.id.cbshowpassregister);


        cbshowpassregister.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked)
                {
                    etpassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                else
                {
                    etpassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });

        btnregister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (etusername.getText().toString().isEmpty())
                {
                    etusername.setError("Plese Enter Username");
                } else if (etusername.getText().toString().length() <=8) {
                    etusername.setError("Atleast 8 Characters");
                } else if (etpassword.getText().toString().isEmpty()) {
                    etpassword.setError("Plese Enter Password");
                } else if (etpassword.getText().toString().length() <=8) {
                    etpassword.setError("Atleast 8 Characters");
                } else if (!etemail.getText().toString().contains("@") || !etemail.getText().toString().contains(".")) {
                    etemail.setError("Enter valid email");
                } else {
                    Toast.makeText(RegisterActivity.this, "Register Success", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(RegisterActivity.this,HomeActivity.class);
                    startActivity(intent);
                    finish();
                }
            }
        });



        tvloginhere.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterActivity.this,LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(RegisterActivity.this,LoginActivity.class);
        startActivity(intent);
        finish();
    }
}
