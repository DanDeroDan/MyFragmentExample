package amit.palti.fragmentsimpleexample;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;


public class FirstFragment extends Fragment {

        View view;
    Button firstButton;
    MediaPlayer mp;
    Context context;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_first, container, false);
        // get the reference of Button
        firstButton = view.findViewById(R.id.firstButton);
        context=getActivity().getApplicationContext();

        // perform setOnClickListener on first Button
        firstButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // display a message by using a Toast
                Toast.makeText(getActivity(), "First Fragment HERE!!!", Toast.LENGTH_LONG).show();
                mp=MediaPlayer.create(context, R.raw.no);
                mp.start();
            }
        });
        view.setBackgroundColor(Color.GREEN);
        return view;

    }
}