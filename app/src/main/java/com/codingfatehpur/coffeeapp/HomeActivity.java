package com.codingfatehpur.coffeeapp;

import static java.security.AccessController.getContext;

import android.graphics.Color;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    ViewPager viewPager;
    TabLayout tab_layout;
    RecyclerView coffee_recyclerview;
    CoffeeModel coffeeModel;
    CoffeeAdapter coffeeAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_home);

        tab_layout=findViewById(R.id.tab_layout);
        viewPager=findViewById(R.id.viewPager);
        coffee_recyclerview=findViewById(R.id.coffee_recyclerview);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.coffee_home);


        tab_layout.setupWithViewPager(viewPager);
        tab_layout.addTab(tab_layout.newTab().setText("Cappuccino"));
        tab_layout.addTab(tab_layout.newTab().setText("Machiato"));
        tab_layout.addTab(tab_layout.newTab().setText("Latte"));
        tab_layout.addTab(tab_layout.newTab().setText("Americano"));

        List<CoffeeModel> coffeeModels=new ArrayList<>();
        coffeeModels.add(new CoffeeModel("Cappucino","with Chocolate","A cappuccino is an approximately 150 ml (5 oz) beverage, with 25 ml of espresso coffee and 85ml of fresh milk the fo","234.00",R.drawable.second));
        coffeeModels.add(new CoffeeModel("Cappucino","with Chocolate","A cappuccino is an approximately 150 ml (5 oz) beverage, with 25 ml of espresso coffee and 85ml of fresh milk the fo","234.00",R.drawable.third));
        coffeeModels.add(new CoffeeModel("Cappucino","with Chocolate","A cappuccino is an approximately 150 ml (5 oz) beverage, with 25 ml of espresso coffee and 85ml of fresh milk the fo","234.00",R.drawable.third));
        coffeeModels.add(new CoffeeModel("Cappucino","with Chocolate","A cappuccino is an approximately 150 ml (5 oz) beverage, with 25 ml of espresso coffee and 85ml of fresh milk the fo","234.00",R.drawable.second));
        coffeeModels.add(new CoffeeModel("Cappucino","with Chocolate","A cappuccino is an approximately 150 ml (5 oz) beverage, with 25 ml of espresso coffee and 85ml of fresh milk the fo","234.00",R.drawable.second));
        coffeeModels.add(new CoffeeModel("Cappucino","with Chocolate","A cappuccino is an approximately 150 ml (5 oz) beverage, with 25 ml of espresso coffee and 85ml of fresh milk the fo","234.00",R.drawable.third));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        coffee_recyclerview.setLayoutManager(gridLayoutManager);
        coffeeAdapter = new CoffeeAdapter(coffeeModels, this);
        coffee_recyclerview.setAdapter(coffeeAdapter);












    }
}