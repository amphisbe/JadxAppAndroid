package com.applovin.impl;

import androidx.arch.core.util.Function;
import com.applovin.impl.C1114p0;
import com.applovin.impl.g4;
import com.applovin.impl.h3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements Function, g4.b, h3.a, C1114p0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13395b;

    public /* synthetic */ F(Object obj, int i7) {
        this.f13394a = i7;
        this.f13395b = obj;
    }

    @Override // com.applovin.impl.h3.a
    public Object a(Object obj) {
        return j3.a((Long) this.f13395b, (Long) obj);
    }

    @Override // androidx.arch.core.util.Function
    public Object apply(Object obj) {
        switch (this.f13394a) {
            case 0:
                return ((b7) this.f13395b).t((v4) obj);
            default:
                return ((q2) this.f13395b).c((v4) obj);
        }
    }

    @Override // com.applovin.impl.C1114p0.c
    public void a(C1114p0.b bVar) {
        ((C1114p0) this.f13395b).a(bVar);
    }

    @Override // com.applovin.impl.g4.b
    public void a(boolean z3, Object obj, Object obj2) {
        switch (this.f13394a) {
            case 1:
                g4.a((g4.a) this.f13395b, z3, obj, obj2);
                break;
            default:
                g4.a((Runnable) this.f13395b, z3, obj, obj2);
                break;
        }
    }
}
