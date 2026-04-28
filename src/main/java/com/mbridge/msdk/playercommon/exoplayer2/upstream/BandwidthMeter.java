package com.mbridge.msdk.playercommon.exoplayer2.upstream;

/* JADX INFO: loaded from: classes3.dex */
public interface BandwidthMeter {

    public interface EventListener {
        void onBandwidthSample(int i7, long j, long j9);
    }

    long getBitrateEstimate();
}
