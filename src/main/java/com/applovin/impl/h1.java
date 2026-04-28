package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class h1 implements SensorEventListener, AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1086b0 f14051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Sensor f14052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f14053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f14054e;

    public interface a {
        void a();

        void b();
    }

    public h1(com.applovin.impl.sdk.k kVar, a aVar) {
        this.f14050a = kVar;
        C1086b0 c1086b0 = new C1086b0(kVar);
        this.f14051b = c1086b0;
        this.f14052c = c1086b0.a(1);
        this.f14053d = aVar;
    }

    public void a() {
        if (Boolean.parseBoolean(this.f14050a.n0().getExtraParameters().get("disable_sensor_data_collection"))) {
            return;
        }
        this.f14051b.b(this);
        this.f14051b.b(this, this.f14052c, (int) TimeUnit.MILLISECONDS.toMicros(50L));
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    public void b() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f14051b.b(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i7) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f14051b.b(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            a();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float fMax = Math.max(Math.min(sensorEvent.values[2] / 9.81f, 1.0f), -1.0f);
            float f5 = this.f14054e;
            float f10 = (fMax * 0.5f) + (f5 * 0.5f);
            this.f14054e = f10;
            if (f5 < 0.8f && f10 > 0.8f) {
                this.f14053d.a();
            } else {
                if (f5 <= -0.8f || f10 >= -0.8f) {
                    return;
                }
                this.f14053d.b();
            }
        }
    }
}
