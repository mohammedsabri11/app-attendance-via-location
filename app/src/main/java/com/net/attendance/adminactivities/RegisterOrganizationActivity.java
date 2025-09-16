package com.net.attendance.adminactivities;

import android.app.Activity;

import android.app.TimePickerDialog;
import android.os.Bundle;

import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;

import android.view.View;

import android.widget.EditText;
import android.widget.TimePicker;


import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.net.attendance.BaseActivity;
import com.net.attendance.LogInActivity;
import com.net.attendance.R;
import com.net.attendance.Url;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;


    public class RegisterOrganizationActivity extends BaseActivity implements View.OnClickListener{


  private EditText org_name,name,email,phone_no,username,password,confirm_password,time_in,time_out;

    String sOrgName,sEmail, sPhone, sPassword, sConfirmPassword, sName, sUsername,sLat="22.2",sLon="22.2",sTimeIn="",sTimeOut="";
        boolean IS_NO_ERROR;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        org_name=findViewById(R.id.reg_org_nameEditText);
        name = findViewById(R.id.reg_nameEditText);
        email = findViewById( R.id.reg_emailEditText);

        phone_no = findViewById(R.id.reg_phoneEditText);
        password = findViewById(R.id.reg_passwordEditText);
        confirm_password = findViewById(R.id.reg_confirmPasswordEditText);

        username= (EditText)findViewById(R.id.reg_usernameEditText);
        time_in=(EditText)findViewById(R.id.time_in);
        time_out=(EditText)findViewById(R.id.time_out);
        findViewById(R.id.reg_registerButton).setOnClickListener(this);
        findViewById(R.id.get_lococation).setOnClickListener(this);
        findViewById(R.id.time_in).setOnClickListener(this);
        findViewById(R.id.time_out).setOnClickListener(this);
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
        }){
            @Override
            protected Map<String, String> getParams()  {
                Map<String,String>parms=new HashMap<String, String>();
                parms.put("op", "CreateOrganition");
                parms.put("name", sName);
                parms.put("email", sEmail);
                parms.put("username", sUsername);
                parms.put("password", sPassword);
                parms.put("phone", sPhone);
                parms.put("orgname",sOrgName);
                parms.put("group_id", "admin");
                parms.put("lat", sLat);
                parms.put("lon", sLon);//
                parms.put("time_in", sTimeIn);
                parms.put("time_out", sTimeOut);
                return parms;
            }
        };
        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }





            private void isValid( ) {

                IS_NO_ERROR=true;
                if(sName.equals("")|| sEmail.equals("")|| sPhone.equals("")|| sUsername.equals("")|| sPassword.equals("")||sOrgName .equals("")||sTimeIn .equals("")||sTimeOut .equals(""))
                {  IS_NO_ERROR=false;
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setMessage("Cannot Leave Fields Empty");
                    builder.setTitle("Warning");

                    builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });

                    AlertDialog dialog  = builder.create();
                    dialog.show();
                }
              else if (sPhone.length() != 13) {
                    phone_no.setError(getString(R.string.phone_err));
                    // put the focus on Mobile cell again
                    phone_no.requestFocus();
                  IS_NO_ERROR=false;
                } else if (sPassword.matches("[^0-9]")) {
                    password.setError(getString(R.string.weak_password));
                    // put the focus on password cell
                    password.requestFocus();
                  IS_NO_ERROR=false;
                } else if (sPassword.length() < 6) {
                    password.setError(getString(R.string.short_password));
                    // put the focus on password cell
                  IS_NO_ERROR=false;
                    password.requestFocus();
                } else if (!(sPassword.equals(sConfirmPassword))) {


                    // put the focus on password cell
                    password.requestFocus();
                    // put the focus on confirm_password cell
                    confirm_password.requestFocus();
                    confirm_password.setError(getString(R.string.un_match_password));
                  IS_NO_ERROR=false;

                }



            }



            public void getData() {

                sOrgName = org_name.getText().toString();
                sName = name.getText().toString();
                sEmail = email.getText().toString();
                sPhone = phone_no.getText().toString();
                sPassword = password.getText().toString();
                sConfirmPassword= confirm_password.getText().toString();

                sUsername = username.getText().toString();

                isValid( );
            }
    @Override
    public void onClick(View v) {

        switch (v.getId() )
        {
            case R.id.reg_registerButton:

                getData();

                if(IS_NO_ERROR)
                {
                    if(sLat.equals("")||sLat==null||sLon.equals("")||sLon==null)
            {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("You must assign location information");
                builder.setTitle("Warning");

                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                AlertDialog dialog  = builder.create();
                dialog.show();
            } else {
                showProgressDialog("Register Organization in progress.....");
                signUp();

                // hideProgressDialog();


            } }
                break;
            case  R.id.get_lococation:

            startActivityForResult( new Intent(this,GetLocationActivity.class)
                    ,2);

                break;
        case  R.id.time_in:
        getDate("timeIn");
        break;
        case R.id.time_out:
        getDate("timeOut");
        break;
    }}
        @Override
        public void onDismiss(DialogInterface dialogInterface) {
            Intent intent = new Intent(getApplicationContext(),LogInActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

            finish();


        }
        @Override
        public void onActivityResult(int requestCode, int resultCode, Intent data) {
            super.onActivityResult(requestCode, resultCode, data);

            if(requestCode == 2 && resultCode == Activity.RESULT_OK) {
                sLat= data.getStringExtra("lat");
                sLon= data.getStringExtra("lon");

            }
        }
        public void getDate(final String type) {
            final Calendar calendar=Calendar.getInstance();
            int mHour=calendar.get(Calendar.HOUR_OF_DAY);
            int mMinute=calendar.get(Calendar.MINUTE);


            TimePickerDialog datePickerDialoge=new TimePickerDialog(this, new TimePickerDialog.OnTimeSetListener() {
                @Override
                public void onTimeSet(TimePicker timePicker, int hour, int minute) {
                    if (type.equals("timeIn")) {
                        sTimeIn  =hour+":"+minute+":"+"00";
                        time_in.setText(  sTimeIn);
                    }else if (type.equals("timeOut")){
                        sTimeOut  =hour+":"+minute+":"+"00";
                        time_out.setText(  sTimeOut);
                    }
                }
            },mHour,mMinute,true);
            datePickerDialoge.show();


        }

}






