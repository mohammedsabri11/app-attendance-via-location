package com.net.attendance.adminactivities;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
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
import com.net.attendance.adapter.EmpListAdapter;
import com.net.attendance.model.EmpModel;


import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeListActivity extends BaseActivity {

    RecyclerView recyclerView;

    EmpListAdapter empListAdapter;
    List<EmpModel> mEmpModel;

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {
                case R.id.navigation_home:
                    startActivity(new Intent(getBaseContext(), MainAdminActivity.class));
                    return true;

                case R.id.navigation_back:
                    startActivity(new Intent(getBaseContext(), MainAdminActivity.class));

                    return true;
            }
            return false;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emp_list);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);


        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity( new Intent(EmployeeListActivity.this,AddEmpActivity.class));


            }
        });
        onInitView();
    }


    public void onInitView() {

        recyclerView = findViewById(R.id.emp_recycler_view);
        recyclerView.setHasFixedSize(true);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        linearLayoutManager.setStackFromEnd(false);
        recyclerView.setLayoutManager(linearLayoutManager);


        //initliase  mEmpModel

        mEmpModel = new ArrayList<>();
        loadSuggestionList();

    }




    private void loadSuggestionList() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Url.URL_ORGNAZITION, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {

                    JSONObject obj = new JSONObject(response);
                    if (obj.getBoolean("status")) {
                        mEmpModel.clear();
                        JSONArray object = obj.getJSONArray("EmpList");
                        for (int i = 0; i < object.length(); i++) {


                            int id = object.getJSONObject(i).getInt("id");


                            String name = object.getJSONObject(i).getString("name");
                            String phone = object.getJSONObject(i).getString("phone");
                            EmpModel empModel = new EmpModel(id, name,phone);


                            mEmpModel.add(empModel);

                        }

                        empListAdapter = new EmpListAdapter(EmployeeListActivity.this, mEmpModel);
                        recyclerView.setAdapter(empListAdapter);


                    } else {
                        Toast.makeText(getApplicationContext(), obj.getString("msg"), Toast.LENGTH_LONG).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_LONG).show();

            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> parms = new HashMap<String, String>();
                parms.put("op", "LoadEmpList");

                parms.put("orgId", SessionManager.getInstance(getApplicationContext()).getKeyOrgId());
                return parms;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }



}


