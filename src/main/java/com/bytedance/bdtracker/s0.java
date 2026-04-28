package com.bytedance.bdtracker;

import com.bytedance.applog.exposure.ViewExposureData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewExposureData f17920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17921b;

    public /* synthetic */ s0(ViewExposureData data, boolean z3, int i7) {
        z3 = (i7 & 2) != 0 ? false : z3;
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.f17920a = data;
        this.f17921b = z3;
    }
}
