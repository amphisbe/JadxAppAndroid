package com.bytedance.sdk.openadsdk.core.qQ;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.settings.HFI;
import com.bytedance.sdk.openadsdk.core.uLe;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static volatile long JXf;
    private static volatile ZAy ZAy;
    private static volatile boolean ed;
    private Handler ys;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Queue<C0137ZAy> f18587pc = new LinkedList();
    private final HFI HFI = uLe.pc();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qQ.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0137ZAy {
        private final long ZAy;
        private final String ed;

        private C0137ZAy(long j, String str) {
            this.ZAy = j;
            this.ed = str;
        }
    }

    private ZAy() {
    }

    private synchronized boolean ed(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNZD = this.HFI.nZD();
        long jVN = this.HFI.VN();
        if (this.f18587pc.size() <= 0 || this.f18587pc.size() < iNZD) {
            this.f18587pc.offer(new C0137ZAy(jCurrentTimeMillis, str));
        } else {
            long jAbs = Math.abs(jCurrentTimeMillis - this.f18587pc.peek().ZAy);
            if (jAbs <= jVN) {
                ed(jVN - jAbs);
                return true;
            }
            this.f18587pc.poll();
            this.f18587pc.offer(new C0137ZAy(jCurrentTimeMillis, str));
        }
        return false;
    }

    public synchronized String JXf() {
        String str;
        try {
            HashMap map = new HashMap();
            for (C0137ZAy c0137ZAy : this.f18587pc) {
                if (map.containsKey(c0137ZAy.ed)) {
                    map.put(c0137ZAy.ed, Integer.valueOf(((Integer) map.get(c0137ZAy.ed)).intValue() + 1));
                } else {
                    map.put(c0137ZAy.ed, 1);
                }
            }
            str = "";
            int i7 = Integer.MIN_VALUE;
            for (String str2 : map.keySet()) {
                int iIntValue = ((Integer) map.get(str2)).intValue();
                if (i7 < iIntValue) {
                    str = str2;
                    i7 = iIntValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    public static ZAy ZAy() {
        if (ZAy == null) {
            synchronized (ZAy.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public synchronized boolean ZAy(String str) {
        try {
            if (ed(str)) {
                ZAy(true);
                ZAy(JXf);
            } else {
                ZAy(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return ed;
    }

    private synchronized void ZAy(long j) {
        try {
            if (this.ys == null) {
                this.ys = new Handler(Looper.getMainLooper());
            }
            this.ys.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qQ.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.ZAy(false);
                }
            }, j);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean ed() {
        return ed;
    }

    private synchronized void ed(long j) {
        JXf = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ZAy(boolean z3) {
        ed = z3;
    }
}
