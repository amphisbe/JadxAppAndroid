package com.example.shortsky.modules.settings;

import P3.c;
import P3.e;
import R1.q;
import b4.C0862a;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/settings/AccountCancelActivity;", "LP3/c;", "Lb4/a;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccountCancelActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19372d = 0;

    @Override // P3.c
    public final void i() {
        C0862a c0862a = (C0862a) j();
        c.q(this, c0862a.f11096s, 1);
        c0862a.f11096s.setOnTitleBarListener(new q(this, 1));
        ShapeTextView cancelBtn = c0862a.f11095r;
        Intrinsics.checkNotNullExpressionValue(cancelBtn, "cancelBtn");
        a.A(cancelBtn, new A4.a(this, 0));
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.account_cancel_activity;
    }
}
