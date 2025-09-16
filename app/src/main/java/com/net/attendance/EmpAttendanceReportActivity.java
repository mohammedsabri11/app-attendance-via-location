package com.net.attendance;


import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.MenuItem;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.net.attendance.adapter.EmpAttendanceListAdapter;
import com.net.attendance.model.AttendanceModel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmpAttendanceReportActivity extends BaseActivity {
    RecyclerView recyclerView;

    EmpAttendanceListAdapter empAttendanceListAdapter;
    List<AttendanceModel> mAttendanceModel;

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
        setContentView( R.layout.activity_my_attendance_report);
        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);


        recyclerView = findViewById(R.id. emp_recy_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        recyclerView.setHasFixedSize(true);
        //LinearLayoutManager linearLayoutManager=new LinearLayoutManager(getActivity());
        // stack the requested so the last become up

        //recyclerView .setLayoutManager(linearLayoutManager);

        mAttendanceModel =new ArrayList<>();
        //readMessage();
        loadAttendanceList();
    }
    public void loadAttendanceList()
    {

        StringRequest stringRequest=new StringRequest(Request.Method.POST, Url.URL_ATTENDANCE, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject object2=new JSONObject(response);
                    if (object2.getBoolean("status")){

                        JSONArray object=object2.getJSONArray("AttendanceList");
                        for (int i = 0; i < object.length(); i++) {
                            String id = object.getJSONObject(i).getString("id");

                            String date = object.getJSONObject(i).getString("date");

                            String state= object.getJSONObject(i).getString("status");
                            String timeIn = object.getJSONObject(i).getString("time_in");
                            String timeOut = object.getJSONObject(i).getString("time_out");

                            AttendanceModel attendanceModel =new AttendanceModel( id,date ,timeIn,timeOut,state ) ;
                         
                            mAttendanceModel.add(attendanceModel);

                        }
                        empAttendanceListAdapter =new EmpAttendanceListAdapter(EmpAttendanceReportActivity.this, mAttendanceModel);
                        recyclerView.setAdapter(empAttendanceListAdapter);

                    }else {
                        Toast.makeText(getApplicationContext(),object2.getString("msg"), Toast.LENGTH_LONG).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(),e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
               // Toast.makeText(getApplicationContext(),error.getMessage(), Toast.LENGTH_LONG).show();
                onFaild("Check Internet connection");
            }
        }){
            @Override
            protected Map<String, String> getParams()  {
                Map<String,String>parms=new HashMap<String, String>();
                parms.put("empId", SessionManager.getInstance(getApplicationContext()).getKeyUserId());

                parms.put("op", "LoadEmpReport");
                return parms;
            }
        };
        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }




}
