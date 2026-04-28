package com.bytedance.sdk.component.HFI.ZAy.ZAy.ed;

import com.bytedance.sdk.component.HFI.ZAy.pc.ZAy;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract class pc<T extends com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> {
    private Queue<String> JXf;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy ZAy;
    private Queue<T> ed = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18131pc;

    public pc(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy, Queue<String> queue, String str) {
        this.ZAy = zAy;
        this.JXf = queue;
        this.f18131pc = str;
    }

    public void ZAy(T t10) {
        Queue<T> queue = this.ed;
        if (queue == null || t10 == null) {
            return;
        }
        queue.offer(t10);
    }

    public synchronized boolean ed(int i7, int i9) {
        int size = this.ed.size();
        int iZAy = this.ZAy.ZAy();
        return (i7 == 2 || i7 == 1) ? com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.JXf() ? size > 0 : size >= iZAy : size >= iZAy;
    }

    public synchronized List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ZAy(int i7, int i9) {
        if (!ed(i7, i9)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.ZAy.ZAy());
        do {
            T tPoll = this.ed.poll();
            if (tPoll == null) {
                break;
            }
            arrayList.add(tPoll);
        } while (arrayList.size() != this.ZAy.ed());
        return arrayList;
    }

    public synchronized void ZAy(int i7, List<T> list) {
        if (i7 != -1 && i7 != 200 && i7 != 509) {
            this.ed.addAll(list);
        } else {
            this.ed.size();
        }
    }
}
