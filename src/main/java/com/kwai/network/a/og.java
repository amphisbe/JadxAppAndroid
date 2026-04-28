package com.kwai.network.a;

import android.graphics.PointF;
import android.util.JsonReader;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class og {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Interpolator f22944a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static r.l f22945b;

    public static void a(int i7, WeakReference<Interpolator> weakReference) {
        synchronized (og.class) {
            f22945b.c(i7, weakReference);
        }
    }

    @Nullable
    public static WeakReference<Interpolator> a(int i7) {
        WeakReference<Interpolator> weakReference;
        synchronized (og.class) {
            try {
                if (f22945b == null) {
                    f22945b = new r.l();
                }
                weakReference = (WeakReference) f22945b.b(i7, null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return weakReference;
    }

    public static <T> yg<T> a(JsonReader jsonReader, nc ncVar, float f5, tg<T> tgVar, boolean z3) throws IOException {
        Interpolator interpolator;
        if (z3) {
            jsonReader.beginObject();
            PointF pointFA = null;
            PointF pointFA2 = null;
            T tA = null;
            T tA2 = null;
            PointF pointFA3 = null;
            PointF pointFA4 = null;
            float fNextDouble = 0.0f;
            while (true) {
                boolean z7 = false;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "e":
                            tA2 = tgVar.a(jsonReader, f5);
                            break;
                        case "h":
                            if (jsonReader.nextInt() == 1) {
                                z7 = true;
                                break;
                            }
                            break;
                        case "i":
                            pointFA2 = u8.a(jsonReader, f5);
                            break;
                        case "o":
                            pointFA = u8.a(jsonReader, f5);
                            break;
                        case "s":
                            tA = tgVar.a(jsonReader, f5);
                            break;
                        case "t":
                            fNextDouble = (float) jsonReader.nextDouble();
                            break;
                        case "ti":
                            pointFA4 = u8.a(jsonReader, f5);
                            break;
                        case "to":
                            pointFA3 = u8.a(jsonReader, f5);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                if (z7) {
                    interpolator = f22944a;
                    tA2 = tA;
                } else if (pointFA == null || pointFA2 == null) {
                    interpolator = f22944a;
                } else {
                    float f10 = -f5;
                    pointFA.x = Math.max(f10, Math.min(f5, pointFA.x));
                    pointFA.y = Math.max(-100.0f, Math.min(100.0f, pointFA.y));
                    pointFA2.x = Math.max(f10, Math.min(f5, pointFA2.x));
                    float fMax = Math.max(-100.0f, Math.min(100.0f, pointFA2.y));
                    pointFA2.y = fMax;
                    int iA = xg.a(pointFA.x, pointFA.y, pointFA2.x, fMax);
                    WeakReference<Interpolator> weakReferenceA = a(iA);
                    Interpolator interpolator2 = weakReferenceA != null ? weakReferenceA.get() : null;
                    if (weakReferenceA == null || interpolator2 == null) {
                        Interpolator interpolatorB = O.a.b(pointFA.x / f5, pointFA.y / f5, pointFA2.x / f5, pointFA2.y / f5);
                        try {
                            a(iA, new WeakReference(interpolatorB));
                        } catch (ArrayIndexOutOfBoundsException unused) {
                        }
                        interpolator = interpolatorB;
                    } else {
                        interpolator = interpolator2;
                    }
                }
                yg<T> ygVar = new yg<>(ncVar, tA, tA2, interpolator, fNextDouble, null);
                ygVar.f23848i = pointFA3;
                ygVar.j = pointFA4;
                return ygVar;
            }
        }
        return new yg<>(tgVar.a(jsonReader, f5));
    }
}
