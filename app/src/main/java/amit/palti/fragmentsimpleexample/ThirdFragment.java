package amit.palti.fragmentsimpleexample;

import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;


public class ThirdFragment extends Fragment {

    View view;
    Button thirdButton;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
// Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_third, container, false);
// get the reference of Button
        thirdButton = (Button) view.findViewById(R.id.thirdButton);
// perform setOnClickListener on third Button
        thirdButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
// display a message by using a Toast
                Toast.makeText(getActivity(), "third Fragment is HERE", Toast.LENGTH_LONG).show();
            }
        });
        view.setBackgroundColor(Color.BLUE);
        return view;
    }
}