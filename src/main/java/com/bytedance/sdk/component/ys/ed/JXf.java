package com.bytedance.sdk.component.ys.ed;

import com.bytedance.sdk.component.ys.HFI;
import com.bytedance.sdk.component.ys.qQ;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JXf<T> implements HFI {
    private T JXf;
    Map<String, String> ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18273pc;
    private qQ ys;

    public JXf(int i7, T t10, String str) {
        this.ed = i7;
        this.JXf = t10;
        this.f18273pc = str;
    }

    @Override // com.bytedance.sdk.component.ys.HFI
    public T JXf() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.ys.HFI
    public qQ ZAy() {
        return this.ys;
    }

    @Override // com.bytedance.sdk.component.ys.HFI
    public int ed() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.ys.HFI
    public String pc() {
        return this.f18273pc;
    }

    @Override // com.bytedance.sdk.component.ys.HFI
    public Map<String, String> ys() {
        return this.ZAy;
    }

    public void ZAy(qQ qQVar) {
        this.ys = qQVar;
    }

    public JXf(int i7, T t10, String str, Map<String, String> map) {
        this(i7, t10, str);
        this.ZAy = map;
    }
}
