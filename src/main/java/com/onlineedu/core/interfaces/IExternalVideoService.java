package com.onlineedu.core.interfaces;

public interface IExternalVideoService {
    void play(String videoId);
    String getStatus(String videoId);
}