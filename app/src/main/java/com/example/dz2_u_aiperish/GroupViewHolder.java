package com.example.dz2_u_aiperish;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import org.jspecify.annotations.NonNull;

public class GroupViewHolder  extends RecyclerView.ViewHolder {

    TextView tv_name;

    public GroupViewHolder(@NonNull View itemView) {
        super(itemView);
        int group;
    tv_name=itemView.findViewById(R.id.tv_name);
    }
    public void bind(String group){
        tv_name.setText(group);
    }
}
