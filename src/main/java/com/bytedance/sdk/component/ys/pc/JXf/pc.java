package com.bytedance.sdk.component.ys.pc.JXf;

import com.bytedance.sdk.component.ys.par;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pc<T> implements par {
    private boolean CjQ;
    private int HFI;
    private boolean JEb;
    private T JXf;
    private String ZAy;
    private com.bytedance.sdk.component.ys.qQ cMH;
    private String ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private T f18284pc;
    private Map<String, String> qQ;
    private int ys;

    @Override // com.bytedance.sdk.component.ys.par
    public boolean HFI() {
        return this.JEb;
    }

    @Override // com.bytedance.sdk.component.ys.par
    public T JXf() {
        return this.f18284pc;
    }

    public pc ZAy(JXf jXf, T t10) {
        this.JXf = t10;
        this.ZAy = jXf.cMH();
        this.ed = jXf.ZAy();
        this.ys = jXf.ed();
        this.HFI = jXf.JXf();
        this.JEb = jXf.TH();
        this.cMH = jXf.GEA();
        this.par = jXf.NJ();
        return this;
    }

    @Override // com.bytedance.sdk.component.ys.par
    public T ed() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.ys.par
    public Map<String, String> pc() {
        return this.qQ;
    }

    @Override // com.bytedance.sdk.component.ys.par
    public int qQ() {
        return this.par;
    }

    @Override // com.bytedance.sdk.component.ys.par
    public boolean ys() {
        return this.CjQ;
    }

    public pc ZAy(JXf jXf, T t10, Map<String, String> map, boolean z3) {
        this.qQ = map;
        this.CjQ = z3;
        return ZAy(jXf, t10);
    }

    @Override // com.bytedance.sdk.component.ys.par
    public String ZAy() {
        return this.ed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.ys.par
    public void ZAy(Object obj) {
        this.f18284pc = this.JXf;
        this.JXf = obj;
    }
}
