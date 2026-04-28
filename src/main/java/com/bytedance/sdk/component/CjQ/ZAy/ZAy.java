package com.bytedance.sdk.component.CjQ.ZAy;

import android.os.Handler;
import com.bytedance.sdk.component.utils.CjQ;
import com.bytedance.sdk.component.utils.uH;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private final pc<ed> ZAy;
    private Handler ed;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.CjQ.ZAy.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0071ZAy {
        private static final ZAy ZAy = new ZAy();
    }

    public Handler ed() {
        if (this.ed == null) {
            synchronized (ZAy.class) {
                try {
                    if (this.ed == null) {
                        this.ed = ZAy("csj_io_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.ed;
    }

    private ZAy() {
        this.ZAy = pc.ZAy(2);
    }

    public static ZAy ZAy() {
        return C0071ZAy.ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final Handler handler, final Handler handler2) {
        if (handler.getLooper().getQueue().isIdle()) {
            handler.removeCallbacksAndMessages(null);
            handler.getLooper().quit();
        } else {
            handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.CjQ.ZAy.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.ZAy(handler, handler2);
                }
            }, 1000L);
        }
    }

    private ed ed(uH.ZAy zAy, String str) {
        return new ed(CjQ.ZAy(str), zAy);
    }

    public uH ZAy(uH.ZAy zAy, final String str) {
        ed edVar = (ed) this.ZAy.ZAy();
        if (edVar != null) {
            edVar.ZAy(zAy);
            edVar.post(new Runnable() { // from class: com.bytedance.sdk.component.CjQ.ZAy.ZAy.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return edVar;
        }
        return ed(zAy, str);
    }

    public uH ZAy(String str) {
        return ZAy((uH.ZAy) null, str);
    }

    public boolean ZAy(uH uHVar) {
        if (!(uHVar instanceof ed)) {
            return false;
        }
        ed edVar = (ed) uHVar;
        if (this.ZAy.ZAy(edVar)) {
            return true;
        }
        edVar.ed();
        return true;
    }
}
