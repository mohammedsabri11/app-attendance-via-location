package com.net.attendance;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

import com.net.attendance.adminactivities.RegisterOrganizationActivity;

public class SplashActivity extends AppCompatActivity implements OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
       findViewById(R.id.login_bu).setOnClickListener(this) ;
        findViewById(R.id.register_bu).setOnClickListener(this) ;

    }
    @Override
    protected void onStart() {
        super.onStart();
       if(SessionManager.getInstance(getApplicationContext()).isLoggedIn()){

            startActivity(new Intent(getApplicationContext(), LogInActivity.class));
            finish();

        }}

    @Override
    public void onClick(View view) {
        Intent i;
switch (view.getId()){

        case R.id.login_bu:

        i = new Intent(SplashActivity.this, LogInActivity.class);
        startActivity(i);

        finish();
        break;
    case R.id.register_bu:
        i = new Intent(SplashActivity.this, RegisterOrganizationActivity.class);
        startActivity(i);

        finish();
        break;
}
    }
}
