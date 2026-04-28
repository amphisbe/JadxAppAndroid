package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    private static String ZAy;
    private static String ed;

    public static String JXf() {
        Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy;
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy;
        String strJXf;
        if (ed == null) {
            ed = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("tt_sp", "js_render_v3_ver", "");
        }
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyEd = com.bytedance.sdk.component.adexpress.ZAy.ed.CjQ.ed();
        if (zAyEd != null && (mapZAy = zAyEd.ZAy()) != null && (zAy = mapZAy.get("v3")) != null && (strJXf = zAy.JXf()) != null && !strJXf.equals(ed)) {
            ed = strJXf;
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_sp", "js_render_v3_ver", strJXf);
        }
        return ed;
    }

    public static void ZAy() {
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ZAy(new com.bytedance.sdk.component.adexpress.ZAy.ZAy.ed() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.QgL.1
            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.ed
            public int ZAy(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.ed
            public Cursor ZAy(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new com.bytedance.sdk.openadsdk.multipro.aidl.JXf(com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.ed
            public int ZAy(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.ed
            public void ZAy(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ZAy(new com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.QgL.2

            /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.CjQ.QgL$2$1, reason: invalid class name */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ int JXf;
                final /* synthetic */ MessageQueue[] ZAy;
                final /* synthetic */ int ed;

                public AnonymousClass1(MessageQueue[] messageQueueArr, int i7, int i9) {
                    this.ZAy = messageQueueArr;
                    this.ed = i7;
                    this.JXf = i9;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.ZAy[0] = Looper.myQueue();
                    ZAy(this.ZAy[0], this.ed, this.JXf);
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public String CjQ() {
                return com.bytedance.sdk.openadsdk.core.JEb.ed().pc();
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public int GEA() {
                return DZJ.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public com.bytedance.sdk.component.qQ.ed.ZAy HFI() {
                com.bytedance.sdk.component.qQ.ed.ZAy zAyPc = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().pc();
                zAyPc.ZAy(8);
                zAyPc.ZAy("express_down");
                return zAyPc;
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public int JEb() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public Handler JXf() {
                return com.bytedance.sdk.openadsdk.core.bzE.JXf();
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public int NJ() {
                return DZJ.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public int QgL() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public ExecutorService TH() {
                if (Dvk.QgL()) {
                    return Dvk.ys();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public int YF() {
                return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("gaussian_blur_type", 0);
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public ExecutorService bzE() {
                if (Dvk.QgL()) {
                    return Dvk.cMH();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public int cMH() {
                return com.bytedance.sdk.openadsdk.core.uLe.pc().uk();
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public int par() {
                return com.bytedance.sdk.openadsdk.core.uLe.pc().Dh();
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public void pc() {
                int iUk = com.bytedance.sdk.openadsdk.core.uLe.pc().uk();
                int iDh = com.bytedance.sdk.openadsdk.core.uLe.pc().Dh();
                if (iUk == 0 && iDh == 0) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.ys.ys.ZAy().ZAy(iUk);
                com.bytedance.sdk.component.adexpress.ys.ys.ZAy().ed(iDh);
                int iHFI = com.bytedance.sdk.openadsdk.nZD.ZAy.HFI();
                int iYs = com.bytedance.sdk.openadsdk.nZD.ZAy.ys();
                if (iHFI == 0 && iYs == 0) {
                    return;
                }
                ZAy(com.bytedance.sdk.openadsdk.core.bzE.JXf().getLooper().getQueue(), iYs, iHFI);
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public com.bytedance.sdk.component.qQ.ed.ed qQ() {
                com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
                edVarJXf.ZAy(8);
                edVarJXf.ZAy("express_get");
                return edVarJXf;
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public boolean uLe() {
                return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("destroy_render_script", true);
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy ys() {
                return com.bytedance.sdk.openadsdk.core.uLe.JXf().ZAy();
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public Context ed() {
                return com.bytedance.sdk.openadsdk.core.uLe.ZAy();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ed(final MessageQueue messageQueue, final int i7) {
                if (messageQueue == null || i7 <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.QgL.2.4
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.ZAy.ed(i7, false, messageQueue).ed();
                        return false;
                    }
                });
            }

            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf
            public int ZAy() {
                if (com.bytedance.sdk.openadsdk.core.uLe.pc() == null) {
                    return 0;
                }
                return com.bytedance.sdk.openadsdk.core.uLe.pc().pc();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ZAy(final MessageQueue messageQueue, final int i7, final int i9) {
                if (messageQueue != null) {
                    final int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("ad_load_and_render_opt", "w_p_delay", 500);
                    Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.QgL.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ed(messageQueue, i7);
                            ZAy(messageQueue, i9);
                        }
                    };
                    if (iZAy > 0) {
                        com.bytedance.sdk.openadsdk.core.bzE.JXf().postDelayed(runnable, iZAy);
                    } else {
                        runnable.run();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ZAy(final MessageQueue messageQueue, final int i7) {
                if (messageQueue == null || i7 <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.QgL.2.3
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.ZAy.ed(i7, true, messageQueue).ed();
                        return false;
                    }
                });
            }
        });
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ZAy(new com.bytedance.sdk.component.adexpress.ZAy.ZAy.pc() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.QgL.3
            @Override // com.bytedance.sdk.component.adexpress.ZAy.ZAy.pc
            public void ZAy(int i7) {
                com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy(com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ed(i7).HFI(com.bytedance.sdk.openadsdk.core.CjQ.ZAy(i7)));
            }
        });
        com.bytedance.sdk.component.JEb.ZAy.ZAy.ZAy().ZAy(new com.bytedance.sdk.component.JEb.ZAy.ed() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.QgL.4
            @Override // com.bytedance.sdk.component.JEb.ZAy.ed
            public void ZAy(String str, String str2, JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.pc.JXf.JXf(com.bytedance.sdk.openadsdk.utils.ed.ed(), str, str2, jSONObject);
            }

            @Override // com.bytedance.sdk.component.JEb.ZAy.ed
            public void ZAy(com.bytedance.sdk.component.JEb.ed.ZAy zAy, String str, String str2, JSONObject jSONObject, long j) {
                com.bytedance.sdk.openadsdk.core.model.hjQ hjq = new com.bytedance.sdk.openadsdk.core.model.hjQ();
                hjq.ycf(zAy.ZAy());
                hjq.Vgq(zAy.ed());
                hjq.hjQ(zAy.JXf());
                com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, str, str2, jSONObject, j);
            }

            @Override // com.bytedance.sdk.component.JEb.ZAy.ed
            public void ZAy(com.bytedance.sdk.component.JEb.ed.ZAy zAy, String str, final String str2, final JSONObject jSONObject) {
                if (zAy != null) {
                    com.bytedance.sdk.openadsdk.core.model.hjQ hjq = new com.bytedance.sdk.openadsdk.core.model.hjQ();
                    hjq.ycf(zAy.ZAy());
                    hjq.Vgq(zAy.ed());
                    hjq.hjQ(zAy.JXf());
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.QgL.4.1
                        @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                        public JSONObject ZAy() {
                            return jSONObject;
                        }
                    });
                }
            }
        });
    }

    public static String ed() {
        String strJXf;
        if (ZAy == null) {
            ZAy = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("tt_sp", "js_render_ver", "");
        }
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyEd = com.bytedance.sdk.component.adexpress.ZAy.ed.CjQ.ed();
        if (zAyEd != null && (strJXf = zAyEd.JXf()) != null && !strJXf.equals(ZAy)) {
            ZAy = strJXf;
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_sp", "js_render_ver", strJXf);
        }
        return ZAy;
    }
}
