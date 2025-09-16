package com.net.attendance;



import android.location.Location;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;

import android.widget.Button;

import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.mapbox.android.core.permissions.PermissionsListener;
import com.mapbox.android.core.permissions.PermissionsManager;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.annotations.Marker;
//import com.mapbox.mapboxsdk.constants.Style;
import com.mapbox.mapboxsdk.camera.CameraUpdateFactory;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.location.LocationComponent;
import com.mapbox.mapboxsdk.location.LocationComponentActivationOptions;
import com.mapbox.mapboxsdk.location.modes.CameraMode;
import com.mapbox.mapboxsdk.location.modes.RenderMode;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.OnMapReadyCallback;
import com.mapbox.mapboxsdk.maps.Style;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import androidx.biometric.BiometricPrompt;
import android.os.Bundle;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import androidx.fragment.app.FragmentActivity;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;

public class TakeAttendanceActivity extends BaseActivity implements PermissionsListener, OnMapReadyCallback {

    MapboxMap mapboxMap = null;
    private static final String TAG = TakeAttendanceActivity.class.getName();
    private MapView mapView;
    // variables for adding a marker
    private Location originLocation;
    private LatLng originCoord, pationtCoord;

private Button checkin,checkout;
    //R.style.NavigationMapRoute
    private Marker destinationMarker;
    private PermissionsManager permissionsManager;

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
            Mapbox.getInstance(this, getString(R.string.access_token));

            setContentView(R.layout.activity_take_attendance);
            BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
            navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

