package com.net.attendance.adminactivities;


import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.Toast;


import com.mapbox.android.core.permissions.PermissionsListener;
import com.mapbox.android.core.permissions.PermissionsManager;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.annotations.MarkerOptions;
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
import com.net.attendance.R;

import java.util.List;


public class GetLocationActivity extends AppCompatActivity implements  PermissionsListener,MapboxMap.OnMapClickListener, OnMapReadyCallback {


        private PermissionsManager permissionsManager;
        private MapboxMap mapboxMap;
        private MapView mapView;

    private static final String TAG = "GetLocationActivity";






    // variables for adding a marker






    // variables for adding a marker
    private Location originLocation;
    private LatLng destinationCoord;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Mapbox.getInstance(this, getString(R.string.access_token));

        setContentView( R.layout.activity_get_location);
        // Intent returnIntent = new Intent();
        // returnIntent.putExtra("result", result);
        // Mapbox access token is configured here. This needs to be called either in your application
        // object or in the same activity which contains the mapview.
        mapView = (MapView) findViewById(R.id.mapView);
        mapView.onCreate(savedInstanceState);
       // mapView.setStyleUrl(Style.SATELLITE);
        mapView.getMapAsync(this);

        //TestActivity aa;
        // run task that get locations from database and print it on the map if it found



        // setResult(Activity.RESULT_OK,returnIntent);
        // finish();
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
    protected void onStop() {
        super.onStop();
        mapView.onStop();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        mapView.onSaveInstanceState(outState);
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        mapView.onLowMemory();
    }





    public void MessageDiloage() {
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(this);

        String mess = "Are you want  to return this location ";
        alertDialogBuilder.setMessage(mess);
        alertDialogBuilder.setTitle("Get  Location");

        alertDialogBuilder.setPositiveButton("Yes ",
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface arg0, int arg1) {

                        Intent returnIntent = new Intent();
                        // returnIntent.putExtra("result", result);
                        Double la = destinationCoord.getLatitude();
                        Double lon = destinationCoord.getLongitude();
                        String lat = la.toString();
                        String longitude = lon.toString();
                        returnIntent.putExtra("lat", lat);
                        returnIntent.putExtra("lon", longitude);
                        setResult(Activity.RESULT_OK,returnIntent);
                        finish();
                    }
                });

        alertDialogBuilder.setNegativeButton("No ", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent returnIntent = new Intent();
                // returnIntent.putExtra("result", result);

                setResult(Activity.RESULT_CANCELED,returnIntent);
                finish();
            }
        });

        AlertDialog alertDialog = alertDialogBuilder.create();
        alertDialog.show();
        alertDialog.getWindow().setBackgroundDrawableResource(R.color.dilogebackgroundcolor);
    }





    @Override
    public void onBackPressed() {
        Intent returnIntent = new Intent();
        // returnIntent.putExtra("result", result);
        if (destinationCoord != null) {


            Double la = destinationCoord.getLatitude();
            Double lon = destinationCoord.getLongitude();
            String lat = la.toString();
            String longitude = lon.toString();
            returnIntent.putExtra("lat", lat);
            returnIntent.putExtra("lon", longitude);
            setResult(Activity.RESULT_OK,returnIntent);
        }else{
            setResult(Activity.RESULT_CANCELED,returnIntent);
        }


        super.onBackPressed();
    }

    @SuppressWarnings({"MissingPermission"})
    private void enableLocationComponent() {
        //Check if permissions are enabled and if not request
        try {
            if (PermissionsManager.areLocationPermissionsGranted(this)) {
                // Activate the MapboxMap LocationComponent to show user location
                // Adding in LocationComponentOptions is also an optional parameter
                LocationComponent locationComponent = mapboxMap.getLocationComponent();
               // locationComponent.activateLocationComponent(this);
                locationComponent.setLocationComponentEnabled(true);
                // Set the component's camera mode
                locationComponent.setCameraMode(CameraMode.TRACKING);
                originLocation = locationComponent.getLastKnownLocation();

                if (originLocation != null) {
                    //originCoord = new LatLng(originLocation.getLatitude(), originLocation.getLongitude());
                    setCamerpostion(originLocation);
                }


            } else {
                permissionsManager = new PermissionsManager(this);
                permissionsManager.requestLocationPermissions(this);
            }
        } catch (Exception e) {
            Log.d("getlocation", "enableLocationComponent: faild please check d");
        }
    }







    @Override
    public void onDestroy() {
        super.onDestroy();



        mapView.onDestroy();
    }

    @Override
    public void onMapReady(@NonNull final MapboxMap mapboxMap) {
       this.mapboxMap = mapboxMap;

        mapboxMap.setStyle(new Style.Builder().fromUri("mapbox://styles/mapbox/cjerxnqt3cgvp2rmyuxbeqme7"),
                new Style.OnStyleLoaded() {
                    @Override
                    public void onStyleLoaded(@NonNull Style style) {
                        enableLocationComponent(style);
                        mapboxMap.addOnMapClickListener(GetLocationActivity.this);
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
    @SuppressWarnings( {"MissingPermission"})
    protected void onStart() {
        super.onStart();
        mapView.onStart();
    }

    void setCamerpostion(Location camerpostion) {
        mapboxMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(camerpostion.getLatitude(), camerpostion.getLongitude()), 11.0));
    }


//mapbox:mapbox_cameraZoom="12"

    @Override
    public boolean onMapClick(@NonNull LatLng point) {
        mapboxMap.clear();
        mapboxMap.addMarker(new MarkerOptions().position(point));//icon1

        destinationCoord =point;
        MessageDiloage();
        return false;
    }
}


