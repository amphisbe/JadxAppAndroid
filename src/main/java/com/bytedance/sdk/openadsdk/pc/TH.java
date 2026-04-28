package com.bytedance.sdk.openadsdk.pc;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class TH {
    private static volatile TH ZAy;
    private Map<String, Object> HFI;
    private final Handler JXf;
    private HandlerThread ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Executor f18647pc = Executors.newCachedThreadPool();
    private ed ys = ed.ZAy();

    public static class ZAy implements Serializable, Runnable {
        public hjQ JXf;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public String f18648pc;
        public Map<String, Object> ys;
        public final AtomicInteger ZAy = new AtomicInteger(0);
        public final AtomicBoolean ed = new AtomicBoolean(false);
        private final long HFI = SystemClock.elapsedRealtime();

        public ZAy(hjQ hjq, String str, Map<String, Object> map) {
            this.JXf = hjq;
            this.f18648pc = str;
            this.ys = map;
        }

        public static ZAy ZAy(hjQ hjq, String str, Map<String, Object> map) {
            return new ZAy(hjq, str, map);
        }

        public void ed() {
            this.ZAy.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.JXf == null || TextUtils.isEmpty(this.f18648pc)) {
                return;
            }
            String str = this.ed.get() ? "dpl_success" : "dpl_failed";
            if (this.ys == null) {
                this.ys = new HashMap();
            }
            hjQ hjq = this.JXf;
            if (hjq != null && hjq.vi() == 0) {
                Map<String, Object> map = this.ys;
                hjQ hjq2 = this.JXf;
                map.put("auto_click", Boolean.valueOf((hjq2 == null || hjq2.bzE()) ? false : true));
            }
            this.ys.put("lifeCycleInit", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.GEA.ZAy().JXf()));
            this.ys.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - this.HFI));
            JXf.ZAy(this.JXf, this.f18648pc, str, this.ys);
        }

        public ZAy ZAy(boolean z3) {
            this.ed.set(z3);
            return this;
        }

        public int ZAy() {
            return this.ZAy.get();
        }
    }

    public static class ed {
        public int ZAy = 300;
        public int ed = 6000;

        private ed() {
        }

        public static ed ZAy() {
            return new ed();
        }
    }

    private TH() {
        if (this.ed == null) {
            this.ed = com.bytedance.sdk.component.utils.CjQ.ZAy("OpenAppSuccEvent_HandlerThread", 10);
        }
        this.JXf = new Handler(this.ed.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.pc.TH.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                Object obj = message.obj;
                ZAy zAy = (obj == null || !(obj instanceof ZAy)) ? null : (ZAy) obj;
                if (zAy == null) {
                    return true;
                }
                TH.this.ed(zAy);
                return true;
            }
        });
    }

    private void JXf(ZAy zAy) {
        if (zAy == null) {
            return;
        }
        this.f18647pc.execute(zAy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(ZAy zAy) {
        if (zAy == null) {
            return;
        }
        boolean zPc = com.bytedance.sdk.openadsdk.core.GEA.ZAy().pc();
        boolean zZAy = com.bytedance.sdk.openadsdk.core.GEA.ZAy().ZAy(true);
        if (!zPc && zZAy) {
            ZAy(zAy);
            return;
        }
        if (zAy.ys == null) {
            zAy.ys = new HashMap();
        }
        zAy.ys.put("is_background", Boolean.valueOf(zPc));
        zAy.ys.put("has_focus", Boolean.valueOf(zZAy));
        JXf(zAy.ZAy(true));
    }

    public static TH ZAy() {
        if (ZAy == null) {
            synchronized (TH.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new TH();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public TH ZAy(Map<String, Object> map) {
        this.HFI = map;
        return ZAy();
    }

    public void ZAy(hjQ hjq, String str) {
        Message messageObtainMessage = this.JXf.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = ZAy.ZAy(hjq, str, this.HFI);
        messageObtainMessage.sendToTarget();
    }

    private void ZAy(ZAy zAy) {
        if (zAy == null) {
            return;
        }
        zAy.ed();
        int iZAy = zAy.ZAy();
        ed edVar = this.ys;
        if (iZAy * edVar.ZAy > edVar.ed) {
            JXf(zAy.ZAy(false));
            return;
        }
        Message messageObtainMessage = this.JXf.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = zAy;
        this.JXf.sendMessageDelayed(messageObtainMessage, this.ys.ZAy);
    }
}
