package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: renamed from: com.applovin.impl.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1086b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SensorManager f13665a = (SensorManager) com.applovin.impl.sdk.k.o().getSystemService("sensor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f13666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13667c;

    public C1086b0(com.applovin.impl.sdk.k kVar) {
        boolean zBooleanValue = ((Boolean) kVar.a(l4.f14427Y)).booleanValue();
        this.f13667c = zBooleanValue;
        if (zBooleanValue) {
            HandlerThread handlerThread = new HandlerThread("AppLovinSdk:background_sensor_manager");
            handlerThread.start();
            this.f13666b = new Handler(handlerThread.getLooper());
        }
    }

    public Sensor a(int i7) {
        return this.f13665a.getDefaultSensor(i7);
    }

    public void b(SensorEventListener sensorEventListener, Sensor sensor, int i7) {
        if (this.f13667c) {
            this.f13666b.post(new C(this, sensorEventListener, sensor, i7));
        } else {
            this.f13665a.registerListener(sensorEventListener, sensor, i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener, Sensor sensor, int i7) {
        this.f13665a.registerListener(sensorEventListener, sensor, i7, this.f13666b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener) {
        this.f13665a.unregisterListener(sensorEventListener);
    }

    public void b(SensorEventListener sensorEventListener) {
        if (this.f13667c) {
            this.f13666b.post(new E(4, this, sensorEventListener));
        } else {
            this.f13665a.unregisterListener(sensorEventListener);
        }
    }
}
