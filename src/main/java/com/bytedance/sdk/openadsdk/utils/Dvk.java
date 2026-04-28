package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.CjQ.JXf.HFI;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Dvk {
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI CjQ;
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI HFI;
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI JEb;
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI JXf;
    private static volatile ThreadPoolExecutor ZAy;
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI cMH;
    private static volatile boolean ed;
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI f18682pc;
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI qQ;
    private static volatile com.bytedance.sdk.component.CjQ.JXf.HFI ys;

    static {
        com.bytedance.sdk.component.CjQ.JXf.JXf.ZAy(new com.bytedance.sdk.component.CjQ.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.1
            @Override // com.bytedance.sdk.component.CjQ.JXf.ZAy
            public void ZAy(com.bytedance.sdk.component.CjQ.JXf.HFI hfi, com.bytedance.sdk.component.CjQ.JXf.ed edVar) {
                edVar.ed();
                new RuntimeException();
            }
        });
        ZAy = null;
        ed = false;
    }

    public static ExecutorService CjQ() {
        return QgL() ? YF() : com.bytedance.sdk.component.CjQ.HFI.JXf();
    }

    private static com.bytedance.sdk.component.CjQ.JXf.HFI GEA() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = f18682pc;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(f18682pc)) {
                    try {
                        f18682pc = ZAy("log", f18682pc);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = f18682pc;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    public static boolean HFI() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static com.bytedance.sdk.component.CjQ.JXf.HFI JEb() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = HFI;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(HFI)) {
                    try {
                        HFI = ZAy("cache", HFI);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = HFI;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    public static ExecutorService JXf() {
        return QgL() ? blP() : com.bytedance.sdk.component.CjQ.HFI.JXf();
    }

    private static com.bytedance.sdk.component.CjQ.JXf.HFI NJ() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = ys;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(ys)) {
                    try {
                        ys = ZAy("aidl", ys);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = ys;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    public static boolean QgL() {
        if (com.bytedance.sdk.openadsdk.core.settings.TH.Ey()) {
            return com.bytedance.sdk.openadsdk.core.settings.TH.JA().jPh();
        }
        return true;
    }

    private static ThreadPoolExecutor TH() {
        int iRe;
        if (ZAy == null) {
            synchronized (Dvk.class) {
                try {
                    if (ZAy == null) {
                        if (com.bytedance.sdk.openadsdk.core.settings.TH.Ey()) {
                            iRe = com.bytedance.sdk.openadsdk.core.settings.TH.JA().Re();
                            ed = true;
                        } else {
                            iRe = 4;
                        }
                        ZAy = new ThreadPoolExecutor(iRe, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    private static com.bytedance.sdk.component.CjQ.JXf.HFI YF() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = qQ;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(qQ)) {
                    try {
                        qQ = ZAy("io", qQ);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = qQ;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    public static ScheduledExecutorService ZAy() {
        return com.bytedance.sdk.component.CjQ.HFI.HFI();
    }

    private static com.bytedance.sdk.component.CjQ.JXf.HFI blP() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = par;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(par)) {
                    try {
                        par = ZAy("imgdisk", par);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = par;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    private static ThreadPoolExecutor bzE() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = JXf;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(JXf)) {
                    try {
                        JXf = ZAy("ad", JXf);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = JXf;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    public static com.bytedance.sdk.component.CjQ.JXf.HFI cMH() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = JEb;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(JEb)) {
                    try {
                        JEb = ZAy("express", JEb);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = JEb;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    public static ExecutorService ed() {
        return QgL() ? uLe() : com.bytedance.sdk.component.CjQ.HFI.cMH();
    }

    public static com.bytedance.sdk.component.CjQ.JXf.HFI par() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = cMH;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(cMH)) {
                    try {
                        cMH = ZAy("net", cMH);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = cMH;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    public static ExecutorService pc() {
        return QgL() ? GEA() : com.bytedance.sdk.component.CjQ.HFI.pc();
    }

    public static boolean qQ() {
        String str = QgL() ? "pag_log" : "csj_log";
        String name = Thread.currentThread().getName();
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith(str);
    }

    private static com.bytedance.sdk.component.CjQ.JXf.HFI uLe() {
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi;
        com.bytedance.sdk.component.CjQ.JXf.HFI hfi2 = CjQ;
        if (!ZAy(hfi2)) {
            return hfi2;
        }
        synchronized (Dvk.class) {
            try {
                if (ZAy(CjQ)) {
                    try {
                        CjQ = ZAy("image", CjQ);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                hfi = CjQ;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hfi;
    }

    public static ExecutorService ys() {
        return QgL() ? JEb() : com.bytedance.sdk.component.CjQ.HFI.ed();
    }

    public static void ZAy(Runnable runnable) {
        if (runnable == null || ms.ZAy) {
            return;
        }
        if (HFI()) {
            runnable.run();
        } else {
            com.bytedance.sdk.openadsdk.core.bzE.JXf().post(runnable);
        }
    }

    public static void JXf(final com.bytedance.sdk.component.CjQ.CjQ cjQ) {
        if (cjQ == null || ms.ZAy) {
            return;
        }
        if (QgL()) {
            GEA().execute(new com.bytedance.sdk.component.CjQ.JXf.ed(cjQ.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.5
                @Override // java.lang.Runnable
                public void run() {
                    cjQ.run();
                }
            });
        } else {
            com.bytedance.sdk.component.CjQ.HFI.JXf(cjQ);
        }
    }

    public static void ed(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.bzE.JXf().removeCallbacks(runnable);
    }

    public static void pc(final com.bytedance.sdk.component.CjQ.CjQ cjQ) {
        if (cjQ == null || ms.ZAy) {
            return;
        }
        if (QgL()) {
            bzE().execute(new com.bytedance.sdk.component.CjQ.JXf.ed(cjQ.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.7
                @Override // java.lang.Runnable
                public void run() {
                    cjQ.run();
                }
            });
        } else {
            com.bytedance.sdk.component.CjQ.HFI.ys(cjQ);
        }
    }

    public static void ys(final com.bytedance.sdk.component.CjQ.CjQ cjQ) {
        if (ms.ZAy) {
            return;
        }
        if (QgL()) {
            bzE().execute(new com.bytedance.sdk.component.CjQ.JXf.ed(cjQ.getName(), cjQ) { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.9
                @Override // java.lang.Runnable
                public void run() {
                    cjQ.run();
                }
            });
            return;
        }
        ThreadPoolExecutor threadPoolExecutorTH = TH();
        threadPoolExecutorTH.execute(cjQ);
        if (ed || !com.bytedance.sdk.openadsdk.core.settings.TH.Ey()) {
            return;
        }
        ed = true;
        threadPoolExecutorTH.setCorePoolSize(com.bytedance.sdk.openadsdk.core.settings.TH.JA().Re());
    }

    public static void ed(final com.bytedance.sdk.component.CjQ.CjQ cjQ) {
        if (ms.ZAy) {
            return;
        }
        if (QgL()) {
            YF().execute(new com.bytedance.sdk.component.CjQ.JXf.ed(cjQ.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.3
                @Override // java.lang.Runnable
                public void run() {
                    cjQ.run();
                }
            });
        } else {
            com.bytedance.sdk.component.CjQ.HFI.ed(cjQ);
        }
    }

    public static void ZAy(final com.bytedance.sdk.component.CjQ.CjQ cjQ) {
        if (ms.ZAy) {
            return;
        }
        if (QgL()) {
            JEb().execute(new com.bytedance.sdk.component.CjQ.JXf.ed(cjQ.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.2
                @Override // java.lang.Runnable
                public void run() {
                    cjQ.run();
                }
            });
        } else {
            com.bytedance.sdk.component.CjQ.HFI.ZAy(cjQ);
        }
    }

    public static void JXf(final com.bytedance.sdk.component.CjQ.CjQ cjQ, int i7) {
        if (cjQ == null || ms.ZAy) {
            return;
        }
        if (QgL()) {
            NJ().execute(new com.bytedance.sdk.component.CjQ.JXf.ed(cjQ.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.8
                @Override // java.lang.Runnable
                public void run() {
                    cjQ.run();
                }
            });
        } else {
            com.bytedance.sdk.component.CjQ.HFI.JXf(cjQ, i7);
        }
    }

    public static void ed(final com.bytedance.sdk.component.CjQ.CjQ cjQ, int i7) {
        if (cjQ == null || ms.ZAy) {
            return;
        }
        if (QgL()) {
            com.bytedance.sdk.component.CjQ.JXf.ed edVar = new com.bytedance.sdk.component.CjQ.JXf.ed(cjQ.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.6
                @Override // java.lang.Runnable
                public void run() {
                    cjQ.run();
                }
            };
            edVar.ZAy(i7);
            GEA().execute(edVar);
            return;
        }
        com.bytedance.sdk.component.CjQ.HFI.ed(cjQ, i7);
    }

    public static void ZAy(final com.bytedance.sdk.component.CjQ.CjQ cjQ, int i7) {
        if (cjQ == null || ms.ZAy) {
            return;
        }
        if (QgL()) {
            com.bytedance.sdk.component.CjQ.JXf.ed edVar = new com.bytedance.sdk.component.CjQ.JXf.ed(cjQ.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.Dvk.4
                @Override // java.lang.Runnable
                public void run() {
                    cjQ.run();
                }
            };
            edVar.ZAy(i7);
            YF().execute(edVar);
            return;
        }
        com.bytedance.sdk.component.CjQ.HFI.ZAy(cjQ, 5, i7);
    }

    private static HFI.ZAy ed(String str) {
        HFI.ZAy zAy;
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        zAy = new HFI.ZAy();
        str.getClass();
        switch (str) {
            case "express":
                return zAy.ZAy(str).ZAy(2).ed(4).JXf(0).ZAy(10000L).ZAy(true).ys(-1).pc(10).ed(false);
            case "ad":
                return zAy.ZAy(str).ZAy(4).ed(4).JXf(0).ZAy(20000L).ZAy(true).ys(-1).pc(10).ed(false);
            case "io":
                return zAy.ZAy(str).ZAy(4).ed(10).JXf(0).ZAy(20000L).ZAy(true).ys(-1).pc(10).ed(false);
            case "log":
                return zAy.ZAy(str).ZAy(4).ed(6).JXf(2).ZAy(20000L).ZAy(true).ys(-1).pc(10).ed(false);
            case "net":
                return zAy.ZAy(str).ZAy(10).ed(10).JXf(0).ZAy(10000L).ZAy(true).ys(-1).pc(10).ed(false);
            case "aidl":
                return zAy.ZAy(str).ZAy(2).ed(4).JXf(0).ZAy(10000L).ZAy(true).ys(-1).pc(10).ed(false);
            case "cache":
                return zAy.ZAy(str).ZAy(0).ed(0).JXf(0).ZAy(5000L).ZAy(true).ys(-1).pc(20).ed(false);
            case "image":
                return zAy.ZAy(str).ZAy(3).ed(3).JXf(0).ZAy(20000L).ZAy(true).ys(-1).pc(10).ed(false);
            case "monitor":
                return zAy.ZAy(str).ZAy(2).ed(2).JXf(0).ZAy(10000L).ZAy(true).ys(-1).pc(10).ed(false);
            case "imgdisk":
                return zAy.ZAy(str).ZAy(1).ed(2).JXf(3).ZAy(10000L).ZAy(true).ys(-1).pc(10).ed(false);
            default:
                return zAy.ZAy(str).ZAy(8).ed(16).JXf(2).ZAy(20000L).ZAy(true).ys(-1).pc(10).ed(false);
        }
    }

    public static void ZAy(com.bytedance.sdk.component.CjQ.JXf.ed edVar) {
        par().execute(edVar);
    }

    private static boolean ZAy(com.bytedance.sdk.component.CjQ.JXf.HFI hfi) {
        if (hfi != null) {
            return !hfi.ZAy() && com.bytedance.sdk.openadsdk.core.settings.TH.Ey();
        }
        return true;
    }

    private static com.bytedance.sdk.component.CjQ.JXf.HFI ZAy(String str, com.bytedance.sdk.component.CjQ.JXf.HFI hfi) {
        HFI.ZAy ZAy2 = ZAy(str);
        if (hfi == null) {
            return ZAy2.ZAy();
        }
        hfi.ZAy(ZAy2);
        return hfi;
    }

    private static HFI.ZAy ZAy(String str) {
        HFI.ZAy zAyEd = ed(str);
        try {
            if (com.bytedance.sdk.openadsdk.core.settings.TH.Ey()) {
                zAyEd.ed(true);
                JSONObject jSONObjectIgG = com.bytedance.sdk.openadsdk.core.settings.TH.JA().igG();
                JSONObject jSONObjectOptJSONObject = jSONObjectIgG != null ? jSONObjectIgG.optJSONObject(str) : null;
                if (jSONObjectOptJSONObject != null) {
                    zAyEd.ed(true);
                    if (jSONObjectOptJSONObject.has("coreSize")) {
                        zAyEd.ZAy(jSONObjectOptJSONObject.optInt("coreSize"));
                    }
                    if (jSONObjectOptJSONObject.has("maxSize")) {
                        zAyEd.ed(jSONObjectOptJSONObject.optInt("maxSize"));
                    }
                    if (jSONObjectOptJSONObject.has("createSize")) {
                        zAyEd.JXf(jSONObjectOptJSONObject.optInt("createSize"));
                    }
                    if (jSONObjectOptJSONObject.has("keepAlive")) {
                        zAyEd.ZAy(jSONObjectOptJSONObject.optInt("keepAlive"));
                    }
                    if (jSONObjectOptJSONObject.has("allowCoreTimeOut")) {
                        zAyEd.ZAy(jSONObjectOptJSONObject.optBoolean("allowCoreTimeOut"));
                    }
                    if (jSONObjectOptJSONObject.has("reportLogThreshold")) {
                        jSONObjectOptJSONObject.optInt("reportLogThreshold");
                    }
                    if (jSONObjectOptJSONObject.has("logTaskCount")) {
                        jSONObjectOptJSONObject.optInt("logTaskCount");
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return zAyEd;
    }
}
