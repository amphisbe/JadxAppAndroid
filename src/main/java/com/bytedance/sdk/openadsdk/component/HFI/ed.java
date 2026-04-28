package com.bytedance.sdk.openadsdk.component.HFI;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public class ed implements Handler.Callback {
    private ZAy JXf;
    private boolean QgL;
    private long cMH;
    private final com.bytedance.sdk.openadsdk.component.CjQ.ZAy ed;
    private long par;
    private boolean qQ;
    private Handler ZAy = new Handler(Looper.myLooper(), this);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18402pc = 0;
    private int ys = 5;
    private int HFI = 0;
    private final int CjQ = 1000;
    private int JEb = 1000;

    public ed(com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy) {
        this.ed = zAy;
    }

    public void JXf() {
        if (this.ZAy != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = this.f18402pc;
            this.ZAy.sendMessage(messageObtain);
        }
    }

    public void ZAy(int i7) {
        this.f18402pc = i7;
        int i9 = this.ys - i7;
        this.ed.ed(i9);
        boolean z3 = true;
        if (i7 <= 0) {
            ZAy zAy = this.JXf;
            if (zAy != null && !this.qQ) {
                zAy.ed();
                this.qQ = true;
            }
            i7 = 0;
        }
        ZAy zAy2 = this.JXf;
        if (zAy2 != null) {
            int i10 = this.HFI;
            int i11 = i10 - i9;
            if (i7 != 0 && i9 < i10) {
                z3 = false;
            }
            zAy2.ZAy(i11, z3);
        }
    }

    public void ed(int i7) {
        this.HFI = Math.min(i7, this.ys);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 100 && this.ZAy != null) {
            int i7 = message.arg1;
            ZAy(i7);
            if (i7 > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i7 - 1;
                this.ZAy.sendMessageDelayed(messageObtain, this.JEb);
            }
        }
        return true;
    }

    public void pc() {
        Handler handler = this.ZAy;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    public void ys() {
        this.ZAy.removeCallbacksAndMessages(null);
        this.ZAy = null;
    }

    public void ed() {
        Handler handler = this.ZAy;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.ys, 0));
        }
    }

    public void ZAy(float f5) {
        int i7 = (int) f5;
        this.ys = i7;
        if (i7 <= 0) {
            this.ys = 5;
        }
    }

    public void ZAy(ZAy zAy) {
        this.JXf = zAy;
    }

    public int ZAy() {
        return this.HFI;
    }

    public void ZAy(int i7, float f5, boolean z3) {
        com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy;
        if ((i7 == 1 || i7 == 2) && this.QgL != z3) {
            this.QgL = z3;
            if (i7 == 1 && (zAy = this.ed) != null) {
                zAy.ZAy(z3);
            }
            if (z3) {
                try {
                    this.JEb = (int) (1000.0f / f5);
                    this.par = System.currentTimeMillis();
                    return;
                } catch (Throwable unused) {
                }
            } else {
                long jCurrentTimeMillis = (System.currentTimeMillis() - this.par) + this.cMH;
                this.cMH = jCurrentTimeMillis;
                com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy2 = this.ed;
                if (zAy2 != null) {
                    zAy2.ZAy(jCurrentTimeMillis);
                }
            }
            this.JEb = 1000;
        }
    }
}
