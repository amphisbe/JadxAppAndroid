package com.kwai.network.framework.adCommon.activity;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.fragment.app.N;
import com.formal.shortsky.R;
import com.kwai.network.a.gc;
import com.kwai.network.framework.adCommon.interf.AbsCommonFragment;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/kwai/network/framework/adCommon/activity/AllianceEmptyShellActivity;", "Landroidx/fragment/app/N;", "<init>", "()V", "Lcom/kwai/network/framework/adCommon/interf/AbsCommonFragment;", "contentFragment", "Lcom/kwai/network/framework/adCommon/interf/AbsCommonFragment;", "Companion", "adCommon_release"}, k = 1, mv = {1, 4, 1})
public final class AllianceEmptyShellActivity extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class f23943b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbsCommonFragment f23944a;

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public final void onBackPressed() {
        gc.a("EmptyShellActivity", "onBackPressed");
        AbsCommonFragment absCommonFragment = this.f23944a;
        if (absCommonFragment == null || !absCommonFragment.a()) {
            gc.a("EmptyShellActivity", "super.onBackPressed()");
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, InstantiationException {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
        } catch (Throwable unused) {
        }
        try {
            getWindow().setStatusBarColor(0);
            getWindow().getDecorView().setSystemUiVisibility(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        setContentView(R.layout.kwai_network_activity_empty_shell);
        Class cls = f23943b;
        if (cls != null) {
            Object objNewInstance = cls.newInstance();
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.kwai.network.framework.adCommon.interf.AbsCommonFragment");
            }
            this.f23944a = (AbsCommonFragment) objNewInstance;
            gc.a("EmptyShellActivity", "onCreate" + this.f23944a);
            AbsCommonFragment absCommonFragment = this.f23944a;
            if (absCommonFragment != null) {
                AbstractC0766i0 supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                C0749a c0749a = new C0749a(supportFragmentManager);
                c0749a.c(R.id.kwai_network_fl_content, absCommonFragment, "EmptyShellActivity", 1);
                c0749a.h(true, true);
            }
        }
    }
}
