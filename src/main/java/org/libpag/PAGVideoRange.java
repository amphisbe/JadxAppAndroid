package org.libpag;

/* JADX INFO: loaded from: classes4.dex */
public class PAGVideoRange {
    public long endTime;
    public long playDuration;
    public boolean reversed;
    public long startTime;

    public PAGVideoRange(long j, long j9, long j10, boolean z3) {
        this.startTime = j;
        this.endTime = j9;
        this.playDuration = j10;
        this.reversed = z3;
    }
}
