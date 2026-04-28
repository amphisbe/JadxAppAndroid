package com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.sdk.component.ed.ZAy.pc {
    public static volatile cMH ZAy;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ExecutorService f18239pc;
    private List<com.bytedance.sdk.component.ed.ZAy.ed> ed = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.ed.ZAy.ed> JXf = new CopyOnWriteArrayList();

    public ZAy(ExecutorService executorService) {
        this.f18239pc = executorService;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public List<com.bytedance.sdk.component.ed.ZAy.ed> JXf() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public int ZAy() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public ExecutorService ed() {
        ExecutorService executorServiceZAy = ZAy != null ? ZAy.ZAy() : null;
        return executorServiceZAy != null ? executorServiceZAy : this.f18239pc;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public List<com.bytedance.sdk.component.ed.ZAy.ed> pc() {
        return this.JXf;
    }

    public boolean ys() {
        return (ZAy == null || ZAy.ZAy() == null) ? false : true;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.pc
    public void ZAy(int i7) {
    }

    public static void ZAy(cMH cmh) {
        ZAy = cmh;
    }
}
