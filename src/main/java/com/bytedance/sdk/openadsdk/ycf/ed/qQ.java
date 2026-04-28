package com.bytedance.sdk.openadsdk.ycf.ed;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.VN;

/* JADX INFO: loaded from: classes2.dex */
public class qQ {
    private static ZAy ZAy;
    private static HandlerThread ed;

    public static class ZAy extends Handler {
        public ZAy(Looper looper) {
            super(looper);
        }

        public void ZAy(ed edVar) {
            if (edVar == null) {
                return;
            }
            int iIntValue = edVar.par().intValue();
            if (hasMessages(iIntValue)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = iIntValue;
            messageObtain.obj = edVar;
            sendMessageDelayed(messageObtain, edVar.HFI());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ed edVar = (ed) message.obj;
            if (edVar == null) {
                return;
            }
            int iEd = edVar.ed();
            if (iEd == 1) {
                edVar.qQ();
            } else {
                if (iEd != 2) {
                    ys.ed(edVar.par());
                    return;
                }
                edVar.CjQ();
            }
            if (edVar.JEb()) {
                ys.ed(edVar.par());
            } else if (edVar.QgL()) {
                ZAy(edVar);
            }
        }
    }

    public static void ZAy() {
    }

    public static void ed(ed edVar) {
        if (edVar == null || ZAy == null) {
            return;
        }
        try {
            int iIntValue = edVar.par().intValue();
            if (ZAy.hasMessages(iIntValue)) {
                ZAy.removeMessages(iIntValue);
            }
        } catch (Exception unused) {
        }
    }

    public static void ZAy(ed edVar) {
        if (edVar == null) {
            return;
        }
        ed();
        ZAy zAy = ZAy;
        if (zAy != null) {
            zAy.ZAy(edVar);
        }
    }

    public static void ed() {
        if (ZAy != null) {
            return;
        }
        try {
            HandlerThread handlerThread = ed;
            if (handlerThread != null && handlerThread.isAlive()) {
                return;
            }
            synchronized (qQ.class) {
                try {
                    HandlerThread handlerThread2 = ed;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        ed = com.bytedance.sdk.component.utils.CjQ.ZAy("csj_MRC");
                        ZAy = new ZAy(ed.getLooper());
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            VN.JXf("MRC", th.getMessage());
        }
    }
}
