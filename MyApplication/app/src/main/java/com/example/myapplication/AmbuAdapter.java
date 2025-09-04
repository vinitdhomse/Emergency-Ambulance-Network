package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class AmbuAdapter extends RecyclerView.Adapter<AmbuAdapter.ViewHolder> {


    ArrayList<Ambulance> mList;
    private RecyclerViewClickListener listener;

    public AmbuAdapter(ArrayList<Ambulance> mList, RecyclerViewClickListener listener) {
        this.mList = mList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.useritem,parent,false);

        return new AmbuAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {


        Ambulance vacancy1 = mList.get(position);
        holder.txtbname.setText("Hospital Name: "+vacancy1.getName());
        holder.txtaddress.setText("Address: "+vacancy1.getAddress());
        holder.txttype.setText("Number: "+vacancy1.getNumber());
        holder.txtcate.setText("Driver Name: "+vacancy1.getDname());
        Glide.with(holder.img1.getContext()).load(vacancy1.getImageurl()).into(holder.img1);
        holder.call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:"+vacancy1.number));
                view.getContext().startActivity(intent);
            }
        });

        holder.send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(view.getContext(), sendrequest.class);
                intent.putExtra("dname",vacancy1.dname);
                view.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mList.size();
    }

    public interface RecyclerViewClickListener{
        void onClick(View v, int position);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView img1,call,send;
        TextView txtbname,txtaddress,txttype,txtcate;

        RelativeLayout relativeLayout;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            img1 =itemView.findViewById(R.id.img1);
            txtbname = itemView.findViewById(R.id.nametext);
            txtaddress = itemView.findViewById(R.id.coursetext);
            txttype = itemView.findViewById(R.id.emailtext);
            relativeLayout = itemView.findViewById(R.id.relative);
            txtcate = itemView.findViewById(R.id.address);
            call = itemView.findViewById(R.id.call);
            send = itemView.findViewById(R.id.send);


        }


    }
}
