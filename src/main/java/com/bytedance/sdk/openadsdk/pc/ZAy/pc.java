package com.bytedance.sdk.openadsdk.pc.ZAy;

import android.content.Context;
import com.bytedance.sdk.component.HFI.ZAy.ZAy;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.uLe;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class pc {
    public static AtomicInteger ZAy = new AtomicInteger(0);
    public static final AtomicBoolean ed = new AtomicBoolean(false);

    public static void JXf() {
        try {
            com.bytedance.sdk.component.HFI.ZAy.ed.pc();
            com.bytedance.sdk.component.HFI.ZAy.ed.ys();
        } catch (Throwable th) {
            VN.JXf("AdLogSwitchUtils", th.getMessage());
        }
    }

    public static void ZAy(Context context, boolean z3) {
        if (ed.compareAndSet(false, true)) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ZAy(new ZAy.C0073ZAy().ZAy(new cMH()).ed(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy.JXf()).JXf(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy.ys()).ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy.pc()).ZAy(z3).ZAy(new par()).ZAy(CjQ.ZAy).ed(uLe.pc().QgL()).ZAy(uLe.pc().TH()).ZAy(uLe.pc().Ka()).ZAy(), context);
            ed();
        }
    }

    public static void ed() {
        com.bytedance.sdk.component.HFI.ZAy.ed.JXf();
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.pc.ZAy zAy) {
        com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy zAy2 = new com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy(zAy.pc(), zAy);
        zAy2.ed(zAy.ys() ? (byte) 1 : (byte) 2);
        zAy2.ZAy((byte) 0);
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ed()) {
            ZAy(uLe.ZAy(), com.bytedance.sdk.openadsdk.multipro.ed.JXf());
        }
        com.bytedance.sdk.component.HFI.ZAy.ed.ZAy(zAy2);
    }

    public static com.bytedance.sdk.openadsdk.GEA.JXf.ed ZAy() {
        return QgL.ZAy;
    }

    public static void ZAy(final List<String> list, final int i7, final String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("track") { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.pc.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ed()) {
                    pc.ZAy(uLe.ZAy(), com.bytedance.sdk.openadsdk.multipro.ed.JXf());
                }
                com.bytedance.sdk.component.HFI.ZAy.ed.ZAy(com.bytedance.sdk.openadsdk.core.QgL.ZAy(uLe.ZAy()), list, true, i7, str);
            }
        });
    }

    public static void ZAy(String str) {
        ZAy(str, false);
    }

    public static void ZAy(String str, boolean z3) {
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ed()) {
            ZAy(uLe.ZAy(), com.bytedance.sdk.openadsdk.multipro.ed.JXf());
        }
        com.bytedance.sdk.component.HFI.ZAy.ed.ZAy(str, z3);
    }
}
