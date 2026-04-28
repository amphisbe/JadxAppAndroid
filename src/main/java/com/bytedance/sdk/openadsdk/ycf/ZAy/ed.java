package com.bytedance.sdk.openadsdk.ycf.ZAy;

import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ed {
    private final hjQ ed;
    private int ZAy = JXf.ed;
    private final AtomicBoolean JXf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AtomicBoolean f18693pc = new AtomicBoolean(true);
    private final AtomicInteger ys = new AtomicInteger(0);
    private long HFI = 0;
    private long qQ = 0;
    private final Runnable CjQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.ycf.ZAy.ed.3
        @Override // java.lang.Runnable
        public void run() {
            ed.this.pc();
        }
    };

    public ed(hjQ hjq) {
        this.ed = hjq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HFI() {
        if (this.ys.get() != 1 || this.HFI == 0) {
            return;
        }
        Handler handlerZAy = ZAy.ZAy();
        if (handlerZAy != null) {
            handlerZAy.removeCallbacks(this.CjQ);
        }
        this.qQ = (SystemClock.elapsedRealtime() - this.HFI) + this.qQ;
        this.HFI = 0L;
        this.ys.set(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc() {
        if (this.JXf.compareAndSet(false, true)) {
            ed();
            final long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.HFI) + this.qQ;
            this.qQ = jElapsedRealtime;
            Dvk.JXf(new CjQ("ev_tracker") { // from class: com.bytedance.sdk.openadsdk.ycf.ZAy.ed.1
                @Override // java.lang.Runnable
                public void run() {
                    String strZAy = pOH.ZAy(ed.this.ed);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ev_wait_time_server", ed.this.ed.FN() * 1000);
                        jSONObject.put("ev_wait_time_client", jElapsedRealtime);
                    } catch (JSONException e2) {
                        VN.JXf("EvTracker", e2.getMessage());
                    }
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(ed.this.ed, strZAy, ed.this.ed.YGJ(), jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ys() {
        if (this.ys.get() == 2) {
            this.HFI = SystemClock.elapsedRealtime();
            Handler handlerZAy = ZAy.ZAy();
            if (handlerZAy != null) {
                handlerZAy.postDelayed(this.CjQ, ((long) this.ZAy) - this.qQ);
            }
            this.ys.set(1);
        }
    }

    public boolean JXf() {
        return this.ys.get() == 3;
    }

    public void ZAy() {
        if (this.ys.get() != 0) {
            return;
        }
        this.ZAy = this.ed.FN() * 1000;
        this.ys.set(1);
        this.HFI = SystemClock.elapsedRealtime();
        Handler handlerZAy = ZAy.ZAy();
        if (handlerZAy != null) {
            handlerZAy.postDelayed(this.CjQ, this.ZAy);
        }
    }

    public void ed() {
        this.ys.set(3);
        Handler handlerZAy = ZAy.ZAy();
        if (handlerZAy != null) {
            handlerZAy.removeCallbacks(this.CjQ);
        }
    }

    public void ZAy(final int i7) {
        Handler handlerZAy;
        if (this.ys.get() == 3 || (handlerZAy = ZAy.ZAy()) == null) {
            return;
        }
        handlerZAy.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ycf.ZAy.ed.2
            @Override // java.lang.Runnable
            public void run() {
                if (i7 == 4 && ed.this.f18693pc.get()) {
                    ed.this.ys();
                    return;
                }
                int i9 = i7;
                if (i9 == 8) {
                    ed.this.HFI();
                } else if (i9 == 5) {
                    ed.this.pc();
                }
            }
        });
    }

    public void ZAy(boolean z3) {
        this.f18693pc.set(z3);
    }
}
