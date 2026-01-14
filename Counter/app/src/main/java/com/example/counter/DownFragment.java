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
 * Use the {@link DownFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DownFragment extends Fragment {

    public interface DownInterface {
        public void down();
        public void swapFragments();
    }

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    //private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private int instance_downCount;
    //private String mParam2;

    public DownFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param instance_downCount holds the count of the ups for fragment
     * @return A new instance of fragment DownFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static DownFragment newInstance(int instance_downCount) {
        DownFragment fragment = new DownFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PARAM1, instance_downCount );
        //args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    private DownInterface myActivity;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        myActivity = (DownInterface) context;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            instance_downCount = getArguments().getInt(ARG_PARAM1);
            //mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_down, container, false);
        Button upBTN = v.findViewById(R.id.downBTN);
        upBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                instance_downCount++;
                TextView downCountTV = v.findViewById(R.id.downCountTV);
                downCountTV.setText("down count is " + instance_downCount);
                myActivity.down();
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