package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.Vgq;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.download.Command;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par {
    private static final AtomicInteger ZAy = new AtomicInteger(0);
    private static final AtomicBoolean ed = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public static void JXf() {
        ZAy.set(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pc() {
        if (ZAy.getAndIncrement() <= 0) {
            com.bytedance.sdk.openadsdk.utils.Dvk.ZAy().schedule(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.2
                @Override // java.lang.Runnable
                public void run() {
                    par.ed(QgL.ZAy(uLe.ZAy()));
                }
            }, 10000L, TimeUnit.MILLISECONDS);
        }
    }

    public static void ed(final String str) {
        com.bytedance.sdk.openadsdk.utils.Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("ipv6") { // from class: com.bytedance.sdk.openadsdk.core.par.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectZAy;
                final String strBlP = pOH.blP();
                com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(0, strBlP);
                com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.par.1.1
                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                        return N.e("ipv6");
                    }
                });
                if (TextUtils.isEmpty(strBlP)) {
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(-1, strBlP, -1, "url is null");
                    com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("ipv6", "", -2, "url is null");
                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.par.1.2
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            return N.e("ipv6");
                        }
                    });
                    return;
                }
                com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
                try {
                    pcVarEd.ed(strBlP);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("connect_type", com.bytedance.sdk.component.utils.Vgq.ZAy(uLe.ZAy(), 0L));
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("device_id", Long.parseLong(str));
                    }
                    jSONObject.put("header", com.bytedance.sdk.openadsdk.pc.ZAy.JXf.ZAy().ed());
                    if (com.bytedance.sdk.openadsdk.core.settings.TH.JA().ZAy(PangleEncryptConstant.CryptDataScene.APP_LOG)) {
                        jSONObjectZAy = PangleEncryptManager.encryptType4(jSONObject, new ycf(PangleEncryptConstant.CryptDataScene.DUAL_EVENT));
                        if (jSONObjectZAy == null || jSONObjectZAy.optInt("cypher") != 4) {
                            zJF.ed(false);
                        } else {
                            zJF.ed(true);
                            pcVarEd.ed("x-pgli18n", "4");
                            pcVarEd.ed(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
                        }
                    } else {
                        jSONObjectZAy = com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject);
                        if (par.ed(jSONObjectZAy)) {
                            pcVarEd.ed("Content-Encoding", "union_sdk_encode");
                        }
                    }
                    if (par.ed(jSONObjectZAy)) {
                        jSONObject = jSONObjectZAy;
                    }
                    pcVarEd.ed(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
                    pcVarEd.ed(Command.HTTP_HEADER_USER_AGENT, pOH.pc());
                    pcVarEd.ZAy(jSONObject);
                    pcVarEd.ZAy(6);
                    pcVarEd.ZAy("send_i_p_v6");
                    pcVarEd.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.par.1.3
                        @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                        public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                            if (edVar.HFI()) {
                                par.ed(edVar.pc(), strBlP);
                                return;
                            }
                            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(-1, strBlP, edVar.ZAy(), edVar.ed());
                            com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("ipv6", strBlP, edVar.ZAy(), edVar.ed());
                            com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.par.1.3.1
                                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                    return N.e("ipv6");
                                }
                            });
                            par.pc();
                        }

                        @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                        public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                            if (iOException != null) {
                                com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(-1, strBlP, 1, iOException.getMessage());
                                com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("ipv6", strBlP, -1, iOException.getMessage());
                                com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.par.1.3.2
                                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                        return N.e("ipv6");
                                    }
                                });
                            }
                            par.pc();
                        }
                    });
                } catch (Exception e2) {
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(-1, strBlP, -2, e2.getMessage());
                    com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("ipv6", strBlP, -3, e2.getMessage());
                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.par.1.4
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            return N.e("ipv6");
                        }
                    });
                    com.bytedance.sdk.component.utils.VN.JXf(N.l(e2, new StringBuilder("build ipv6 request failed:")), new Object[0]);
                }
            }
        });
    }

    public static class ZAy implements Vgq.ZAy {
        private static final AtomicBoolean ZAy = new AtomicBoolean(false);
        private static volatile long ed = -1;

        private ZAy() {
        }

        public static void ZAy() {
            if (ZAy.compareAndSet(false, true)) {
                ed = System.currentTimeMillis();
                com.bytedance.sdk.component.utils.Vgq.ZAy(new ZAy(), uLe.ZAy());
            }
        }

        public void ed() {
            com.bytedance.sdk.component.utils.Vgq.ZAy(this);
        }

        @Override // com.bytedance.sdk.component.utils.Vgq.ZAy
        public void ZAy(Context context, Intent intent, boolean z3, int i7) {
            if (System.currentTimeMillis() - ed >= 2000 && i7 != 0) {
                par.JXf();
                par.ed(QgL.ZAy(uLe.ZAy()));
                ed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ed(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.par.ed(java.lang.String, java.lang.String):void");
    }

    public static void ZAy(String str) {
        AtomicBoolean atomicBoolean = ed;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!com.bytedance.sdk.component.utils.YF.CjQ(uLe.ZAy())) {
                atomicBoolean.set(false);
            } else {
                ZAy.ZAy();
                ed(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ed(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }
}
