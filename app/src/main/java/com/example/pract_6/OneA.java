package com.example.pract_6;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class OneA extends Activity implements DialogInterface.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.one);
    }

    public void onclick(View v) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Вихід");
        adb.setMessage("Зберегти дані перед виходом?");
        adb.setIcon(android.R.drawable.ic_dialog_info);
        adb.setPositiveButton("Так", this);
        adb.setNegativeButton("Ні", this);
        adb.setNeutralButton("Скасувати", this);
        adb.create().show();
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (which == DialogInterface.BUTTON_POSITIVE) {
            saveData();
            finish();
        } else if (which == DialogInterface.BUTTON_NEGATIVE) {
            finish();
        } else if (which == DialogInterface.BUTTON_NEUTRAL) {
            dialog.dismiss();
        }
    }

    void saveData() {
        Toast.makeText(this, "Дані збережено", Toast.LENGTH_SHORT).show();
    }
}