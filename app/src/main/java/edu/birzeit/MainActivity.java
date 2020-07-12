package edu.birzeit;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    Button button;
    //LinearLayout linearLayout;
    public static List<Car> cars;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //setProgress(false);
        button = (Button) findViewById(R.id.getStartedButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ConnectionAsyncTask connectionAsyncTask = new ConnectionAsyncTask(MainActivity.this);
                connectionAsyncTask.execute("https://firebasestorage.googleapis.com/v0/b/advance-proj1.appspot.com/o/data.json?alt=media&token=503ffc5e-9131-4572-ab9f-49910746c63f");
                openLoginActivity();
            }
        });
        //linearLayout = (LinearLayout) findViewById(R.id.layout);
    }
    public void openLoginActivity(){
        Intent intent = new Intent(MainActivity.this, LoginRegistrationActivity.class);
        MainActivity.this.startActivity(intent);
        finish();
    }


    public void setButtonText(String text) {
        button.setText(text);
    }

    /*
    public void fillStudents(List<Student> students) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout);
        linearLayout.removeAllViews();
        for (int i = 0; i < students.size(); i++) {
            TextView textView = new TextView(this);
            textView.setText(students.get(i).toString());
            linearLayout.addView(textView);
        }
    }
    public void setProgress (boolean progress){
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressBar);
        if (progress) {
            progressBar.setVisibility(View.VISIBLE);
        } else {
            progressBar.setVisibility(View.GONE);
        }
    }*/

}
