package com.pgl.ssdk;

import com.pgl.ssdk.c1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public class d1<T extends c1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BlockingQueue<T> f30633b = new LinkedBlockingQueue();

    private d1(int i7) {
        this.f30632a = i7;
    }

    public static d1 a(int i7) {
        return new d1(i7);
    }

    public T a() {
        return this.f30633b.poll();
    }
}
