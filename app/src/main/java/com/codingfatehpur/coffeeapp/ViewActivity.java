package com.codingfatehpur.coffeeapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewActivity extends AppCompatActivity {
    TextView btn_s,btn_l,btn_m;
    ImageView imageview;
    TextView title,second_title,text_dec,text_value;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_view);
        btn_s=findViewById(R.id.btn_s);
        btn_l=findViewById(R.id.btn_l);
        btn_m=findViewById(R.id.btn_m);

        text_value=findViewById(R.id.text_value);
        text_dec=findViewById(R.id.text_dec);
        second_title=findViewById(R.id.second_title);
        title=findViewById(R.id.title);
        imageview=findViewById(R.id.imageview);



        View.OnClickListener listener = v -> {
            btn_m.setSelected(false);
            btn_l.setSelected(false);
            btn_s.setSelected(false);
            v.setSelected(true);
        };

        btn_m.setOnClickListener(listener);
        btn_l.setOnClickListener(listener);
        btn_s.setOnClickListener(listener);


        Intent intent=getIntent();
        String name=intent.getStringExtra("fistname");
        String subname=intent.getStringExtra("secondname");
        String dec=intent.getStringExtra("desc");
        String price=intent.getStringExtra("price");
        int imagepath=intent.getIntExtra("image",0);
        title.setText(name);
        second_title.setText(subname);
        text_dec.setText(dec);
        text_value.setText(price);
        if (imagepath!=0){
            imageview.setImageResource(imagepath);
        }


    }
}