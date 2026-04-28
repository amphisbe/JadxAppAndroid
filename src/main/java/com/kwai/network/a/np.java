package com.kwai.network.a;

import android.os.Bundle;
import com.kwai.network.a.pp;
import com.kwai.network.framework.adCommon.interf.AbsCommonFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class np<PRESENTER extends pp> extends AbsCommonFragment implements mp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PRESENTER f22870a;

    public abstract PRESENTER b();

    public final PRESENTER c() {
        PRESENTER presenter = this.f22870a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        return presenter;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PRESENTER presenter = (PRESENTER) b();
        this.f22870a = presenter;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PRESENTER presenter = this.f22870a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        PRESENTER presenter = this.f22870a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        PRESENTER presenter = this.f22870a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        PRESENTER presenter = this.f22870a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        PRESENTER presenter = this.f22870a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.b();
    }
}
