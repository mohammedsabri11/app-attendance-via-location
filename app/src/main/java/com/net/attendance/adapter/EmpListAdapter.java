package com.net.attendance.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import com.net.attendance.R;
import com.net.attendance.model.EmpModel;

import java.util.List;


public class EmpListAdapter extends RecyclerView.Adapter<EmpListAdapter.ViewHolder> {


    private Context mContext;
    private List<EmpModel> sEmpModel;

    public EmpListAdapter(Context mContext, List<EmpModel> sEmpModel) {
        this.mContext = mContext;
        this.sEmpModel = sEmpModel;

    }

    @Override
    public int getItemViewType(int position) {

        return 1;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {


        View rootView = LayoutInflater.from(mContext).inflate( R.layout.emp_item, parent, false);

        return new ViewHolder(rootView);

    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final EmpModel empModel = sEmpModel.get(position);

        holder.name.setText(empModel.getName());

        holder.phone.setText(empModel.getPhone());

    }

    @Override
    public int getItemCount() {
        return sEmpModel.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView name;

        TextView phone;

        ViewHolder(View itemView) {
            super(itemView);
            this.phone = itemView.findViewById(R.id.emp_phone);
            this.name = itemView.findViewById(R.id.emp_name);


        }
    }

}


