package com.example.brightjot.Fragment;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.DrawableRes;
import androidx.fragment.app.Fragment;

import com.example.brightjot.R;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class MusicFragment extends Fragment {

    ImageView IvMusicImage;
    TextView TvMusicName, TvMusicCurrentTime, TvMusicDuration;
    SeekBar sbMusic;
    ImageButton btnPlayPause, btnNext, btnPrev, btnForward10, btnBackward10;
    private int curruntindex = 0;
    MediaPlayer mediaPlayer;
    private static int sTime = 0, tTime = 0, oTime = 0, bTime = 5000, fTime = 5000;
    Handler handler = new Handler();
    ArrayList<Integer> songlist = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_music, container, false);
        IvMusicImage = view.findViewById(R.id.IvMusicImage);
        TvMusicName = view.findViewById(R.id.TvMusicName);
        TvMusicCurrentTime = view.findViewById(R.id.TvMusicCurrentTime);
        TvMusicDuration = view.findViewById(R.id.TvMusicDuration);
        sbMusic = view.findViewById(R.id.SbMusic);
        btnPlayPause = view.findViewById(R.id.btnPlayPause);
        btnNext = view.findViewById(R.id.btnNext);
        btnPrev = view.findViewById(R.id.btnPrev);
        btnForward10 = view.findViewById(R.id.btnForward10);
        btnBackward10 = view.findViewById(R.id.btnBackward10);

        songlist.add(0, R.raw.kinnachir);
        songlist.add(1, R.raw.palpal);
        songlist.add(2, R.raw.sahiba);
        songlist.add(3, R.raw.paro);

        mediaPlayer = MediaPlayer.create(getActivity(), songlist.get(curruntindex));

        btnPlayPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                    btnPlayPause.setImageResource(R.drawable.ic_play);
                } else {
                    mediaPlayer.start();
                    btnPlayPause.setImageResource(R.drawable.ic_pause);
                }
                tTime = mediaPlayer.getDuration();
                sTime = mediaPlayer.getCurrentPosition();
                if (oTime == 0) {
                    sbMusic.setMax(tTime);
                    oTime = 1;
                }
                TvMusicCurrentTime.setText(String.format("%d Min:%d Sec", TimeUnit.MILLISECONDS.toMinutes(tTime), TimeUnit.MILLISECONDS.toSeconds(tTime) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(tTime))));
                TvMusicDuration.setText(String.format("%d Min:%d Sec", TimeUnit.MILLISECONDS.toMinutes(sTime), TimeUnit.MILLISECONDS.toSeconds(sTime) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(sTime))));
                handler.postDelayed(UpdateSongProgress, 1000);
                songDetails();
            }
        });

        sbMusic.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    mediaPlayer.seekTo(progress);
                    sbMusic.setProgress(progress);
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (curruntindex > 0) {
                    curruntindex--;
                } else {
                    curruntindex = songlist.size() - 1;
                }
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                if (mediaPlayer != null) {
                    btnPlayPause.setImageResource(R.drawable.ic_play);
                }
                mediaPlayer = MediaPlayer.create(getActivity(), songlist.get(curruntindex));
                tTime = mediaPlayer.getDuration();
                sTime = mediaPlayer.getCurrentPosition();
                if (oTime == 0) {
                    sbMusic.setMax(tTime);
                    oTime = 1;
                }
                TvMusicCurrentTime.setText(String.format("%d Min:%d Sec", TimeUnit.MILLISECONDS.toMinutes(tTime), TimeUnit.MILLISECONDS.toSeconds(tTime) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(tTime))));
                TvMusicDuration.setText(String.format("%d Min:%d Sec", TimeUnit.MILLISECONDS.toMinutes(sTime), TimeUnit.MILLISECONDS.toSeconds(sTime) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(sTime))));
                handler.postDelayed(UpdateSongProgress, 1000);
                songDetails();
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (curruntindex < songlist.size() - 1) {
                    curruntindex++;
                } else {
                    curruntindex = 0;
                }
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                if (mediaPlayer != null) {
                    btnPlayPause.setImageResource(R.drawable.ic_play);
                }
                mediaPlayer = MediaPlayer.create(getActivity(), songlist.get(curruntindex));
                tTime = mediaPlayer.getDuration();
                sTime = mediaPlayer.getCurrentPosition();
                if (oTime == 0) {
                    sbMusic.setMax(tTime);
                    oTime = 1;
                }
                TvMusicCurrentTime.setText(String.format("%d Min:%d Sec", TimeUnit.MILLISECONDS.toMinutes(tTime), TimeUnit.MILLISECONDS.toSeconds(tTime) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(tTime))));
                TvMusicDuration.setText(String.format("%d Min:%d Sec", TimeUnit.MILLISECONDS.toMinutes(sTime), TimeUnit.MILLISECONDS.toSeconds(sTime) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(sTime))));
                handler.postDelayed(UpdateSongProgress, 1000);
                songDetails();
            }
        });
        btnBackward10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ((sTime - bTime) > 0) {
                    sTime = sTime - bTime;
                    mediaPlayer.seekTo(sTime);
                } else {
                    Toast.makeText(getActivity(), "Cannot Jump Backward for 5 Sec", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnForward10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ((sTime + fTime) <= tTime) {
                    sTime = sTime + fTime;
                    mediaPlayer.seekTo(sTime);
                } else {
                    Toast.makeText(getActivity(), "Cannot Jump Forward for 5 Sec", Toast.LENGTH_SHORT).show();
                }
            }
        });



        return view;
    }

    private void songDetails()
    {
        if (curruntindex == 0)
        {
            TvMusicName.setText("Kinna Chir");
            IvMusicImage.setImageResource(R.drawable.kinachirimg);
        }
        else if (curruntindex == 1)
        {
            TvMusicName.setText("Pal Pal");
            IvMusicImage.setImageResource(R.drawable.palpalimg);
        }
        else if (curruntindex == 2)
        {
            TvMusicName.setText("Sahiba");
            IvMusicImage.setImageResource(R.drawable.sahibaimg);

        }
        else if (curruntindex == 3)
        {
            TvMusicName.setText("Paro");
            IvMusicImage.setImageResource(R.drawable.paroimg);
        }
    }

    private Runnable UpdateSongProgress = new Runnable() {
        @Override
        public void run() {
            sTime = mediaPlayer.getCurrentPosition();
            TvMusicDuration.setText(String.format("%d Min:%d Sec", TimeUnit.MILLISECONDS.toMinutes(sTime), TimeUnit.MILLISECONDS.toSeconds(sTime) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(sTime))));
            sbMusic.setProgress(sTime);
            handler.postDelayed(this, 1000);
        }
    };
}