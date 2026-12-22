package com.example.recycleview;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class NameAdapter extends RecyclerView.Adapter<NameViewHolder> {

    private String[] names;

    public NameAdapter(String[] names)
    {
        this.names=names;
    }
    @NonNull
    @Override
    public NameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vh= LayoutInflater.from(parent.getContext()).inflate(R.layout.item_name,parent,false);
        return new NameViewHolder(vh);
    }

    @Override
    public void onBindViewHolder(@NonNull NameViewHolder holder, int position) {
        Log.d("NameAdapter", "onBindViewHolder: "+position);
        holder.textView.setText(names[position]);

    }

    @Override
    public int getItemCount() {
        Log.d("NameAdapter", "Number of items: " + names.length);
        return names.length;
    }
}
