package com.example.counter;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity
        implements UpFragment.UpInterface, DownFragment.DownInterface {

    int instance_count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState == null) {
            UpFragment upf = UpFragment.newInstance(0);
            DownFragment downf = DownFragment.newInstance(0);

            FragmentTransaction tran = getSupportFragmentManager().beginTransaction();
            tran.add(R.id.fragment_target, upf, "UPTAG");
            tran.add(R.id.fragment_target, downf, "DOWNTAG");
            tran.hide(downf);
            tran.commit();
        }
    }

    // --- count display helper ---
    private void updateDisplay() {
        TextView resultTV = findViewById(R.id.resultTV);
        resultTV.setText("Count is " + instance_count);
    }

    // --- UpFragment / DownFragment communication ---
    @Override
    public void up() {
        instance_count++;
        updateDisplay();
    }

    @Override
    public void down() {
        instance_count--;
        updateDisplay();
    }

    // --- New methods for assignment ---
    public boolean full() {
        return instance_count >= 50;
    }

    public boolean empty() {
        return instance_count <= 0;
    }

    @Override
    public void swapFragments() {
        FragmentManager fm = getSupportFragmentManager();
        UpFragment myUP = (UpFragment) fm.findFragmentByTag("UPTAG");
        DownFragment myDOWN = (DownFragment) fm.findFragmentByTag("DOWNTAG");

        boolean upVisible = myUP.isVisible();
        FragmentTransaction tran = fm.beginTransaction();

        if (upVisible) {
            tran.hide(myUP);
            tran.show(myDOWN);
        } else {
            tran.hide(myDOWN);
            tran.show(myUP);
        }
        tran.commit();
    }
}
