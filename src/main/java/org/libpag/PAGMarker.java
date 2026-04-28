package org.libpag;

/* JADX INFO: loaded from: classes4.dex */
public class PAGMarker {
    public String mComment;
    public long mDuration;
    public long mStartTime;

    public PAGMarker(long j, long j9, String str) {
        this.mStartTime = j;
        this.mDuration = j9;
        this.mComment = str;
    }
}
