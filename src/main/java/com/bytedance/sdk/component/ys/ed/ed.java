package com.bytedance.sdk.component.ys.ed;

import com.bytedance.sdk.component.ys.bzE;
import com.bytedance.sdk.component.ys.ys;

/* JADX INFO: loaded from: classes.dex */
public class ed implements ys {
    private boolean JXf;
    private String ZAy;
    private boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private bzE f18274pc;

    public ed(String str, boolean z3, boolean z7, bzE bze) {
        this.ZAy = str;
        this.ed = z3;
        this.JXf = z7;
        this.f18274pc = bze;
    }

    @Override // com.bytedance.sdk.component.ys.ys
    public boolean JXf() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.ys.ys
    public String ZAy() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.ys.ys
    public boolean ed() {
        return this.ed;
    }
}
