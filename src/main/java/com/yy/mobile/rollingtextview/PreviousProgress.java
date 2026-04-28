package com.yy.mobile.rollingtextview;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/yy/mobile/rollingtextview/PreviousProgress;", "", "currentIndex", "", "offsetPercentage", "", NotificationCompat.CATEGORY_PROGRESS, "currentChar", "", "currentWidth", "", "<init>", "(IDDCF)V", "getCurrentIndex", "()I", "getOffsetPercentage", "()D", "getProgress", "getCurrentChar", "()C", "getCurrentWidth", "()F", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreviousProgress {
    private final char currentChar;
    private final int currentIndex;
    private final float currentWidth;
    private final double offsetPercentage;
    private final double progress;

    public PreviousProgress(int i7, double d9, double d10, char c5, float f5) {
        this.currentIndex = i7;
        this.offsetPercentage = d9;
        this.progress = d10;
        this.currentChar = c5;
        this.currentWidth = f5;
    }

    public static /* synthetic */ PreviousProgress copy$default(PreviousProgress previousProgress, int i7, double d9, double d10, char c5, float f5, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = previousProgress.currentIndex;
        }
        if ((i9 & 2) != 0) {
            d9 = previousProgress.offsetPercentage;
        }
        double d11 = d9;
        if ((i9 & 4) != 0) {
            d10 = previousProgress.progress;
        }
        double d12 = d10;
        if ((i9 & 8) != 0) {
            c5 = previousProgress.currentChar;
        }
        char c8 = c5;
        if ((i9 & 16) != 0) {
            f5 = previousProgress.currentWidth;
        }
        return previousProgress.copy(i7, d11, d12, c8, f5);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final char getCurrentChar() {
        return this.currentChar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getCurrentWidth() {
        return this.currentWidth;
    }

    public final PreviousProgress copy(int currentIndex, double offsetPercentage, double progress, char currentChar, float currentWidth) {
        return new PreviousProgress(currentIndex, offsetPercentage, progress, currentChar, currentWidth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviousProgress)) {
            return false;
        }
        PreviousProgress previousProgress = (PreviousProgress) other;
        return this.currentIndex == previousProgress.currentIndex && Double.compare(this.offsetPercentage, previousProgress.offsetPercentage) == 0 && Double.compare(this.progress, previousProgress.progress) == 0 && this.currentChar == previousProgress.currentChar && Float.compare(this.currentWidth, previousProgress.currentWidth) == 0;
    }

    public final char getCurrentChar() {
        return this.currentChar;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final float getCurrentWidth() {
        return this.currentWidth;
    }

    public final double getOffsetPercentage() {
        return this.offsetPercentage;
    }

    public final double getProgress() {
        return this.progress;
    }

    public int hashCode() {
        return Float.hashCode(this.currentWidth) + ((Character.hashCode(this.currentChar) + ((Double.hashCode(this.progress) + ((Double.hashCode(this.offsetPercentage) + (Integer.hashCode(this.currentIndex) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "PreviousProgress(currentIndex=" + this.currentIndex + ", offsetPercentage=" + this.offsetPercentage + ", progress=" + this.progress + ", currentChar=" + this.currentChar + ", currentWidth=" + this.currentWidth + ")";
    }

    public /* synthetic */ PreviousProgress(int i7, double d9, double d10, char c5, float f5, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, d9, d10, (i9 & 8) != 0 ? (char) 0 : c5, (i9 & 16) != 0 ? 0.0f : f5);
    }
}
