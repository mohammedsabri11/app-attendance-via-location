package com.net.attendance;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.net.attendance.adminactivities.RegisterOrganizationActivity;


import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class LogInActivity extends BaseActivity implements View.OnClickListener {
    EditText username, password;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);

        username = (EditText) findViewById(R.id.login_edtxt_username);
        password = (EditText) findViewById(R.id.login_edtxt_password);
        findViewById(R.id.login_bu_log).setOnClickListener(this);
        findViewById(R.id.login_bu_register).setOnClickListener(this);

    }
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        //Intent intent = new Intent(getApplicationContext(), RegisterAsActivity.class);

       // intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
      //  startActivity(intent);
    }



    @Override
    protected void onStart() {
        super.onStart();
    Intent intent= getUserIntent();
      if (intent!=null) {
           intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
           startActivity(intent);

           finish();
       }
    }

    public void   logIn(final String username,final String password) {

        showProgressDialog("Authentication in progress.....");
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Url.URL_User, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject object2 = new JSONObject(response);
                    if (object2.getBoolean("status")) {
                        JSONObject object = object2.getJSONObject("profile");
                        String MYID = object.getString("id");
                        String ORGID= object.getString("orgid");
                        String name = object.getString("name");
                        String  phone = object.getString("phone");
                        String orgname = object.getString("orgname");

                        String email = object.getString("email");

                        String acctype= object.getString("group_id");
                       Profiledata.getInstance(getBaseContext()).userProfile( orgname,name, phone,email );

                        if (!SessionManager.getInstance(LogInActivity.this).login(MYID,ORGID,  acctype)) {

                            Toast.makeText(getApplicationContext(), "error save prefile", Toast.LENGTH_LONG).show();

                        } else
                        {hideProgressDialog();

                        Intent intent= getUserIntent();
                        if (intent!=null) {

                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                            finish();
                        }else
                            Toast.makeText(getApplicationContext(), "error intent=null", Toast.LENGTH_LONG).show();

                        }}
                        else
                            {
                        hideProgressDialog();
                        Toast.makeText(getApplicationContext(), object2.getString("msg"), Toast.LENGTH_LONG).show();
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
                parm.put("username", username);
                parm.put("password", password);
                parm.put("op", "login");
                return parm;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }


    @Override
    public void onClick(View v) {
        //call  validNo method to check if the number in the correct format or not
        //Intent intent2 = new Intent(getApplicationContext(), StudentMain2Activity.class);
        String sPassword, sUserName;
        // startActivity(intent2);
        if (v.getId() == R.id.login_bu_log) {
            sUserName = username.getText().toString();
            sPassword = password.getText().toString();
            if (sUserName.isEmpty()) {
                // show error msg to the user
                username.setError("Enter a valid confirm_password");
                // put the focus on confirm_password cell again
                username.requestFocus();

            } else if (sPassword.isEmpty()) {
                password.setError("Enter a valid password");
                // put the focus on password cell again
                password.requestFocus();
            } else {


                logIn(sUserName,sPassword);


            }
        } else if (v.getId() == R.id.login_bu_register) {

           Intent intent = new Intent(LogInActivity.this, RegisterOrganizationActivity.class);
            startActivity(intent);


        }
    }
}




