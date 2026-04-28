package com.yy.mobile.rollingtextview;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/yy/mobile/rollingtextview/NextProgress;", "", "currentIndex", "", "offsetPercentage", "", NotificationCompat.CATEGORY_PROGRESS, "<init>", "(IDD)V", "getCurrentIndex", "()I", "getOffsetPercentage", "()D", "getProgress", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NextProgress {
    private final int currentIndex;
    private final double offsetPercentage;
    private final double progress;

    public NextProgress(int i7, double d9, double d10) {
        this.currentIndex = i7;
        this.offsetPercentage = d9;
        this.progress = d10;
    }

    public static /* synthetic */ NextProgress copy$default(NextProgress nextProgress, int i7, double d9, double d10, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = nextProgress.currentIndex;
        }
        if ((i9 & 2) != 0) {
            d9 = nextProgress.offsetPercentage;
        }
        double d11 = d9;
        if ((i9 & 4) != 0) {
            d10 = nextProgress.progress;
        }
        return nextProgress.copy(i7, d11, d10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getOffsetPercentage() {
        return this.offsetPercentage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getProgress() {
        return this.progress;
    }

    public final NextProgress copy(int currentIndex, double offsetPercentage, double progress) {
        return new NextProgress(currentIndex, offsetPercentage, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextProgress)) {
            return false;
        }
        NextProgress nextProgress = (NextProgress) other;
        return this.currentIndex == nextProgress.currentIndex && Double.compare(this.offsetPercentage, nextProgress.offsetPercentage) == 0 && Double.compare(this.progress, nextProgress.progress) == 0;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final double getOffsetPercentage() {
        return this.offsetPercentage;
    }

    public final double getProgress() {
        return this.progress;
    }

    public int hashCode() {
        return Double.hashCode(this.progress) + ((Double.hashCode(this.offsetPercentage) + (Integer.hashCode(this.currentIndex) * 31)) * 31);
    }

    public String toString() {
        return "NextProgress(currentIndex=" + this.currentIndex + ", offsetPercentage=" + this.offsetPercentage + ", progress=" + this.progress + ")";
    }
}
