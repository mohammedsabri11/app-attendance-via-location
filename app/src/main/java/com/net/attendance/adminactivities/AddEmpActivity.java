package com.net.attendance.adminactivities;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.app.AlertDialog;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.net.attendance.BaseActivity;
import com.net.attendance.LogInActivity;
import com.net.attendance.R;
import com.net.attendance.SessionManager;
import com.net.attendance.Url;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


public class AddEmpActivity extends BaseActivity implements View.OnClickListener{


private EditText name,email,phone_no,username,password,confirm_password;

String sEmail, sPhone, sPassword, sConfirmPassword, sName, sUsername;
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
    setContentView(R.layout.activity_add_emp);
    BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
    navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

    name = findViewById(R.id.emp_nameEditText);
    email = findViewById( R.id.emp_emailEditText);

    phone_no = findViewById(R.id.emp_phoneEditText);
    password = findViewById(R.id.emp_passwordEditText);
    confirm_password = findViewById(R.id.emp_confirmPasswordEditText);

    username= (EditText)findViewById(R.id.emp_usernameEditText);
    findViewById(R.id.emp_registerButton).setOnClickListener(this);

}

public void signUp()
{


    StringRequest stringRequest=new StringRequest(Request.Method.POST, Url.URL_ORGNAZITION, new Response.Listener<String>() {
        @Override
        public void onResponse(String response) {
            try {
                JSONObject object2=new JSONObject(response);
                if (object2.getBoolean("status")){
                    // String MYID =object2.getJSONObject("patient").getString("id");

                   onSucess(object2.getString("msg"));



                }else {

                    onFaild(object2.getString("msg"));
                }
            } catch (JSONException e) {

                        onFaild(e.getMessage());
            }
        }
    }, new Response.ErrorListener() {
        @Override
        public void onErrorResponse(VolleyError e) {
             onFaild(e.getMessage());
        }
    }){
        @Override
        protected Map<String, String> getParams()  {
            Map<String,String>parms=new HashMap<String, String>();
            parms.put("name", sName);
            parms.put("email", sEmail);
            parms.put("username", sUsername);
            parms.put("password", sPassword);
            parms.put("phone", sPhone);
            parms.put("group_id", "employee");
            parms.put("orgId",SessionManager.getInstance(getApplicationContext()).getKeyOrgId());
            parms.put("op", "AddEmployee");

            return parms;
        }
    };
    RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
    requestQueue.add(stringRequest);
}
@Override
public void onClick(View v) {

    if(v.getId() == R.id.emp_registerButton)
    {

        sName = name.getText().toString();
        sEmail = email.getText().toString();
        sPhone = phone_no.getText().toString();
        sPassword = password.getText().toString();
        sConfirmPassword= confirm_password.getText().toString();

        sUsername = username.getText().toString();

        if(sName.equals("")|| sEmail.equals("")|| sPhone.equals("")|| sUsername.equals("")|| sPassword.equals(""))
        {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Cannot Leave Fields Empty");
            builder.setTitle("Warning");

            builder.setNegativeButton("Ok", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                }
            });

            AlertDialog dialog  = builder.create();
            dialog.show();
        }
        else if (sPhone.length() != 9) {
            phone_no.setError(getString(R.string.phone_err));
            // put the focus on Mobile cell again
            phone_no.requestFocus();
        } else if (sPassword.matches("[^0-9]")) {
            password.setError(getString(R.string.weak_password));
            // put the focus on password cell
            password.requestFocus();
        } else if (sPassword.length() < 6) {
            password.setError(getString(R.string.short_password));
            // put the focus on password cell
            password.requestFocus();
        } else if (!(sPassword.equals(sConfirmPassword))) {


            // put the focus on password cell
            password.requestFocus();
            // put the focus on confirm_password cell
            confirm_password.requestFocus();
            confirm_password.setError(getString(R.string.un_match_password));


        } else {
            showProgressDialog("Add  Employee in progress.....");
            signUp();

            // hideProgressDialog();


        }
    }
}
    @Override
    public void onDismiss(DialogInterface dialogInterface) {

        startActivity(new Intent(getApplicationContext(),EmployeeListActivity.class));

        finish();


    }
}

