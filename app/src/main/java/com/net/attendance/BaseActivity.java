package com.net.attendance;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import android.telephony.PhoneNumberUtils;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;

import com.net.attendance.adminactivities.MainAdminActivity;


public class BaseActivity extends AppCompatActivity implements DialogInterface.OnDismissListener  {

    public ProgressDialog mProgressDialog;

    public void showProgressDialog(String msg) {
        if (mProgressDialog == null) {
            mProgressDialog = new ProgressDialog(this);
            mProgressDialog.setMessage(msg);
            mProgressDialog.setIndeterminate(true);
        }

        mProgressDialog.show();
    }


    public void hideProgressDialog() {
        if (mProgressDialog != null && mProgressDialog.isShowing()) {
            mProgressDialog.dismiss();
        }
    }

    public void onSucess(String message) {
        hideProgressDialog();
        final Dialog dialog;
        dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.success);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));


        TextView messageContent = (TextView) dialog.findViewById(R.id.message);
        messageContent.setText(message);
dialog.setOnDismissListener(this);
        dialog.setCancelable(true);
        dialog.findViewById(R.id.closebutton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                dialog.dismiss();

            }
        });


        dialog.show();
    }

    @Override
    public void onStop() {
        super.onStop();
        hideProgressDialog();
    }

    public void onFaild(String message) {
        hideProgressDialog();
        final Dialog dialog;
        dialog = new Dialog(BaseActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        dialog.setContentView(R.layout.faild);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        TextView messageContent = (TextView) dialog.findViewById(R.id.message);
        messageContent.setText(message);
        dialog.setCancelable(true);
        dialog.findViewById(R.id.closebutton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                dialog.dismiss();


            }
        });

        dialog.show();
    }




    public Intent getUserIntent() {
        Intent intent = null;
        if (SessionManager.getInstance(getApplicationContext()).isLoggedIn()) {
            if (SessionManager.getInstance(getApplicationContext()).getKeyAccountType().equals("admin")) {
             intent = new Intent(getApplicationContext(), MainAdminActivity.class);

            }  else if (SessionManager.getInstance(getApplicationContext()).getKeyAccountType().equals("employee")) {
            intent = new Intent(getApplicationContext(), EmployeeMainActivity.class);
            }


        }
        return intent;
    }
    @Override
    public void onDismiss(DialogInterface dialogInterface) {

    }
}
