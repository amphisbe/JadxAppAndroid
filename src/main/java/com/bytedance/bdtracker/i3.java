package com.bytedance.bdtracker;

import com.bytedance.applog.oneid.IDBindCallback;
import com.bytedance.applog.oneid.IDBindResult;

/* JADX INFO: loaded from: classes.dex */
public final class i3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IDBindCallback f17611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IDBindResult f17612b;

    public i3(IDBindCallback iDBindCallback, IDBindResult iDBindResult) {
        this.f17611a = iDBindCallback;
        this.f17612b = iDBindResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17611a.onSuccess(this.f17612b);
    }
}
