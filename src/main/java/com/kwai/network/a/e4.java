package com.kwai.network.a;

import h8.EnumC3630a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class e4 extends Lambda implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f4 f21986a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(f4 f4Var) {
        super(1);
        this.f21986a = f4Var;
    }

    @Override // W9.l
    public Object invoke(Object obj) throws JSONException {
        EnumC3630a it = (EnumC3630a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        g4.f22139a.b(this.f21986a.f22056a, "reward request failed code = " + it.f32819a + " msg = " + it.f32820b);
        i4.f22338a.a(this.f21986a.f22056a, (Long) 0L, false, false, it.f32820b);
        f4 f4Var = this.f21986a;
        f4Var.f22058c.f35035a.onAdLoadFailed(f4Var.f22056a, it);
        return J9.A.f4453a;
    }
}
