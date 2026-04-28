package com.kwai.network.a;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b4 implements pn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w3 f21771a;

    public b4(w3 w3Var) {
        this.f21771a = w3Var;
    }

    @Override // com.kwai.network.a.pn
    public al a() {
        return new h5();
    }

    @Override // com.kwai.network.a.pn
    public zk b() {
        return new c4(this.f21771a);
    }

    @Override // com.kwai.network.a.pn
    public bl c() {
        return new i5();
    }

    @Override // com.kwai.network.a.pn
    public cl a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new j5(context);
    }
}
