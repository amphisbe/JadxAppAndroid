package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;

/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractConcatenatedTimeline extends Timeline {
    private final int childCount;
    private final boolean isAtomic;
    private final ShuffleOrder shuffleOrder;

    public AbstractConcatenatedTimeline(boolean z3, ShuffleOrder shuffleOrder) {
        this.isAtomic = z3;
        this.shuffleOrder = shuffleOrder;
        this.childCount = shuffleOrder.getLength();
    }

    private int getNextChildIndex(int i7, boolean z3) {
        if (z3) {
            return this.shuffleOrder.getNextIndex(i7);
        }
        if (i7 < this.childCount - 1) {
            return i7 + 1;
        }
        return -1;
    }

    private int getPreviousChildIndex(int i7, boolean z3) {
        if (z3) {
            return this.shuffleOrder.getPreviousIndex(i7);
        }
        if (i7 > 0) {
            return i7 - 1;
        }
        return -1;
    }

    public abstract int getChildIndexByChildUid(Object obj);

    public abstract int getChildIndexByPeriodIndex(int i7);

    public abstract int getChildIndexByWindowIndex(int i7);

    public abstract Object getChildUidByChildIndex(int i7);

    public abstract int getFirstPeriodIndexByChildIndex(int i7);

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getFirstWindowIndex(boolean z3) {
        if (this.childCount == 0) {
            return -1;
        }
        if (this.isAtomic) {
            z3 = false;
        }
        int firstIndex = z3 ? this.shuffleOrder.getFirstIndex() : 0;
        while (getTimelineByChildIndex(firstIndex).isEmpty()) {
            firstIndex = getNextChildIndex(firstIndex, z3);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return getTimelineByChildIndex(firstIndex).getFirstWindowIndex(z3) + getFirstWindowIndexByChildIndex(firstIndex);
    }

    public abstract int getFirstWindowIndexByChildIndex(int i7);

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public final int getIndexOfPeriod(Object obj) {
        int indexOfPeriod;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int childIndexByChildUid = getChildIndexByChildUid(obj2);
        if (childIndexByChildUid == -1 || (indexOfPeriod = getTimelineByChildIndex(childIndexByChildUid).getIndexOfPeriod(obj3)) == -1) {
            return -1;
        }
        return getFirstPeriodIndexByChildIndex(childIndexByChildUid) + indexOfPeriod;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getLastWindowIndex(boolean z3) {
        int i7 = this.childCount;
        if (i7 == 0) {
            return -1;
        }
        if (this.isAtomic) {
            z3 = false;
        }
        int lastIndex = z3 ? this.shuffleOrder.getLastIndex() : i7 - 1;
        while (getTimelineByChildIndex(lastIndex).isEmpty()) {
            lastIndex = getPreviousChildIndex(lastIndex, z3);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return getTimelineByChildIndex(lastIndex).getLastWindowIndex(z3) + getFirstWindowIndexByChildIndex(lastIndex);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getNextWindowIndex(int i7, int i9, boolean z3) {
        if (this.isAtomic) {
            if (i9 == 1) {
                i9 = 2;
            }
            z3 = false;
        }
        int childIndexByWindowIndex = getChildIndexByWindowIndex(i7);
        int firstWindowIndexByChildIndex = getFirstWindowIndexByChildIndex(childIndexByWindowIndex);
        int nextWindowIndex = getTimelineByChildIndex(childIndexByWindowIndex).getNextWindowIndex(i7 - firstWindowIndexByChildIndex, i9 != 2 ? i9 : 0, z3);
        if (nextWindowIndex != -1) {
            return firstWindowIndexByChildIndex + nextWindowIndex;
        }
        int nextChildIndex = getNextChildIndex(childIndexByWindowIndex, z3);
        while (nextChildIndex != -1 && getTimelineByChildIndex(nextChildIndex).isEmpty()) {
            nextChildIndex = getNextChildIndex(nextChildIndex, z3);
        }
        if (nextChildIndex != -1) {
            return getTimelineByChildIndex(nextChildIndex).getFirstWindowIndex(z3) + getFirstWindowIndexByChildIndex(nextChildIndex);
        }
        if (i9 == 2) {
            return getFirstWindowIndex(z3);
        }
        return -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public final Timeline.Period getPeriod(int i7, Timeline.Period period, boolean z3) {
        int childIndexByPeriodIndex = getChildIndexByPeriodIndex(i7);
        int firstWindowIndexByChildIndex = getFirstWindowIndexByChildIndex(childIndexByPeriodIndex);
        getTimelineByChildIndex(childIndexByPeriodIndex).getPeriod(i7 - getFirstPeriodIndexByChildIndex(childIndexByPeriodIndex), period, z3);
        period.windowIndex += firstWindowIndexByChildIndex;
        if (z3) {
            period.uid = Pair.create(getChildUidByChildIndex(childIndexByPeriodIndex), period.uid);
        }
        return period;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getPreviousWindowIndex(int i7, int i9, boolean z3) {
        if (this.isAtomic) {
            if (i9 == 1) {
                i9 = 2;
            }
            z3 = false;
        }
        int childIndexByWindowIndex = getChildIndexByWindowIndex(i7);
        int firstWindowIndexByChildIndex = getFirstWindowIndexByChildIndex(childIndexByWindowIndex);
        int previousWindowIndex = getTimelineByChildIndex(childIndexByWindowIndex).getPreviousWindowIndex(i7 - firstWindowIndexByChildIndex, i9 != 2 ? i9 : 0, z3);
        if (previousWindowIndex != -1) {
            return firstWindowIndexByChildIndex + previousWindowIndex;
        }
        int previousChildIndex = getPreviousChildIndex(childIndexByWindowIndex, z3);
        while (previousChildIndex != -1 && getTimelineByChildIndex(previousChildIndex).isEmpty()) {
            previousChildIndex = getPreviousChildIndex(previousChildIndex, z3);
        }
        if (previousChildIndex != -1) {
            return getTimelineByChildIndex(previousChildIndex).getLastWindowIndex(z3) + getFirstWindowIndexByChildIndex(previousChildIndex);
        }
        if (i9 == 2) {
            return getLastWindowIndex(z3);
        }
        return -1;
    }

    public abstract Timeline getTimelineByChildIndex(int i7);

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public final Timeline.Window getWindow(int i7, Timeline.Window window, boolean z3, long j) {
        int childIndexByWindowIndex = getChildIndexByWindowIndex(i7);
        int firstWindowIndexByChildIndex = getFirstWindowIndexByChildIndex(childIndexByWindowIndex);
        int firstPeriodIndexByChildIndex = getFirstPeriodIndexByChildIndex(childIndexByWindowIndex);
        getTimelineByChildIndex(childIndexByWindowIndex).getWindow(i7 - firstWindowIndexByChildIndex, window, z3, j);
        window.firstPeriodIndex += firstPeriodIndexByChildIndex;
        window.lastPeriodIndex += firstPeriodIndexByChildIndex;
        return window;
    }
}
