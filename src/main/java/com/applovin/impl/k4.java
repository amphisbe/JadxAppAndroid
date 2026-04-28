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
public class k4 implements SensorEventListener, AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f14220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1086b0 f14221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Sensor f14222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Sensor f14223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f14225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f14226h;

    public k4(com.applovin.impl.sdk.k kVar) {
        this.f14224f = kVar;
        C1086b0 c1086b0 = new C1086b0(kVar);
        this.f14221c = c1086b0;
        this.f14222d = c1086b0.a(9);
        this.f14223e = c1086b0.a(4);
        this.f14219a = ((Integer) kVar.a(l4.f14424X3)).intValue();
        this.f14220b = ((Float) kVar.a(l4.f14417W3)).floatValue();
    }

    private void a(Sensor sensor) {
        try {
            this.f14221c.b(this, sensor, (int) TimeUnit.MILLISECONDS.toMicros(this.f14219a));
        } catch (Throwable th) {
            this.f14224f.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14224f.O().a("SensorDataManager", "Unable to register sensor listener", th);
            }
        }
    }

    public float b() {
        return this.f14226h;
    }

    public void c() {
        if (Boolean.parseBoolean(this.f14224f.n0().getExtraParameters().get("disable_sensor_data_collection"))) {
            return;
        }
        this.f14221c.b(this);
        if (((Boolean) this.f14224f.o0().a(l4.f14403U3)).booleanValue()) {
            a(this.f14222d);
        }
        if (((Boolean) this.f14224f.o0().a(l4.f14410V3)).booleanValue()) {
            a(this.f14223e);
        }
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i7) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f14221c.b(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            c();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 9) {
            this.f14225g = sensorEvent.values;
            return;
        }
        if (sensorEvent.sensor.getType() == 4) {
            float f5 = this.f14226h * this.f14220b;
            this.f14226h = f5;
            this.f14226h = Math.abs(sensorEvent.values[2]) + Math.abs(sensorEvent.values[1]) + Math.abs(sensorEvent.values[0]) + f5;
        }
    }

    public float a() {
        if (this.f14225g == null) {
            return 0.0f;
        }
        return (float) Math.toDegrees(Math.acos(r0[2] / 9.81f));
    }
}
