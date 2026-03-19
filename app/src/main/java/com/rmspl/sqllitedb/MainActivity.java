package com.rmspl.sqllitedb;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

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


        //add data to database
        MydbHelper mydbHelper=new MydbHelper(this);
       mydbHelper.adddata("Arran","1234567890");
       mydbHelper.adddata("dey","09876543210");



        //get data from database
       ArrayList<Modeldb> arrmodel = mydbHelper.getdata();

       for (int i=0;i<arrmodel.size();i++) {
           String name = arrmodel.get(i).name;
           String phone_number = arrmodel.get(i).phone_number;

           Log.d("print", name + " " + phone_number);
       }


      //update data in database
       Modeldb model=new Modeldb();
       model.id=1;
       model.phone_number="0000000000";

       mydbHelper.updatedata(model);



        //delete data from database
        mydbHelper.deletedata(1);


    }
}