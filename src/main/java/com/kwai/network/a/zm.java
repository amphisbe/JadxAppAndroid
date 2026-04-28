package com.kwai.network.a;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public SensorManager f23931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public an f23932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SensorEventListener f23933c = new a();

    public class a implements SensorEventListener {
        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i7) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            an anVar;
            int type = sensorEvent.sensor.getType();
            float[] fArr = sensorEvent.values;
            if (type != zm.this.a() || fArr == null || (anVar = zm.this.f23932b) == null) {
                return;
            }
            anVar.a(type, fArr);
        }
    }

    public abstract int a();
}
