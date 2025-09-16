package com.net.attendance;



import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import android.os.Bundle;

import android.view.MenuItem;
import android.widget.TextView;



public class ProfileActivity extends BaseActivity {
TextView orgname,name, phone_number,  email,email1;


    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {
                case R.id.navigation_home:
                    startActivity(getUserIntent());
                    return true;

                case R.id.navigation_back:
                   onBackPressed();
                    return true;
            }
            return false;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView( R.layout.activity_profile);

        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

        name =findViewById(R.id.profile_name) ;
        email1 =findViewById(R.id.profile_email1) ;
        email =findViewById(R.id.profile_email) ;
        orgname =findViewById(R.id.profile_org_name) ;
        phone_number =findViewById(R.id.profile_phone) ;
     String sName=   Profiledata.getInstance(getApplicationContext()).getKeyName();
        String sOrgName=   Profiledata.getInstance(getApplicationContext()).getKeyOrgName();
        String sEmail=   Profiledata.getInstance(getApplicationContext()).getKeyUserEmail();
        String sPhone=   Profiledata.getInstance(getApplicationContext()).getKeyPhoneNum();
name.setText(sName);
       orgname.setText(sOrgName);
        email1.setText(sEmail);
        email.setText(sEmail);
        phone_number.setText(sPhone);
    }
}
