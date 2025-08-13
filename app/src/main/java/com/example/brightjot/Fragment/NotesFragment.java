package com.example.brightjot.Fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.brightjot.R;

import java.util.ArrayList;

public class NotesFragment extends Fragment {

    ImageSlider imageSlider;
    GridLayout gridLayout;

    String[] NotesName = {"ClassNotes", "Music Sheet Notes", "Quick Jot Notes"};
    String[] NotesDescription = {"Organize and store all your study materials.", "Keep your music compositions in one place.", "Write quick ideas, reminders, or rough drafts."};

    int[] NotesImage = {R.drawable.classnoteimg, R.drawable.musicnotesimg, R.drawable.roughnoteimg};




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notes, container, false);

        imageSlider = view.findViewById(R.id.isNotesImageSlider);

        ArrayList<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(R.drawable.chemistryimg,"Chemistry", ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.physicsimg,"physics", ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.biologyimg,"Biology", ScaleTypes.CENTER_CROP));
        imageSlider.setImageList(slideModels);
        imageSlider.setSlideAnimation(AnimationTypes.BACKGROUND_TO_FOREGROUND);
        Toast.makeText(getActivity(), "Notes Clicked", Toast.LENGTH_SHORT).show();


        gridLayout = view.findViewById(R.id.glNotes);
        LayoutInflater inflater1 = LayoutInflater.from(getActivity());

        for (int i = 0; i < NotesName.length; i++)
        {
            View view1 = inflater1.inflate(R.layout.custom_list_notes, null);
            ImageView imageView = view1.findViewById(R.id.ivNotesLayout);
            TextView textView1 = view1.findViewById(R.id.tvNotesCustomName);
            TextView textView2 = view1.findViewById(R.id.tvNotesCustomDescription);
            imageView.setImageResource(NotesImage[i]);
            textView1.setText(NotesName[i]);
            textView2.setText(NotesDescription[i]);
            gridLayout.addView(view1);

        }

        return view;
    }
}