package com.app.psone.pages.userlisting;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.app.psone.R;
import com.app.psone.util.MhImageViewUtil;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.signature.ObjectKey;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {

    private List<Person> personList;
    private Context context;
    private OnItemClickListener onItemClickListener;

    public MyAdapter(List<Person> personList, Context context, OnItemClickListener onItemClickListener) {
        this.personList = personList;
        this.context = context;
        this.onItemClickListener = onItemClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_person, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Person person = personList.get(position);
        holder.txtName.setText(person.getName());
        holder.txtDescription.setText(person.getDescription());
        MhImageViewUtil.loadImage(context,person.getImageUrl(), holder.imageView);
    }


    @Override
    public int getItemCount() {
        return personList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtName;
        TextView txtDescription;
        ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtDescription = itemView.findViewById(R.id.txtDescription);
            imageView = itemView.findViewById(R.id.imageView);

            // Set click listener for the item view
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            // Pass the click event to the interface
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(getAdapterPosition(), v);
            }
        }
    }

    // Interface for handling item clicks
    public interface OnItemClickListener {
        void onItemClick(int position, View v);
    }
}


