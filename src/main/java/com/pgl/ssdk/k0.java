package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class k0 implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f30659a = {999999.0f, 999999.0f, 999999.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f30660b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile k0 f30661c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f30667i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Sensor f30662d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Sensor f30663e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Sensor f30664f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f30665g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f30666h = false;
    private AtomicReference<a> j = new AtomicReference<>();
    private long k = 999999;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f30668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f30669b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f30670c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f30671d = null;

        public a(long j) {
            this.f30668a = j;
        }
    }

    private k0(Context context) {
        this.f30667i = context;
    }

    public static k0 a(Context context) {
        if (f30661c == null) {
            synchronized (k0.class) {
                try {
                    if (f30661c == null) {
                        f30661c = new k0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f30660b) {
            f30661c.c();
        }
        return f30661c;
    }

    private void c() {
        if (this.f30666h) {
            return;
        }
        try {
            SensorManager sensorManager = (SensorManager) this.f30667i.getApplicationContext().getSystemService("sensor");
            if (sensorManager != null) {
                this.f30662d = sensorManager.getDefaultSensor(1);
                this.f30663e = sensorManager.getDefaultSensor(2);
                this.f30664f = sensorManager.getDefaultSensor(4);
            }
        } catch (Exception unused) {
        }
        this.f30666h = true;
    }

    private void e() {
        this.k = -1L;
        this.f30665g = false;
        try {
            SensorManager sensorManager = (SensorManager) this.f30667i.getApplicationContext().getSystemService("sensor");
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
        } catch (Exception unused) {
        }
    }

    public Object[] b() {
        Object[] objArr = new Object[6];
        a aVar = this.j.get();
        if (!f30660b || aVar == null) {
            a(objArr);
            return objArr;
        }
        int i7 = 0;
        do {
            if ((this.f30662d == null || aVar.f30669b != null) && ((this.f30663e == null || aVar.f30670c != null) && (this.f30664f == null || aVar.f30671d != null))) {
                break;
            }
            z0.a(50L);
            i7++;
        } while (i7 <= 20);
        e();
        this.f30665g = false;
        a(objArr, aVar);
        this.j.set(null);
        return objArr;
    }

    public boolean d() {
        if (this.f30662d != null) {
            try {
                SensorManager sensorManager = (SensorManager) this.f30667i.getApplicationContext().getSystemService("sensor");
                if (sensorManager != null) {
                    boolean zRegisterListener = sensorManager.registerListener(this, this.f30662d, 1);
                    Sensor sensor = this.f30663e;
                    if (sensor != null) {
                        sensorManager.registerListener(this, sensor, 1);
                    }
                    Sensor sensor2 = this.f30664f;
                    if (sensor2 != null) {
                        sensorManager.registerListener(this, sensor2, 1);
                    }
                    if (zRegisterListener) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.k = jCurrentTimeMillis;
                        this.j.set(new a(jCurrentTimeMillis));
                        this.f30665g = true;
                    } else {
                        e();
                    }
                }
            } catch (Throwable unused) {
                e();
            }
        }
        return this.f30665g;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i7) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        a aVar = this.j.get();
        if (aVar == null) {
            return;
        }
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            if (aVar.f30669b == null) {
                aVar.f30669b = sensorEvent.values;
            }
        } else if (type == 2) {
            if (aVar.f30670c == null) {
                aVar.f30670c = sensorEvent.values;
            }
        } else if (type == 4 && aVar.f30671d == null) {
            aVar.f30671d = sensorEvent.values;
        }
    }

    private static void a(Object[] objArr) {
        Float fValueOf = Float.valueOf(999999.0f);
        objArr[0] = fValueOf;
        objArr[1] = fValueOf;
        objArr[2] = fValueOf;
        objArr[3] = 999999L;
        float[] fArr = f30659a;
        objArr[4] = fArr;
        objArr[5] = fArr;
    }

    private static void a(Object[] objArr, a aVar) {
        float[] fArrA;
        float[] fArr = aVar.f30669b;
        if (fArr != null) {
            float[] fArr2 = aVar.f30670c;
            if (fArr2 != null) {
                fArrA = a(objArr, fArr, fArr2);
            } else {
                fArrA = a(objArr, fArr);
            }
            objArr[0] = Float.valueOf(fArrA[0]);
            objArr[1] = Float.valueOf(fArrA[1]);
            objArr[2] = Float.valueOf(fArrA[2]);
            objArr[4] = aVar.f30669b;
        } else {
            objArr[0] = Float.valueOf(999999.0f);
            objArr[1] = Float.valueOf(999999.0f);
            objArr[2] = Float.valueOf(999999.0f);
            objArr[4] = f30659a;
        }
        objArr[3] = Long.valueOf(aVar.f30668a);
        float[] fArr3 = aVar.f30671d;
        if (fArr3 != null) {
            objArr[5] = fArr3;
        } else {
            objArr[5] = f30659a;
        }
    }

    private static float[] a(Object[] objArr, float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        SensorManager.getRotationMatrix(fArr3, new float[9], fArr, fArr2);
        SensorManager.getOrientation(fArr3, new float[3]);
        return new float[]{(((float) Math.toDegrees(r2[0])) + 360.0f) % 360.0f, (((float) Math.toDegrees(r2[1])) + 360.0f) % 360.0f, (((float) Math.toDegrees(r2[2])) + 360.0f) % 360.0f};
    }

    private static float[] a(Object[] objArr, float[] fArr) {
        float f5 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        float fSqrt = 1.0f / ((float) Math.sqrt((f11 * f11) + ((f10 * f10) + (f5 * f5))));
        return new float[]{999999.0f, (((float) Math.toDegrees((float) Math.asin(-(f10 * fSqrt)))) + 360.0f) % 360.0f, (((float) Math.toDegrees((float) Math.atan2(-(f5 * fSqrt), f11 * fSqrt))) + 360.0f) % 360.0f};
    }

    public void a() {
        if (!f30660b || this.f30665g) {
            return;
        }
        d();
    }
}
