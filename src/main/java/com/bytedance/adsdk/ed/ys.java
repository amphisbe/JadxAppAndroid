package com.bytedance.adsdk.ed;

import android.content.Context;
import android.os.Trace;
import com.mbridge.msdk.video.bt.component.e;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private static int CjQ = 0;
    private static long[] HFI = null;
    private static com.bytedance.adsdk.ed.pc.HFI JEb = null;
    private static boolean JXf = true;
    private static volatile com.bytedance.adsdk.ed.pc.qQ QgL = null;
    public static boolean ZAy = false;
    private static com.bytedance.adsdk.ed.pc.ys cMH = null;
    private static boolean ed = false;
    private static volatile com.bytedance.adsdk.ed.pc.CjQ par = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static boolean f17197pc = true;
    private static int qQ;
    private static String[] ys;

    public static void ZAy(String str) {
        if (ed) {
            int i7 = qQ;
            if (i7 == 20) {
                CjQ++;
                return;
            }
            ys[i7] = str;
            HFI[i7] = System.nanoTime();
            Trace.beginSection(str);
            qQ++;
        }
    }

    public static float ed(String str) {
        int i7 = CjQ;
        if (i7 > 0) {
            CjQ = i7 - 1;
            return 0.0f;
        }
        if (!ed) {
            return 0.0f;
        }
        int i9 = qQ - 1;
        qQ = i9;
        if (i9 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (!str.equals(ys[i9])) {
            throw new IllegalStateException(e.i(e.k("Unbalanced trace call ", str, ". Expected "), ys[qQ], "."));
        }
        Trace.endSection();
        return (System.nanoTime() - HFI[qQ]) / 1000000.0f;
    }

    public static com.bytedance.adsdk.ed.pc.CjQ ZAy(Context context) {
        com.bytedance.adsdk.ed.pc.CjQ cjQ;
        com.bytedance.adsdk.ed.pc.CjQ cjQ2 = par;
        if (cjQ2 != null) {
            return cjQ2;
        }
        synchronized (com.bytedance.adsdk.ed.pc.CjQ.class) {
            try {
                cjQ = par;
                if (cjQ == null) {
                    com.bytedance.adsdk.ed.pc.qQ qQVarEd = ed(context);
                    com.bytedance.adsdk.ed.pc.HFI edVar = JEb;
                    if (edVar == null) {
                        edVar = new com.bytedance.adsdk.ed.pc.ed();
                    }
                    cjQ = new com.bytedance.adsdk.ed.pc.CjQ(qQVarEd, edVar);
                    par = cjQ;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cjQ;
    }

    public static boolean ZAy() {
        return f17197pc;
    }

    public static com.bytedance.adsdk.ed.pc.qQ ed(Context context) {
        com.bytedance.adsdk.ed.pc.qQ qQVar;
        if (!JXf) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        com.bytedance.adsdk.ed.pc.qQ qQVar2 = QgL;
        if (qQVar2 != null) {
            return qQVar2;
        }
        synchronized (com.bytedance.adsdk.ed.pc.qQ.class) {
            try {
                qQVar = QgL;
                if (qQVar == null) {
                    com.bytedance.adsdk.ed.pc.ys ysVar = cMH;
                    if (ysVar == null) {
                        ysVar = new com.bytedance.adsdk.ed.pc.ys() { // from class: com.bytedance.adsdk.ed.ys.1
                            @Override // com.bytedance.adsdk.ed.pc.ys
                            public File ZAy() {
                                return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                            }
                        };
                    }
                    qQVar = new com.bytedance.adsdk.ed.pc.qQ(ysVar);
                    QgL = qQVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qQVar;
    }
}
