package com.company.model;
import java.io.IOException;


    public class SystemOperation {


        public void setShutdown(long value) {
            try {
                Process processShutdown = Runtime.getRuntime().exec("shutdown -s -t " + (value * 3600));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


        public void cancelOperation() {
            try {
                Process processCancel = Runtime.getRuntime().exec("shutdown -a");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

