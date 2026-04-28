package com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends com.bytedance.sdk.component.ed.ZAy.pc {
    private ExecutorService ZAy;
    private List<com.bytedance.sdk.component.ed.ZAy.ed> ed = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.ed.ZAy.ed> JXf = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private AtomicInteger f18238pc = new AtomicInteger(64);

    public HFI() {
        if (this.ZAy == null) {
            this.ZAy = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.HFI.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public List<com.bytedance.sdk.component.ed.ZAy.ed> JXf() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public void ZAy(int i7) {
        this.f18238pc.set(i7);
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public ExecutorService ed() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public List<com.bytedance.sdk.component.ed.ZAy.ed> pc() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public int ZAy() {
        return this.f18238pc.get();
    }
}
