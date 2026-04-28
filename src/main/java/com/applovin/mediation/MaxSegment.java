package com.applovin.mediation;

import com.applovin.impl.sdk.o;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxSegment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f16450b;

    public MaxSegment(int i7, List<Integer> list) {
        this.f16449a = i7;
        this.f16450b = list;
        a(i7);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            a(it.next().intValue());
        }
    }

    private void a(int i7) {
        if (i7 >= 0) {
            return;
        }
        o.h("MaxSegment", "Please ensure that the segment value entered is a non-negative number in the range of [0, 2147483647]: " + i7);
    }

    public int getKey() {
        return this.f16449a;
    }

    public List<Integer> getValues() {
        return this.f16450b;
    }

    public String toString() {
        return "MaxSegment{key=" + this.f16449a + ", values=" + this.f16450b + '}';
    }
}
