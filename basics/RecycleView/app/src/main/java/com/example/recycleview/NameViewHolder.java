package com.example.recycleview;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class NameViewHolder extends RecyclerView.ViewHolder {

     public TextView textView;

    public NameViewHolder( View itemView) {
        super(itemView);
        textView = itemView.findViewById(R.id.textView4);
    }
}
