package com.net.attendance;


import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


public class ChangePasswordActivity extends BaseActivity implements View.OnClickListener {
    EditText confirm_password, current_password, new_password;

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
        setContentView(R.layout.activity_change_password);

        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);




        current_password = findViewById(R.id.current_password);
        new_password = findViewById(R.id.new_password);
        confirm_password = findViewById(R.id.confirm_password);
        findViewById(R.id.btn_save).setOnClickListener(this) ;



    }

   @Override
    public void onClick(View view) {

        String currentPassword = current_password.getText().toString();
        String newPassword = new_password.getText().toString();
        String sConfirmPassword = confirm_password.getText().toString();
        if ( TextUtils.isEmpty(currentPassword) || TextUtils.isEmpty(newPassword)) {
            Toast.makeText(getApplicationContext(), "All fields are Required", Toast.LENGTH_SHORT).show();


        } else if (newPassword.length() < 8) {
            new_password.requestFocus();
            // put the focus on confirm_password cell
            new_password.setError(getString(R.string.weak_password));
            Toast.makeText(getApplicationContext(), "password must at least 8  charecter ", Toast.LENGTH_LONG).show();
        }else if (!(newPassword.equals(sConfirmPassword))) {


                // put the focus on password cell
            new_password.requestFocus();
                // put the focus on confirm_password cell
                confirm_password.requestFocus();
                confirm_password.setError(getString(R.string.un_match_password));





        } else {

            ChangePassword(currentPassword, newPassword);

        }

    }

    public void   ChangePassword(final String currentPassword, final String newPassword) {

        showProgressDialog("Authentication in progress.....");
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Url.URL_User, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject object2 = new JSONObject(response);
                    if (object2.getBoolean("status")) {
                        onSucess(object2.getString("msg"));
                    }
                    else
                    {

                        onFaild(object2.getString("msg"));
                    }
                } catch (JSONException error) {

                    error.printStackTrace();
                    onFaild(error.getMessage());
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                onFaild(error.getMessage());
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> parm = new HashMap<String, String>();
                parm.put("op", "ChangePassword");
                parm.put("CurrentPassword", currentPassword);
                parm.put("NewPassword", newPassword);

                parm.put("empId", SessionManager.getInstance(getApplicationContext()).getKeyUserId());
                return parm;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }






}

