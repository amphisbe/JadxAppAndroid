package com.facebook.login;

import android.content.ComponentName;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.login.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3019d extends o.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static o.n f19823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static o.r f19824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f19825d = new ReentrantLock();

    @Override // o.o
    public final void onCustomTabsServiceConnected(ComponentName name, o.h newClient) {
        o.n nVar;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(newClient, "newClient");
        newClient.d();
        f19823b = (o.n) newClient;
        ReentrantLock reentrantLock = f19825d;
        reentrantLock.lock();
        if (f19824c == null && (nVar = f19823b) != null) {
            f19824c = nVar.c(null);
        }
        reentrantLock.unlock();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
    }
}
