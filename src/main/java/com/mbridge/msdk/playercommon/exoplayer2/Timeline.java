package com.mbridge.msdk.playercommon.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Timeline {
    public static final Timeline EMPTY = new Timeline() { // from class: com.mbridge.msdk.playercommon.exoplayer2.Timeline.1
        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getIndexOfPeriod(Object obj) {
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public Period getPeriod(int i7, Period period, boolean z3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getPeriodCount() {
            return 0;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public Window getWindow(int i7, Window window, boolean z3, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getWindowCount() {
            return 0;
        }
    };

    public static final class Period {
        private AdPlaybackState adPlaybackState;
        public long durationUs;
        public Object id;
        private long positionInWindowUs;
        public Object uid;
        public int windowIndex;

        public int getAdCountInAdGroup(int i7) {
            return this.adPlaybackState.adGroups[i7].count;
        }

        public long getAdDurationUs(int i7, int i9) {
            AdPlaybackState.AdGroup adGroup = this.adPlaybackState.adGroups[i7];
            if (adGroup.count != -1) {
                return adGroup.durationsUs[i9];
            }
            return -9223372036854775807L;
        }

        public int getAdGroupCount() {
            return this.adPlaybackState.adGroupCount;
        }

        public int getAdGroupIndexAfterPositionUs(long j) {
            return this.adPlaybackState.getAdGroupIndexAfterPositionUs(j);
        }

        public int getAdGroupIndexForPositionUs(long j) {
            return this.adPlaybackState.getAdGroupIndexForPositionUs(j);
        }

        public long getAdGroupTimeUs(int i7) {
            return this.adPlaybackState.adGroupTimesUs[i7];
        }

        public long getAdResumePositionUs() {
            return this.adPlaybackState.adResumePositionUs;
        }

        public long getDurationMs() {
            return C.usToMs(this.durationUs);
        }

        public long getDurationUs() {
            return this.durationUs;
        }

        public int getFirstAdIndexToPlay(int i7) {
            return this.adPlaybackState.adGroups[i7].getFirstAdIndexToPlay();
        }

        public int getNextAdIndexToPlay(int i7, int i9) {
            return this.adPlaybackState.adGroups[i7].getNextAdIndexToPlay(i9);
        }

        public long getPositionInWindowMs() {
            return C.usToMs(this.positionInWindowUs);
        }

        public long getPositionInWindowUs() {
            return this.positionInWindowUs;
        }

        public boolean hasPlayedAdGroup(int i7) {
            return !this.adPlaybackState.adGroups[i7].hasUnplayedAds();
        }

        public boolean isAdAvailable(int i7, int i9) {
            AdPlaybackState.AdGroup adGroup = this.adPlaybackState.adGroups[i7];
            return (adGroup.count == -1 || adGroup.states[i9] == 0) ? false : true;
        }

        public Period set(Object obj, Object obj2, int i7, long j, long j9) {
            return set(obj, obj2, i7, j, j9, AdPlaybackState.NONE);
        }

        public Period set(Object obj, Object obj2, int i7, long j, long j9, AdPlaybackState adPlaybackState) {
            this.id = obj;
            this.uid = obj2;
            this.windowIndex = i7;
            this.durationUs = j;
            this.positionInWindowUs = j9;
            this.adPlaybackState = adPlaybackState;
            return this;
        }
    }

    public static final class Window {
        public long defaultPositionUs;
        public long durationUs;
        public int firstPeriodIndex;
        public boolean isDynamic;
        public boolean isSeekable;
        public int lastPeriodIndex;
        public long positionInFirstPeriodUs;
        public long presentationStartTimeMs;

        @Nullable
        public Object tag;
        public long windowStartTimeMs;

        public long getDefaultPositionMs() {
            return C.usToMs(this.defaultPositionUs);
        }

        public long getDefaultPositionUs() {
            return this.defaultPositionUs;
        }

        public long getDurationMs() {
            return C.usToMs(this.durationUs);
        }

        public long getDurationUs() {
            return this.durationUs;
        }

        public long getPositionInFirstPeriodMs() {
            return C.usToMs(this.positionInFirstPeriodUs);
        }

        public long getPositionInFirstPeriodUs() {
            return this.positionInFirstPeriodUs;
        }

        public Window set(@Nullable Object obj, long j, long j9, boolean z3, boolean z7, long j10, long j11, int i7, int i9, long j12) {
            this.tag = obj;
            this.presentationStartTimeMs = j;
            this.windowStartTimeMs = j9;
            this.isSeekable = z3;
            this.isDynamic = z7;
            this.defaultPositionUs = j10;
            this.durationUs = j11;
            this.firstPeriodIndex = i7;
            this.lastPeriodIndex = i9;
            this.positionInFirstPeriodUs = j12;
            return this;
        }
    }

    public int getFirstWindowIndex(boolean z3) {
        return isEmpty() ? -1 : 0;
    }

    public abstract int getIndexOfPeriod(Object obj);

    public int getLastWindowIndex(boolean z3) {
        if (isEmpty()) {
            return -1;
        }
        return getWindowCount() - 1;
    }

    public final int getNextPeriodIndex(int i7, Period period, Window window, int i9, boolean z3) {
        int i10 = getPeriod(i7, period).windowIndex;
        if (getWindow(i10, window).lastPeriodIndex != i7) {
            return i7 + 1;
        }
        int nextWindowIndex = getNextWindowIndex(i10, i9, z3);
        if (nextWindowIndex == -1) {
            return -1;
        }
        return getWindow(nextWindowIndex, window).firstPeriodIndex;
    }

    public int getNextWindowIndex(int i7, int i9, boolean z3) {
        if (i9 == 0) {
            if (i7 == getLastWindowIndex(z3)) {
                return -1;
            }
            return i7 + 1;
        }
        if (i9 == 1) {
            return i7;
        }
        if (i9 == 2) {
            return i7 == getLastWindowIndex(z3) ? getFirstWindowIndex(z3) : i7 + 1;
        }
        throw new IllegalStateException();
    }

    public final Period getPeriod(int i7, Period period) {
        return getPeriod(i7, period, false);
    }

    public abstract Period getPeriod(int i7, Period period, boolean z3);

    public abstract int getPeriodCount();

    public final Pair<Integer, Long> getPeriodPosition(Window window, Period period, int i7, long j) {
        return getPeriodPosition(window, period, i7, j, 0L);
    }

    public int getPreviousWindowIndex(int i7, int i9, boolean z3) {
        if (i9 == 0) {
            if (i7 == getFirstWindowIndex(z3)) {
                return -1;
            }
            return i7 - 1;
        }
        if (i9 == 1) {
            return i7;
        }
        if (i9 == 2) {
            return i7 == getFirstWindowIndex(z3) ? getLastWindowIndex(z3) : i7 - 1;
        }
        throw new IllegalStateException();
    }

    public final Window getWindow(int i7, Window window) {
        return getWindow(i7, window, false);
    }

    public abstract Window getWindow(int i7, Window window, boolean z3, long j);

    public abstract int getWindowCount();

    public final boolean isEmpty() {
        return getWindowCount() == 0;
    }

    public final boolean isLastPeriod(int i7, Period period, Window window, int i9, boolean z3) {
        return getNextPeriodIndex(i7, period, window, i9, z3) == -1;
    }

    public final Pair<Integer, Long> getPeriodPosition(Window window, Period period, int i7, long j, long j9) {
        Assertions.checkIndex(i7, 0, getWindowCount());
        getWindow(i7, window, false, j9);
        if (j == -9223372036854775807L) {
            j = window.getDefaultPositionUs();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i9 = window.firstPeriodIndex;
        long positionInFirstPeriodUs = window.getPositionInFirstPeriodUs() + j;
        long durationUs = getPeriod(i9, period).getDurationUs();
        while (durationUs != -9223372036854775807L && positionInFirstPeriodUs >= durationUs && i9 < window.lastPeriodIndex) {
            positionInFirstPeriodUs -= durationUs;
            i9++;
            durationUs = getPeriod(i9, period).getDurationUs();
        }
        return Pair.create(Integer.valueOf(i9), Long.valueOf(positionInFirstPeriodUs));
    }

    public final Window getWindow(int i7, Window window, boolean z3) {
        return getWindow(i7, window, z3, 0L);
    }
}
