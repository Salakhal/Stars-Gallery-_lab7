package com.example.starsgallery_lab7.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.starsgallery_lab7.R;
import com.example.starsgallery_lab7.beans.Star;

import java.util.ArrayList;
import java.util.List;

public class StarAdapter extends RecyclerView.Adapter<StarAdapter.StarViewHolder> implements Filterable {

    private List<Star> stars;
    private List<Star> starsFull;
    private Context context;

    public StarAdapter(Context context, List<Star> stars) {
        this.context = context;
        this.stars = stars;
        this.starsFull = new ArrayList<>(stars);
    }

    @NonNull
    @Override
    public StarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.star_item, parent, false);
        return new StarViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull StarViewHolder holder, int position) {
        Star star = stars.get(position);
        holder.txt_name.setText(star.getName());
        holder.rb_stars.setRating(star.getRating());

        Glide.with(context)
                .load(star.getImg())
                .apply(RequestOptions.circleCropTransform())
                .placeholder(R.drawable.logo)
                .error(R.drawable.logo)
                .into(holder.img_star);


        holder.itemView.setOnClickListener(view -> {
            View popupView = LayoutInflater.from(context).inflate(R.layout.star_edit_item, null);
            ImageView imgPopup = popupView.findViewById(R.id.img);
            RatingBar rbPopup = popupView.findViewById(R.id.ratingBar);

            rbPopup.setRating(star.getRating());
            Glide.with(context).load(star.getImg()).apply(RequestOptions.circleCropTransform()).into(imgPopup);

            new AlertDialog.Builder(context)
                    .setTitle("Modifier la note")
                    .setView(popupView)
                    .setPositiveButton("Modifier", (dialog, which) -> {
                        star.setRating(rbPopup.getRating());
                        notifyItemChanged(holder.getBindingAdapterPosition());
                    })
                    .setNegativeButton("Annuler", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() { return stars.size(); }

    @Override
    public Filter getFilter() { return starFilter; }

    private final Filter starFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Star> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(starsFull);
            } else {
                String pattern = constraint.toString().toLowerCase().trim();
                for (Star item : starsFull) {
                    if (item.getName().toLowerCase().contains(pattern)) filteredList.add(item);
                }
            }
            FilterResults res = new FilterResults();
            res.values = filteredList;
            return res;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            stars.clear();
            stars.addAll((List<Star>) results.values);
            notifyDataSetChanged();
        }
    };

    public static class StarViewHolder extends RecyclerView.ViewHolder {
        ImageView img_star;
        TextView txt_name;
        RatingBar rb_stars;

        public StarViewHolder(@NonNull View itemView) {
            super(itemView);
            img_star = itemView.findViewById(R.id.img);
            txt_name = itemView.findViewById(R.id.name);
            rb_stars = itemView.findViewById(R.id.stars);
        }
    }
}