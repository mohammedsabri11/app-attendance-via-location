package com.net.attendance.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.net.attendance.R;
import com.net.attendance.model.AttendanceModel;

import java.util.List;


public class AttendanceListAdapter extends RecyclerView.Adapter<AttendanceListAdapter.ViewHolder> {

    private Context mContext;
    private List<AttendanceModel> mAttendanceModel;

    @Override
    public int getItemViewType(int position) {

            return 1;

    }




    @Override
    public ViewHolder onCreateViewHolder(  ViewGroup parent, int viewType) {


                View rootView = LayoutInflater.from(mContext).inflate( R.layout.attendance_item, parent, false);

        return new ViewHolder(rootView);

    }
   

    @Override
    public void onBindViewHolder( ViewHolder holder, int position) {
final AttendanceModel attendanceModel = mAttendanceModel.get(position);

holder.date.setText(attendanceModel.getDate());


     holder.name.setText(attendanceModel.getName());
        holder.timeIn.setText(attendanceModel.getTimeIn());
        holder.timeOut.setText(attendanceModel.getTimeOut());
        if (attendanceModel.getState().equals("ontime")) {
            holder.state.setBackground(mContext.getResources().getDrawable(R.drawable.ontime_background));


        }else{
            holder.state.setBackground(mContext.getResources().getDrawable(R.drawable.late_background));


        }   holder.state.setText(attendanceModel.getState());

    }

    @Override
    public int getItemCount() {
        return mAttendanceModel.size();
    }

    public AttendanceListAdapter(Context mContext, List<AttendanceModel> mAttendanceModel) {
        this.mContext = mContext;
        this.mAttendanceModel = mAttendanceModel;


    }
    public class ViewHolder extends RecyclerView.ViewHolder{

        public TextView name;
        public TextView date;
        public TextView state;
        public TextView timeIn;
        public TextView timeOut;
        public ViewHolder(View itemView) {
            super(itemView);

            this.name = itemView.findViewById(R.id.name);
            this.date = itemView.findViewById(R.id.date);

            this.state = itemView.findViewById(R.id.state);
            this.timeIn = itemView.findViewById(R.id.time_in);
            this.timeOut = itemView.findViewById(R.id.time_out);


        }
    }

}
