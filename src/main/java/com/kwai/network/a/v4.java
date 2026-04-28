package com.kwai.network.a;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class v4 implements pn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q4 f23466a;

    public v4(q4 q4Var) {
        this.f23466a = q4Var;
    }

    @Override // com.kwai.network.a.pn
    public al a() {
        return new h5();
    }

    @Override // com.kwai.network.a.pn
    public zk b() {
        return new w4(this.f23466a);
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
