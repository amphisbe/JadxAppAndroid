package com.mbridge.msdk.playercommon.exoplayer2.util;

import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class LongArray {
    private static final int DEFAULT_INITIAL_CAPACITY = 32;
    private int size;
    private long[] values;

    public LongArray() {
        this(32);
    }

    public void add(long j) {
        int i7 = this.size;
        long[] jArr = this.values;
        if (i7 == jArr.length) {
            this.values = Arrays.copyOf(jArr, i7 * 2);
        }
        long[] jArr2 = this.values;
        int i9 = this.size;
        this.size = i9 + 1;
        jArr2[i9] = j;
    }

    public long get(int i7) {
        if (i7 >= 0 && i7 < this.size) {
            return this.values[i7];
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Invalid index ", ", size is ");
        sbQ.append(this.size);
        throw new IndexOutOfBoundsException(sbQ.toString());
    }

    public int size() {
        return this.size;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.values, this.size);
    }

    public LongArray(int i7) {
        this.values = new long[i7];
    }
}
