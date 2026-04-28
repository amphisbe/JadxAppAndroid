package com.lxj.xpopup.core;

import androidx.view.GeneratedAdapter;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.MethodCallsLogger;
import t8.f;

/* JADX INFO: loaded from: classes3.dex */
public class BasePopupView_LifecycleAdapter implements GeneratedAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f24177a;

    public BasePopupView_LifecycleAdapter(f fVar) {
        this.f24177a = fVar;
    }

    @Override // androidx.view.GeneratedAdapter
    public final void callMethods(LifecycleOwner lifecycleOwner, Lifecycle.Event event, boolean z3, MethodCallsLogger methodCallsLogger) {
        boolean z7 = methodCallsLogger != null;
        if (!z3 && event == Lifecycle.Event.ON_DESTROY) {
            if (!z7 || methodCallsLogger.approveCall("onDestroy", 1)) {
                this.f24177a.onDestroy();
            }
        }
    }
}
