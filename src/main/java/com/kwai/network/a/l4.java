package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import l8.C3852b;
import m8.InterfaceC3925a;

/* JADX INFO: loaded from: classes3.dex */
public final class l4 implements q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b5 f22579a;

    public l4(b5 b5Var) {
        this.f22579a = b5Var;
    }

    @Override // com.kwai.network.a.q4
    public boolean a() {
        b5 b5Var = this.f22579a;
        if (b5Var != null) {
            return b5Var.f21772a;
        }
        return false;
    }

    @Override // com.kwai.network.a.q4
    public boolean b() {
        return this.f22579a != null;
    }

    @Override // com.kwai.network.a.q4
    public long c() {
        KNAdInfo kNAdInfo;
        b5 b5Var = this.f22579a;
        if (b5Var == null || (kNAdInfo = b5Var.f21775d) == null) {
            return 0L;
        }
        return kNAdInfo.creativeId;
    }

    @Override // com.kwai.network.a.q4
    public String d() {
        b5 b5Var = this.f22579a;
        if (b5Var != null) {
            return b5Var.f21773b;
        }
        return null;
    }

    @Override // com.kwai.network.a.q4
    public InterfaceC3925a f() {
        C3852b c3852b;
        b5 b5Var = this.f22579a;
        if (b5Var == null || (c3852b = b5Var.f21776e) == null) {
            return null;
        }
        return c3852b.f34161b;
    }

    @Override // com.kwai.network.a.q4
    public b3 i() {
        b5 b5Var = this.f22579a;
        if (b5Var != null) {
            return (b3) b5Var.f21774c.getValue();
        }
        return null;
    }

    @Override // com.kwai.network.a.q4
    public KNAdInfo j() {
        b5 b5Var = this.f22579a;
        if (b5Var != null) {
            return b5Var.f21775d;
        }
        return null;
    }
}
