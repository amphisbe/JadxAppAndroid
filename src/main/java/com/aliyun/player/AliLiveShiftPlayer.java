package com.aliyun.player;

import com.aliyun.player.source.LiveShift;

/* JADX INFO: loaded from: classes.dex */
public interface AliLiveShiftPlayer extends IPlayer {

    public interface OnSeekLiveCompletionListener {
        void onSeekLiveCompletion(long j);
    }

    public interface OnTimeShiftUpdaterListener {
        void onUpdater(long j, long j9, long j10);
    }

    long getCurrentLiveTime();

    long getCurrentTime();

    void seekToLiveTime(long j);

    void setDataSource(LiveShift liveShift);

    void setOnSeekLiveCompletionListener(OnSeekLiveCompletionListener onSeekLiveCompletionListener);

    void setOnTimeShiftUpdaterListener(OnTimeShiftUpdaterListener onTimeShiftUpdaterListener);
}
