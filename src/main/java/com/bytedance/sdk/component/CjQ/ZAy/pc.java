package com.bytedance.sdk.component.CjQ.ZAy;

import com.bytedance.sdk.component.CjQ.ZAy.JXf;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class pc<T extends JXf> {
    private int ZAy;
    private BlockingQueue<T> ed = new LinkedBlockingQueue();

    private pc(int i7) {
        this.ZAy = i7;
    }

    public static pc ZAy(int i7) {
        return new pc(i7);
    }

    public T ZAy() {
        return this.ed.poll();
    }

    public boolean ZAy(T t10) {
        if (t10 == null) {
            return false;
        }
        t10.ZAy();
        if (this.ed.size() >= this.ZAy) {
            return false;
        }
        return this.ed.offer(t10);
    }
}
