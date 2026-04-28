package com.bytedance.sdk.openadsdk.nZD;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.Vgq;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.JEb.ed;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.settings.par;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.ycf;
import com.bytedance.sdk.openadsdk.lw.JXf;
import com.bytedance.sdk.openadsdk.lw.pc;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.nZD;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.Command;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static volatile JXf JXf;
    public static final ConcurrentHashMap<String, Object> ZAy = new ConcurrentHashMap<>();
    public static String ed;

    public static int HFI() {
        if (ed()) {
            return ZAy("ad_load_and_render_opt", "webview_preload_cache_v3", 0);
        }
        return 0;
    }

    public static boolean JXf() {
        return ed() && ZAy("ad_load_and_render_opt", "thread_switch_opt", 0) == 1;
    }

    public static JXf ZAy(final Context context, final String str) {
        if (JXf == null) {
            synchronized (ZAy.class) {
                try {
                    if (JXf == null) {
                        try {
                            JXf jXf = new JXf(new pc() { // from class: com.bytedance.sdk.openadsdk.nZD.ZAy.1
                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public JSONObject HFI() {
                                    try {
                                        JSONObject jSONObjectZAy = par.ZAy(Vgq.ZAy(uLe.ZAy(), 0L));
                                        if (!jSONObjectZAy.has(MBridgeConstans.APP_ID)) {
                                            if (!TextUtils.isEmpty(str)) {
                                                jSONObjectZAy.put(MBridgeConstans.APP_ID, str);
                                            } else {
                                                if (TextUtils.isEmpty(JEb.ed().pc())) {
                                                    return null;
                                                }
                                                jSONObjectZAy.put(MBridgeConstans.APP_ID, JEb.ed().pc());
                                            }
                                        }
                                        return com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObjectZAy);
                                    } catch (Throwable th) {
                                        VN.JXf("StrategyUtils", th.getMessage());
                                        return null;
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public String JXf() {
                                    return "pag_adn_strategy_center";
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public ExecutorService ZAy() {
                                    return Dvk.ys();
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public Context ed() {
                                    Context context2 = context;
                                    return context2 != null ? context2 : uLe.ZAy();
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public Handler pc() {
                                    return bzE.ed();
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public Map<String, String> qQ() {
                                    HashMap map = new HashMap();
                                    map.put(Command.HTTP_HEADER_USER_AGENT, pOH.pc());
                                    String strEd = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
                                    if (!strEd.isEmpty()) {
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("ipv6", strEd);
                                        } catch (JSONException unused) {
                                        }
                                        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new ycf(PangleEncryptConstant.CryptDataScene.UNKNOWN));
                                        if (jSONObjectEncryptType4 != null) {
                                            map.put("transfer-param", jSONObjectEncryptType4.optString(PglCryptUtils.KEY_MESSAGE));
                                            if (jSONObjectEncryptType4.optInt("cypher") == 4) {
                                                map.put("cypher", "4");
                                            } else {
                                                map.put("cypher", "3");
                                            }
                                        }
                                    }
                                    try {
                                        map.put("x-pangle-target-idc", TH.JA().NfI());
                                    } catch (Throwable unused2) {
                                    }
                                    return map;
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public String ys() {
                                    String strZAy = pOH.ZAy("/api/ad/union/sdk/strategies/adn", false, true);
                                    ZAy.ed = strZAy;
                                    return strZAy;
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public JSONObject ZAy(JSONObject jSONObject) {
                                    int iOptInt = jSONObject.optInt("cypher", -1);
                                    if (iOptInt == -1 || iOptInt != 3) {
                                        return jSONObject;
                                    }
                                    String strJXf = com.bytedance.sdk.component.utils.ZAy.JXf(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
                                    if (TextUtils.isEmpty(strJXf)) {
                                        return jSONObject;
                                    }
                                    try {
                                        return new JSONObject(strJXf);
                                    } catch (Throwable unused) {
                                        return jSONObject;
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.pc
                                public HandlerThread ZAy(String str2, int i7) {
                                    return CjQ.ZAy(str2, i7);
                                }
                            });
                            JXf = jXf;
                            jXf.ZAy(new com.bytedance.sdk.openadsdk.lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.nZD.ZAy.2
                                @Override // com.bytedance.sdk.openadsdk.lw.ZAy
                                public void ZAy() {
                                    com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.nZD.ZAy.2.1
                                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                            return N.e("strategy_fetch");
                                        }
                                    });
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.ZAy
                                public void ed() {
                                    com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.nZD.ZAy.2.2
                                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                            return N.e("strategy_fetch");
                                        }
                                    });
                                    com.bytedance.sdk.openadsdk.HFI.ZAy.ZAy().ed();
                                    com.bytedance.sdk.openadsdk.VN.ZAy.JXf.ZAy().ed();
                                    nZD.ed();
                                    HashMap map = new HashMap();
                                    String strZAy = ZAy.ZAy(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, "");
                                    if (!TextUtils.isEmpty(strZAy)) {
                                        map.put(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, strZAy);
                                    }
                                    ed.ed().ZAy(map);
                                }

                                @Override // com.bytedance.sdk.openadsdk.lw.ZAy
                                public void ZAy(int i7, String str2) {
                                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.nZD.ZAy.2.3
                                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                            return N.e("strategy_fetch");
                                        }
                                    });
                                    nZD.ZAy(ZAy.ed);
                                }
                            });
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return JXf;
    }

    public static boolean ed() {
        return ZAy("ad_load_and_render_opt", "enable", 0) == 1;
    }

    public static boolean pc() {
        return ed() && ZAy("ad_load_and_render_opt", "sync_barrier_switch_opt", 0) == 1;
    }

    private static JXf qQ() {
        return ZAy(uLe.ZAy(), JEb.ed().pc());
    }

    public static int ys() {
        if (ed()) {
            return ZAy("ad_load_and_render_opt", "webview_preload_cache", 0);
        }
        return 0;
    }

    public static int ZAy(String str, int i7) {
        JXf jXfQQ = qQ();
        return jXfQQ != null ? jXfQQ.ZAy(str, i7) : i7;
    }

    public static boolean ZAy(String str, boolean z3) {
        JXf jXfQQ = qQ();
        return jXfQQ != null ? jXfQQ.ZAy(str, z3) : z3;
    }

    public static String ZAy(String str, String str2) {
        JXf jXfQQ = qQ();
        return jXfQQ != null ? jXfQQ.ZAy(str, str2) : str2;
    }

    public static int ZAy(String str, String str2, int i7) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String strN = AbstractC3879d.n(str, "_", str2);
            ConcurrentHashMap<String, Object> concurrentHashMap = ZAy;
            Object obj = concurrentHashMap.get(strN);
            if (obj != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
            try {
                String strZAy = qQ().ZAy(str, "");
                if (TextUtils.isEmpty(strZAy)) {
                    return i7;
                }
                int iOptInt = new JSONObject(strZAy).optInt(str2, i7);
                concurrentHashMap.put(strN, Integer.valueOf(iOptInt));
                return iOptInt;
            } catch (Throwable th) {
                VN.JXf("StrategyUtils", th.getMessage());
            }
        }
        return i7;
    }

    public static String ZAy(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String strN = AbstractC3879d.n(str, "_", str2);
            ConcurrentHashMap<String, Object> concurrentHashMap = ZAy;
            Object obj = concurrentHashMap.get(strN);
            if (obj != null && (obj instanceof String)) {
                return (String) obj;
            }
            try {
                String strZAy = qQ().ZAy(str, "");
                if (TextUtils.isEmpty(strZAy)) {
                    return str3;
                }
                String strOptString = new JSONObject(strZAy).optString(str2, str3);
                concurrentHashMap.put(strN, strOptString);
                return strOptString;
            } catch (Throwable th) {
                VN.JXf("StrategyUtils", th.getMessage());
            }
        }
        return str3;
    }

    public static void ZAy() {
        JXf jXfQQ = qQ();
        if (jXfQQ != null) {
            jXfQQ.ZAy();
        }
    }
}
