package com.net.attendance.model;

/**
 * Created by user on 07/03/20.
 */

public class AttendanceModel {

    private String id;
    private String name;
    private String date;
    private String state;
    private String timeIn;
    private String timeOut;
    public AttendanceModel(String id, String name, String date,String timeIn, String timeOut,String state) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
        this.state = state;
    }

    public String getTimeIn() {
        return timeIn;
    }

    public String getTimeOut() {
        return timeOut;
    }

    public AttendanceModel(String id, String date, String timeIn, String timeOut, String state) {
        this.id = id;
        this.date = date;

        this.timeIn = timeIn;
        this.timeOut = timeOut;
        this.state = state;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getState() {
        return state;
    }
}
