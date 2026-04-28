package com.applovin.impl;

import F0.C0467n;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;
import u5.C4501f;
import w5.C4563a;
import w5.InterfaceC4565c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13376a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13380e;

    public /* synthetic */ C(C1086b0 c1086b0, SensorEventListener sensorEventListener, Sensor sensor, int i7) {
        this.f13378c = c1086b0;
        this.f13379d = sensorEventListener;
        this.f13380e = sensor;
        this.f13377b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13376a) {
            case 0:
                ((C1086b0) this.f13378c).a((SensorEventListener) this.f13379d, (Sensor) this.f13380e, this.f13377b);
                return;
            default:
                o5.i iVar = (o5.i) this.f13379d;
                int i7 = this.f13377b;
                Runnable runnable = (Runnable) this.f13380e;
                C4501f c4501f = (C4501f) this.f13378c;
                InterfaceC4565c interfaceC4565c = c4501f.f37837f;
                try {
                    try {
                        v5.d dVar = c4501f.f37834c;
                        Objects.requireNonNull(dVar);
                        ((v5.h) interfaceC4565c).j(new com.ss.ttvideoengine.strategy.f(dVar, 14));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) c4501f.f37832a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((v5.h) interfaceC4565c).j(new C0467n(c4501f, i7, 2, iVar));
                        } else {
                            c4501f.a(iVar, i7);
                        }
                        break;
                    } catch (C4563a unused) {
                        c4501f.f37835d.a(iVar, i7 + 1, false);
                    }
                    runnable.run();
                    return;
                } catch (Throwable th) {
                    runnable.run();
                    throw th;
                }
        }
    }

    public /* synthetic */ C(C4501f c4501f, o5.i iVar, int i7, Runnable runnable) {
        this.f13378c = c4501f;
        this.f13379d = iVar;
        this.f13377b = i7;
        this.f13380e = runnable;
    }
}
