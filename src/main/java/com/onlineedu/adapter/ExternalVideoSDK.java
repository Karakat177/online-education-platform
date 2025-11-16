package com.onlineedu.adapter;

public class ExternalVideoSDK {
    public void startStream(String token) {
        System.out.println("[ExternalVideoSDK] start stream token=" + token);
    }
    public String status(String token) {
        return "PLAYING";
    }
}