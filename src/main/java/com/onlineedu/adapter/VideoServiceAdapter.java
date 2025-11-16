package com.onlineedu.adapter;

import com.onlineedu.core.interfaces.IExternalVideoService;

public class VideoServiceAdapter implements IExternalVideoService {
    private final ExternalVideoSDK sdk;

    public VideoServiceAdapter(ExternalVideoSDK sdk) {
        this.sdk = sdk;
    }

    @Override
    public void play(String videoId) { sdk.startStream(videoId); }

    @Override
    public String getStatus(String videoId) { return sdk.status(videoId); }
}