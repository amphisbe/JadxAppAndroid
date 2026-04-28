package com.kwai.network.a;

import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ya f21732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f21733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Executor f21734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Executor f21735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<Integer, String> f21736e = Z1.a.s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, ReentrantLock> f21737f = new WeakHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f21738g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f21739h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f21740i = new AtomicBoolean(false);
    public final Object j = new Object();

    public ab(ya yaVar) {
        this.f21732a = yaVar;
        this.f21733b = yaVar.f23757g;
        this.f21734c = yaVar.f23758h;
        this.f21735d = yaVar.f23759i;
    }

    public final void a() {
        if (!this.f21732a.j && ((ExecutorService) this.f21733b).isShutdown()) {
            ya yaVar = this.f21732a;
            this.f21733b = u8.a(yaVar.f23760l, yaVar.f23761m, yaVar.f23762n);
        }
        if (this.f21732a.k || !((ExecutorService) this.f21734c).isShutdown()) {
            return;
        }
        ya yaVar2 = this.f21732a;
        this.f21734c = u8.a(yaVar2.f23760l, yaVar2.f23761m, yaVar2.f23762n);
    }
}
