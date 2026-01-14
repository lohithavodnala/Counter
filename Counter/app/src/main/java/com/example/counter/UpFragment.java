package com.example.counter;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link UpFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class UpFragment extends Fragment {

    public interface UpInterface {
        public void up();
        public void swapFragments();
    }

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    //private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private int instance_upCount;
    //private String mParam2;

    public UpFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param instance_upCount holds the count of the ups for fragment
     * @return A new instance of fragment UpFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static UpFragment newInstance(int instance_upCount) {
        UpFragment fragment = new UpFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PARAM1, instance_upCount );
        //args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    private UpInterface myActivity;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        myActivity = (UpInterface) context;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            instance_upCount = getArguments().getInt(ARG_PARAM1);
            //mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_up, container, false);
        Button upBTN = v.findViewById(R.id.upBTN);
        upBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                instance_upCount++;
                TextView upCountTV = v.findViewById(R.id.upCountTV);
                upCountTV.setText("up count is " + instance_upCount);
                myActivity.up();
            }
        });

        Button swapBTN = v.findViewById(R.id.swapBTN);
        swapBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                myActivity.swapFragments();
            }
        });
        return v;
    }
}