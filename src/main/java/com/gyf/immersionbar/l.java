package com.gyf.immersionbar;

import C1.p;
import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f20736a;

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        p pVar = this.f20736a;
        if (pVar != null) {
            getResources().getConfiguration();
            pVar.a();
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p pVar = this.f20736a;
        if (pVar != null) {
            pVar.c();
        }
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        p pVar = this.f20736a;
        if (pVar != null) {
            pVar.d();
            this.f20736a = null;
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        p pVar = this.f20736a;
        if (pVar != null) {
            pVar.e();
        }
    }
}
