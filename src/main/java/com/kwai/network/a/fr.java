package com.kwai.network.a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes3.dex */
public class fr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue<Object> f22105a = new ConcurrentLinkedQueue<>();

    public synchronized List<Object> a(int i7) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (int i9 = 0; i9 < i7; i9++) {
            Object objPoll = this.f22105a.poll();
            if (objPoll == null) {
                break;
            }
            arrayList.add(objPoll);
        }
        return arrayList;
    }

    public long b() {
        long size = this.f22105a.size();
        gc.a("MemReportCache", "size() = " + size);
        return size;
    }

    public synchronized void a() {
        this.f22105a.clear();
    }
}
