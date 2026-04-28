package com.example.shortsky.modules.rewards;

import P3.c;
import P3.e;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import b4.AbstractC0912k2;
import com.formal.shortsky.R;
import d4.C3303a;
import kotlin.Metadata;
import y4.s;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/rewards/RewardActivity;", "LP3/c;", "Lb4/k2;", "<init>", "()V", "I4/d", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RewardActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19367d = 0;

    @Override // P3.c
    public final void i() {
        c.q(this, ((AbstractC0912k2) j()).f11385s, 1);
        ((AbstractC0912k2) j()).f11385s.setOnTitleBarListener(new C3303a(this, 29));
        Bundle extras = getIntent().getExtras();
        boolean z3 = extras != null ? extras.getBoolean("ARG_PARAM_SCROLL_BOTTOM", false) : false;
        s.f39377P = true;
        s sVar = new s();
        Bundle bundle = new Bundle();
        bundle.putBoolean("ARG_PARAM_SCROLL_BOTTOM", z3);
        sVar.setArguments(bundle);
        AbstractC0766i0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C0749a c0749a = new C0749a(supportFragmentManager);
        c0749a.c(R.id.fl, sVar, null, 1);
        c0749a.g();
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
        return R.layout.reward_activity;
    }

    @Override // P3.c
    public final void n() {
    }
}