            checkin=findViewById(R.id.check_checkin);
            checkout=findViewById(R.id.check_checkout);
        mapView = (MapView) findViewById(R.id.mapView2);
        mapView.onCreate(savedInstanceState);
       // mapView.setStyleUrl(Style.SATELLITE);
        //mapView.setCameraDistance(12);
        mapView.getMapAsync(this);

    }


        @Override
        protected void onResume() {
            super.onResume();
            mapView.onResume();

        }

        @Override
        protected void onPause() {
            super.onPause();
            mapView.onPause();
        }

        @Override
       public void onStop() {
            super.onStop();
            mapView.onStop();
        }

        @Override
        protected void onSaveInstanceState(Bundle outState) {
            super.onSaveInstanceState(outState);
            mapView.onSaveInstanceState(outState);

        }

        @Override
        protected void onDestroy() {

            super.onDestroy();


            //if (Thread.currentThread().isAlive())
            //  Thread.currentThread().destroy();
            mapView.onDestroy();

        }

        @Override
        public void onLowMemory() {
            super.onLowMemory();
            mapView.onLowMemory();
        }


        @SuppressWarnings({"MissingPermission"})

        private void enableLocationComponent() {
            //Check if permissions are enabled and if not request
            try {
                if (PermissionsManager.areLocationPermissionsGranted(this)) {
                    // Activate the MapboxMap LocationComponent to show user location
                    // Adding in LocationComponentOptions is also an optional parameter
                    LocationComponent locationComponent = mapboxMap.getLocationComponent();
                    //locationComponent.activateLocationComponent(this);
                    locationComponent.setLocationComponentEnabled(true);
                    // Set the component's camera mode
                    locationComponent.setCameraMode(CameraMode.TRACKING);

                    originLocation = locationComponent.getLastKnownLocation();


                    originCoord = new LatLng(originLocation.getLatitude(), originLocation.getLongitude());

                } else {
                    permissionsManager = new PermissionsManager(this);
                    permissionsManager.requestLocationPermissions(this);
                }
            } catch (Exception e) {
                Log.d("TAG", "enableLocationComponent: faild please check d");
            }
        }

        @Override
        public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {

           super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }





    @Override
    public void onMapReady(@NonNull final MapboxMap mapboxMap) {
        this.mapboxMap = mapboxMap;

        mapboxMap.setStyle(new Style.Builder().fromUri("mapbox://styles/mapbox/cjerxnqt3cgvp2rmyuxbeqme7"),
                new Style.OnStyleLoaded() {
                    @Override
                    public void onStyleLoaded(@NonNull Style style) {
                        enableLocationComponent(style);
                    }
                });
    }


    @SuppressWarnings( {"MissingPermission"})
    private void enableLocationComponent(@NonNull Style loadedMapStyle) {
// Check if permissions are enabled and if not request
        if (PermissionsManager.areLocationPermissionsGranted(this)) {

// Get an instance of the component
            LocationComponent locationComponent = mapboxMap.getLocationComponent();

// Activate with options
            locationComponent.activateLocationComponent(
                    LocationComponentActivationOptions.builder(this, loadedMapStyle).build());

// Enable to make component visible
            locationComponent.setLocationComponentEnabled(true);

// Set the component's camera mode
            locationComponent.setCameraMode(CameraMode.TRACKING);

// Set the component's render mode
            locationComponent.setRenderMode(RenderMode.COMPASS);
            originLocation = locationComponent.getLastKnownLocation();

            if (originLocation != null) {
                //originCoord = new LatLng(originLocation.getLatitude(), originLocation.getLongitude());
                setCamerpostion(originLocation);



                originCoord = new LatLng(originLocation.getLatitude(), originLocation.getLongitude());
            }
        } else {
            permissionsManager = new PermissionsManager(this);
            permissionsManager.requestLocationPermissions(this);
        }
    }


    @Override
    public void onExplanationNeeded(List<String> permissionsToExplain) {
        Toast.makeText(this, R.string.user_location_permission_explanation, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onPermissionResult(boolean granted) {
        if (granted) {
            mapboxMap.getStyle(new Style.OnStyleLoaded() {
                @Override
                public void onStyleLoaded(@NonNull Style style) {
                    enableLocationComponent(style);
                }
            });
        } else {
            Toast.makeText(this, R.string.user_location_permission_not_granted, Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    public void onclickk(View view) {

        if ( originLocation != null) {


        if (view == checkin) {

            takeAttendance("CheckIn",String.valueOf(originLocation.getLatitude()),String.valueOf(originLocation.getLongitude()));
        }else {
            takeAttendance("CheckOut",String.valueOf(originLocation.getLatitude()),String.valueOf(originLocation.getLongitude()));
        }
    }else
            Toast.makeText(this, "please wait until get location and click again", Toast.LENGTH_SHORT).show();
        }
    public void takeAttendance(final String op,String latitude,String longitude)
    {


        StringRequest stringRequest=new StringRequest(Request.Method.POST,Url.URL_ATTENDANCE, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject object2=new JSONObject(response);
                    if (object2.getBoolean("status")){

                        onSucess(object2.getString("msg"));
                    }else {
                      //  Toast.makeText(getApplicationContext(),object2.getString("msg"), Toast.LENGTH_LONG).show();
                        onFaild(object2.getString("msg"));
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                   // Toast.makeText(getApplicationContext(),"error  :"+e.getMessage(), Toast.LENGTH_LONG).show();

                  onFaild(e.getMessage());
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError e) {
               // Toast.makeText(getApplicationContext(),"Error :"+error.getMessage(), Toast.LENGTH_LONG).show();
                onFaild(e.getMessage());
            }
        }){
            @Override
            protected Map<String, String> getParams()  {
                Map<String,String>parms=new HashMap<String, String>();

                parms.put("orgId",SessionManager.getInstance(getApplicationContext()).getKeyOrgId());
                parms.put("empId",SessionManager.getInstance(getApplicationContext()).getKeyUserId());
                parms.put("lat",latitude);
                parms.put("lon",longitude);
                parms.put("op",op);
                return parms;
            }
        };
        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }


    @Override
    @SuppressWarnings( {"MissingPermission"})
    protected void onStart() {
        super.onStart();
        mapView.onStart();
    }

    void setCamerpostion(Location camerpostion) {
        mapboxMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(camerpostion.getLatitude(), camerpostion.getLongitude()), 11.0));
    }



}





