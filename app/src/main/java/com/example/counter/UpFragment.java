package com.example.counter;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class UpFragment extends Fragment {

    public interface UpInterface {
        void up();
        void swapFragments();
        boolean full(); // ✅ added method
    }

    private static final String ARG_PARAM1 = "param1";
    private int instance_upCount;
    private UpInterface myActivity;

    public static UpFragment newInstance(int instance_upCount) {
        UpFragment fragment = new UpFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PARAM1, instance_upCount);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        myActivity = (UpInterface) context;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null)
            instance_upCount = getArguments().getInt(ARG_PARAM1);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_up, container, false);

        Button upBTN = v.findViewById(R.id.upBTN);
        TextView upCountTV = v.findViewById(R.id.upCountTV);
        Button swapBTN = v.findViewById(R.id.swapBTN);

        upBTN.setOnClickListener(view -> {
            if (myActivity != null) {
                if (!myActivity.full()) {
                    instance_upCount++;
                    upCountTV.setText("Up count is " + instance_upCount);
                    myActivity.up();
                } else {
                    Toast.makeText(getActivity(),
                            "Limit Exceeded (50)", Toast.LENGTH_SHORT).show();
                }
            }
        });

        swapBTN.setOnClickListener(view -> myActivity.swapFragments());

        return v;
    }
}
