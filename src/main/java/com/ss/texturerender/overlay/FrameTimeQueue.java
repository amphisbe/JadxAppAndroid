package com.ss.texturerender.overlay;

import Z1.a;
import java.io.Serializable;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public class FrameTimeQueue {
    private LinkedList<FrameTime> mTimeQueue = new LinkedList<>();

    public static class FrameTime implements Serializable {
        public long pts;
        public long updateClockTime;

        public FrameTime(long j, long j9) {
            this.pts = j;
            this.updateClockTime = j9;
        }
    }

    public void add(FrameTime frameTime) {
        this.mTimeQueue.offer(frameTime);
    }

    public void clear() {
        this.mTimeQueue.clear();
    }

    public FrameTime getLast() {
        return this.mTimeQueue.getLast();
    }

    public int getSize() {
        return this.mTimeQueue.size();
    }

    public FrameTime poll(long j) {
        FrameTime frameTimePoll = null;
        while (!this.mTimeQueue.isEmpty()) {
            long j9 = this.mTimeQueue.element().updateClockTime;
            if (j <= j9) {
                if (frameTimePoll == null) {
                    return this.mTimeQueue.poll();
                }
                long j10 = frameTimePoll.updateClockTime;
                if (j > j10) {
                    return j - j10 < j9 - j ? frameTimePoll : this.mTimeQueue.poll();
                }
            }
            frameTimePoll = this.mTimeQueue.poll();
            if (this.mTimeQueue.isEmpty()) {
                return frameTimePoll;
            }
        }
        return null;
    }

    public String toString() {
        String strG = "";
        for (int i7 = 0; i7 < this.mTimeQueue.size(); i7++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strG);
            sb2.append("pts[");
            sb2.append(i7);
            sb2.append("]:");
            strG = a.g(this.mTimeQueue.get(i7).pts, ";", sb2);
        }
        return strG;
    }
}
