package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class VN {
    private static final Interpolator ZAy = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> ed;

    private static SparseArray<WeakReference<Interpolator>> ZAy() {
        if (ed == null) {
            ed = new SparseArray<>();
        }
        return ed;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0099, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0031, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static <T> com.bytedance.adsdk.ed.qQ.ZAy<T> ed(com.bytedance.adsdk.ed.qQ r26, android.util.JsonReader r27, float r28, com.bytedance.adsdk.ed.ys.bE<T> r29) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 786
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ys.VN.ed(com.bytedance.adsdk.ed.qQ, android.util.JsonReader, float, com.bytedance.adsdk.ed.ys.bE):com.bytedance.adsdk.ed.qQ.ZAy");
    }

    private static WeakReference<Interpolator> ZAy(int i7) {
        WeakReference<Interpolator> weakReference;
        synchronized (VN.class) {
            weakReference = ZAy().get(i7);
        }
        return weakReference;
    }

    private static void ZAy(int i7, WeakReference<Interpolator> weakReference) {
        synchronized (VN.class) {
            ed.put(i7, weakReference);
        }
    }

    public static <T> com.bytedance.adsdk.ed.qQ.ZAy<T> ZAy(JsonReader jsonReader, com.bytedance.adsdk.ed.qQ qQVar, float f5, bE<T> bEVar, boolean z3, boolean z7) throws IOException {
        if (z3 && z7) {
            return ed(qQVar, jsonReader, f5, bEVar);
        }
        if (z3) {
            return ZAy(qQVar, jsonReader, f5, bEVar);
        }
        return ZAy(jsonReader, f5, bEVar);
    }

    private static <T> com.bytedance.adsdk.ed.qQ.ZAy<T> ZAy(com.bytedance.adsdk.ed.qQ qQVar, JsonReader jsonReader, float f5, bE<T> bEVar) throws IOException {
        Interpolator interpolatorZAy;
        jsonReader.beginObject();
        PointF pointFEd = null;
        T tEd = null;
        T tEd2 = null;
        PointF pointFEd2 = null;
        PointF pointFEd3 = null;
        float fNextDouble = 0.0f;
        boolean z3 = false;
        PointF pointFEd4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    tEd = bEVar.ed(jsonReader, f5);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z3 = false;
                        break;
                    } else {
                        z3 = true;
                        break;
                    }
                    break;
                case "i":
                    pointFEd4 = blP.ed(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFEd = blP.ed(jsonReader, 1.0f);
                    break;
                case "s":
                    tEd2 = bEVar.ed(jsonReader, f5);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFEd3 = blP.ed(jsonReader, f5);
                    break;
                case "to":
                    pointFEd2 = blP.ed(jsonReader, f5);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z3) {
            if (pointFEd != null && pointFEd4 != null) {
                interpolatorZAy = ZAy(pointFEd, pointFEd4);
            }
            com.bytedance.adsdk.ed.qQ.ZAy<T> zAy = new com.bytedance.adsdk.ed.qQ.ZAy<>(qQVar, tEd2, tEd, interpolatorZAy, fNextDouble, null);
            zAy.CjQ = pointFEd2;
            zAy.JEb = pointFEd3;
            return zAy;
        }
        tEd = tEd2;
        interpolatorZAy = ZAy;
        com.bytedance.adsdk.ed.qQ.ZAy<T> zAy2 = new com.bytedance.adsdk.ed.qQ.ZAy<>(qQVar, tEd2, tEd, interpolatorZAy, fNextDouble, null);
        zAy2.CjQ = pointFEd2;
        zAy2.JEb = pointFEd3;
        return zAy2;
    }

    private static Interpolator ZAy(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.ed.HFI.ys.ed(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.ed.HFI.ys.ed(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.ed.HFI.ys.ed(pointF2.x, -1.0f, 1.0f);
        float fEd = com.bytedance.adsdk.ed.HFI.ys.ed(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fEd;
        int iZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy(pointF.x, pointF.y, pointF2.x, fEd);
        WeakReference<Interpolator> weakReferenceZAy = com.bytedance.adsdk.ed.ys.ZAy() ? null : ZAy(iZAy);
        Interpolator interpolator = weakReferenceZAy != null ? weakReferenceZAy.get() : null;
        if (weakReferenceZAy == null || interpolator == null) {
            try {
                linearInterpolator = com.bytedance.adsdk.ed.uLe.ZAy(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e2) {
                if ("The Path cannot loop back on itself.".equals(e2.getMessage())) {
                    linearInterpolator = com.bytedance.adsdk.ed.uLe.ZAy(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!com.bytedance.adsdk.ed.ys.ZAy()) {
                try {
                    ZAy(iZAy, (WeakReference<Interpolator>) new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> com.bytedance.adsdk.ed.qQ.ZAy<T> ZAy(JsonReader jsonReader, float f5, bE<T> bEVar) throws IOException {
        return new com.bytedance.adsdk.ed.qQ.ZAy<>(bEVar.ed(jsonReader, f5));
    }
}
