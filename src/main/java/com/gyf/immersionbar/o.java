package com.gyf.immersionbar;

import C1.p;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends Fragment {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public p f20744E;

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        p pVar = this.f20744E;
        if (pVar != null) {
            getResources().getConfiguration();
            pVar.a();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p pVar = this.f20744E;
        if (pVar != null) {
            pVar.c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        p pVar = this.f20744E;
        if (pVar != null) {
            pVar.d();
            this.f20744E = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        p pVar = this.f20744E;
        if (pVar != null) {
            pVar.e();
        }
    }
}
