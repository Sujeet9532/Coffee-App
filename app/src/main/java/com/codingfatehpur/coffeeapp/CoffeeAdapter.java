package com.codingfatehpur.coffeeapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CoffeeAdapter extends RecyclerView.Adapter<CoffeeAdapter.ViewHolder> {
    List<CoffeeModel> coffeeModels;
    Context context;

    public CoffeeAdapter(List<CoffeeModel> coffeeModels, Context context) {
        this.coffeeModels = coffeeModels;
        this.context = context;
    }

    @NonNull
    @Override
    public CoffeeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       View view= LayoutInflater.from(context).inflate(R.layout.lay_coffee,parent,false);
       return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CoffeeAdapter.ViewHolder holder, int position) {
        CoffeeModel coffeeModel=coffeeModels.get(position);
        holder.text_fist.setText(coffeeModel.getProduct_name());
        holder.text_second.setText(coffeeModel.getProduct_sub());
        holder.price.setText(coffeeModel.Product_price);
        holder.image_view.setImageResource(coffeeModel.getProduct_image());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(v.getContext(),ViewActivity.class);
                intent.putExtra("fistname",coffeeModel.getProduct_name());
                intent.putExtra("secondname",coffeeModel.getProduct_sub());
                intent.putExtra("desc",coffeeModel.getProduct_Des());
                intent.putExtra("price",coffeeModel.getProduct_price());
                intent.putExtra("image",coffeeModel.getProduct_image());
                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return coffeeModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image_view;
        TextView text_fist,text_second,price;
        CardView add_to_card;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image_view=itemView.findViewById(R.id.image_view);
            text_fist=itemView.findViewById(R.id.text_fist);
            text_second=itemView.findViewById(R.id.text_second);
            price=itemView.findViewById(R.id.price);
            add_to_card=itemView.findViewById(R.id.add_to_card);
        }
    }
}
