package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;

/* JADX INFO: loaded from: classes3.dex */
final class MediaPeriodInfo {
    public final long contentPositionUs;
    public final long durationUs;
    public final long endPositionUs;
    public final MediaSource.MediaPeriodId id;
    public final boolean isFinal;
    public final boolean isLastInTimelinePeriod;
    public final long startPositionUs;

    public MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long j, long j9, long j10, long j11, boolean z3, boolean z7) {
        this.id = mediaPeriodId;
        this.startPositionUs = j;
        this.endPositionUs = j9;
        this.contentPositionUs = j10;
        this.durationUs = j11;
        this.isLastInTimelinePeriod = z3;
        this.isFinal = z7;
    }

    public MediaPeriodInfo copyWithPeriodIndex(int i7) {
        return new MediaPeriodInfo(this.id.copyWithPeriodIndex(i7), this.startPositionUs, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
    }

    public MediaPeriodInfo copyWithStartPositionUs(long j) {
        return new MediaPeriodInfo(this.id, j, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
    }
}
