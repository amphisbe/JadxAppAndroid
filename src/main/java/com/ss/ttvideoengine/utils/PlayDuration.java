package com.ss.ttvideoengine.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public class PlayDuration {
    private static final int STATE_PLAYING = 1;
    private static final int STATE_STOP = 2;
    private int mState = 2;
    private int mPlayedDuration = 0;
    private long mStartPlayTime = 0;

    public void clear() {
        this.mPlayedDuration = 0;
        if (this.mState == 1) {
            this.mStartPlayTime = SystemClock.elapsedRealtime();
        }
    }

    public int getPlayedDuration() {
        if (this.mState == 1) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.mStartPlayTime;
            int i7 = (int) (jElapsedRealtime - j);
            if (i7 >= 0 && j > 0) {
                this.mPlayedDuration += i7;
            }
            this.mStartPlayTime = jElapsedRealtime;
        }
        return this.mPlayedDuration;
    }

    public void reset() {
        this.mState = 2;
        this.mPlayedDuration = 0;
        this.mStartPlayTime = 0L;
    }

    public void start() {
        if (this.mState == 2) {
            this.mStartPlayTime = SystemClock.elapsedRealtime();
            this.mState = 1;
        }
    }

    public void stop() {
        if (this.mState == 1) {
            this.mState = 2;
            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.mStartPlayTime);
            if (iElapsedRealtime >= 0) {
                this.mPlayedDuration += iElapsedRealtime;
            }
        }
    }
}
