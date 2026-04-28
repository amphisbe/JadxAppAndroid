package com.bytedance.sdk.component.CjQ;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class qQ<V> extends FutureTask<V> implements Comparable<qQ<V>> {
    private int ZAy;
    private int ed;

    public qQ(Callable<V> callable, int i7, int i9) {
        super(callable);
        this.ZAy = i7 == -1 ? 5 : i7;
        this.ed = i9;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public int compareTo(qQ qQVar) {
        if (ZAy() < qQVar.ZAy()) {
            return 1;
        }
        return ZAy() > qQVar.ZAy() ? -1 : 0;
    }

    public int ZAy() {
        return this.ZAy;
    }
}
