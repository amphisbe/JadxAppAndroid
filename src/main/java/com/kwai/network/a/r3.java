package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import j8.C3711b;
import k8.InterfaceC3785a;

/* JADX INFO: loaded from: classes3.dex */
public final class r3 implements w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h4 f23166a;

    public r3(h4 h4Var) {
        this.f23166a = h4Var;
    }

    @Override // com.kwai.network.a.w3
    public boolean a() {
        h4 h4Var = this.f23166a;
        if (h4Var != null) {
            return h4Var.f22241a;
        }
        return false;
    }

    @Override // com.kwai.network.a.w3
    public boolean b() {
        return this.f23166a != null;
    }

    @Override // com.kwai.network.a.w3
    public long c() {
        KNAdInfo kNAdInfo;
        h4 h4Var = this.f23166a;
        if (h4Var == null || (kNAdInfo = h4Var.f22244d) == null) {
            return 0L;
        }
        return kNAdInfo.creativeId;
    }

    @Override // com.kwai.network.a.w3
    public String d() {
        h4 h4Var = this.f23166a;
        if (h4Var != null) {
            return h4Var.f22242b;
        }
        return null;
    }

    @Override // com.kwai.network.a.w3
    public KNAdInfo e() {
        h4 h4Var = this.f23166a;
        if (h4Var != null) {
            return h4Var.f22244d;
        }
        return null;
    }

    @Override // com.kwai.network.a.w3
    public b3 g() {
        h4 h4Var = this.f23166a;
        if (h4Var != null) {
            return (b3) h4Var.f22243c.getValue();
        }
        return null;
    }

    @Override // com.kwai.network.a.w3
    public InterfaceC3785a h() {
        C3711b c3711b;
        h4 h4Var = this.f23166a;
        if (h4Var == null || (c3711b = h4Var.f22245e) == null) {
            return null;
        }
        return c3711b.f33443b;
    }
}
