package com.bytedance.bdtracker;

import J9.A;
import android.app.Activity;
import com.bytedance.applog.exposure.ViewExposureManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends Lambda implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewExposureManager f17956a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(ViewExposureManager viewExposureManager) {
        super(1);
        this.f17956a = viewExposureManager;
    }

    @Override // W9.l
    public Object invoke(Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkParameterIsNotNull(it, "it");
        ViewExposureManager.access$getTask$p(this.f17956a).f17392b.a();
        return A.f4453a;
    }
}
