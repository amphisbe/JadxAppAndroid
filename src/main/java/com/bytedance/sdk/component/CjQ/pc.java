package com.bytedance.sdk.component.CjQ;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.GEA;
import com.mbridge.msdk.video.bt.component.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import m.AbstractC3879d;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private static AtomicInteger JXf = new AtomicInteger(0);
    public static final String[] ZAy = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
    public static final String[] ed = {"tt_pangle", "bd_tracker"};

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static int f18118pc = 0;
    private static int ys = 0;

    public static class ZAy {
        public String JXf;
        public int ZAy;
        public String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public String f18119pc;

        public ZAy(String str, int i7, String str2, String str3) {
            this.JXf = str;
            this.ZAy = i7;
            this.f18119pc = str2;
            this.ed = str3;
        }

        public void ZAy(int i7) {
            this.ZAy = i7;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ThreadModel{times=");
            sb2.append(this.ZAy);
            sb2.append(", name='");
            sb2.append(this.ed);
            sb2.append("', lastStackStack='");
            return e.i(sb2, this.JXf, "'}");
        }

        public int ZAy() {
            return this.ZAy;
        }
    }

    public static void ZAy() {
        try {
            ed();
        } catch (Throwable unused) {
        }
    }

    private static void ed() {
        int i7;
        String str;
        JXf jXfJEb = HFI.JEb();
        if (jXfJEb == null) {
            return;
        }
        int i9 = 1;
        int iAddAndGet = JXf.addAndGet(1);
        int i10 = HFI.JXf;
        if (i10 < 0 || iAddAndGet % i10 != 0 || Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        HashMap map = new HashMap();
        if (allStackTraces == null) {
            return;
        }
        boolean zZAy = GEA.ZAy();
        int size = allStackTraces.size();
        if (size > ys) {
            ys = size;
        }
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            i12 += i9;
            Thread key = next.getKey();
            StackTraceElement[] value = next.getValue();
            StringBuilder sb2 = new StringBuilder("\n");
            if (zZAy) {
                sb2.append("Thread Name is : " + key.getName());
                sb2.append("\n");
            }
            int length = value.length;
            String str2 = null;
            int i13 = 0;
            while (i13 < length) {
                String string = value[i13].toString();
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                if (zZAy) {
                    sb2.append(string + "\n");
                }
                if (TextUtils.isEmpty(str2)) {
                    if (ZAy(string, ZAy)) {
                        str = string;
                    } else {
                        str = string;
                        if (ZAy(key.getName(), ed)) {
                        }
                    }
                    i11++;
                    str2 = str;
                }
                i13++;
                it = it2;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it;
            if (zZAy) {
                if (TextUtils.isEmpty(str2)) {
                    i7 = 1;
                } else {
                    StringBuilder sbC = AbstractC4428f.c(str2, "&");
                    sbC.append(key.getName());
                    String string2 = sbC.toString();
                    ZAy zAy = (ZAy) map.get(string2);
                    if (zAy != null) {
                        i7 = 1;
                        zAy.ZAy(zAy.ZAy() + 1);
                    } else {
                        i7 = 1;
                        zAy = new ZAy(string2, 1, sb2.toString(), key.getName());
                    }
                    map.put(string2, zAy);
                }
                if (!TextUtils.isEmpty(sb2.toString())) {
                    Log.e("PoolTaskStatistics", "Thread index = " + i12 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    Log.w("PoolTaskStatistics", sb2.toString());
                }
            } else {
                i7 = 1;
            }
            i9 = i7;
            it = it3;
        }
        if (i11 > f18118pc) {
            f18118pc = i11;
        }
        if (zZAy) {
            StringBuilder sbQ = AbstractC3879d.q(i11, "SDK current threads=", ", SDK Max threads=");
            e.v(sbQ, f18118pc, ", Application threads = ", size, ", Application max threads = ");
            sbQ.append(ys);
            Log.e("PoolTaskStatistics", sbQ.toString());
            Iterator it4 = map.entrySet().iterator();
            while (it4.hasNext()) {
                Log.i("PoolTaskStatistics", ((ZAy) ((Map.Entry) it4.next()).getValue()).toString());
            }
        }
        jXfJEb.ZAy(new com.bytedance.sdk.component.CjQ.ed.ZAy(i11, f18118pc, size, ys));
    }

    private static boolean ZAy(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
