package com.example.brightjot.Fragment;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.brightjot.R;
import com.google.zxing.BarcodeFormat;
import com.journeyapps.barcodescanner.BarcodeEncoder;


public class ProfileFragment extends Fragment {

    TextView tvToken;

    ImageView ivQrCode;

    SharedPreferences preferences;

    SharedPreferences.Editor editor;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        preferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        editor = preferences.edit();
        tvToken = view.findViewById(R.id.tvProfileToken);
        ivQrCode = view.findViewById(R.id.ivProfileQr);

        try {

            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            Bitmap bitmap = barcodeEncoder.createBitmap(preferences.getString("username",""),BarcodeFormat.QR_CODE, 400, 400);

            ivQrCode.setImageBitmap();

        } catch (Exception e) {
            Toast.makeText(getActivity(), ""+e.toString(), Toast.LENGTH_SHORT).show();
        }

        tvToken.setText(preferences.getString("token",""));

        Toast.makeText(getActivity(), "Profile Clicked", Toast.LENGTH_SHORT).show();
        return view;
    }
}