package com.facebook.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceConnectionC2995b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f19672a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingDeque f19673b = new LinkedBlockingDeque();

    public final IBinder a() throws InterruptedException {
        if (this.f19672a.compareAndSet(true, true)) {
            throw new IllegalStateException("Binder already consumed");
        }
        Object objTake = this.f19673b.take();
        Intrinsics.checkNotNullExpressionValue(objTake, "queue.take()");
        return (IBinder) objTake;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder != null) {
            try {
                this.f19673b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
