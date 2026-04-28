package com.bytedance.sdk.openadsdk.qQ;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.GEA.JXf;
import com.bytedance.sdk.openadsdk.core.QgL;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.JXf;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.vodsetting.Module;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ed {
    private static final String[] ZAy = {"gecko16-normal-useast5.tiktokv.us"};

    public interface ZAy {
        void ZAy();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.qQ.ed$ed, reason: collision with other inner class name */
    public static class C0151ed {
        private static final ed ZAy = new ed();
    }

    public static void JXf() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() { // from class: com.bytedance.sdk.openadsdk.qQ.ed.2
                @Override // com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback
                public ExecutorService getThreadPool() {
                    return Dvk.ys();
                }
            });
        } catch (Throwable th) {
            VN.ZAy("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }

    private static String pc() {
        String[] strArrAl = uLe.pc().Al();
        if (strArrAl == null) {
            strArrAl = ZAy;
        }
        String str = strArrAl[new SecureRandom().nextInt(strArrAl.length)];
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        SecureRandom secureRandom = new SecureRandom();
        String[] strArr = ZAy;
        return strArr[secureRandom.nextInt(strArr.length)];
    }

    public ILoader ed() {
        try {
            return GeckoHubImp.inst(uLe.ZAy()).getGeckoResLoader();
        } catch (Throwable th) {
            VN.ZAy("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    private ed() {
        try {
            GeckoHubImp.inst(uLe.ZAy());
        } catch (Throwable th) {
            VN.ZAy("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    public static ed ZAy() {
        return C0151ed.ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(Map<String, hjQ> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put("msg", str);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                jSONObject = jSONObject2;
            }
            Iterator<hjQ> it = map.values().iterator();
            while (it.hasNext()) {
                JXf.ZAy(it.next(), jSONObject);
            }
        } catch (Throwable th) {
            VN.ZAy("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    public void ZAy(Map<String, hjQ> map) {
        ZAy(map, (ZAy) null, false);
    }

    public void ZAy(final Map<String, hjQ> map, final ZAy zAy, boolean z3) {
        try {
            String strZAy = QgL.ZAy(uLe.ZAy());
            if (TextUtils.isEmpty(strZAy)) {
                return;
            }
            for (hjQ hjq : map.values()) {
                if (hjq != null) {
                    if (!z3 && hjq.NeL()) {
                        map.remove(hjq.HhT());
                    } else {
                        JXf.ed(hjq);
                    }
                }
            }
            if (map.isEmpty()) {
                return;
            }
            GeckoHubImp.setRandomHost(pc());
            GeckoHubImp.inst(uLe.ZAy()).preload(strZAy, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.qQ.ed.1
                @Override // com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals(str)) {
                        hjQ hjq2 = (hjQ) map.get(jSONObject.optString("channel"));
                        if (hjq2 != null) {
                            JXf.ZAy.ZAy(str, jSONObject, hjq2);
                            return;
                        }
                        return;
                    }
                    if ("download_gecko_end".equals(str)) {
                        ZAy zAy2 = zAy;
                        if (zAy2 != null) {
                            zAy2.ZAy();
                        }
                        ed.ed(map, jSONObject, "");
                    }
                }
            }, map.keySet(), new com.bytedance.sdk.openadsdk.qQ.ZAy());
        } catch (Throwable th) {
            ed(map, null, th.toString());
            VN.ZAy("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }

    public void ZAy(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(uLe.ZAy()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                VN.ZAy("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    public WebResourceResponseModel ZAy(ILoader iLoader, String str, String str2) {
        if (iLoader == null) {
            return null;
        }
        try {
            return GeckoHubImp.inst(uLe.ZAy()).findResAndMsg(iLoader, str, str2);
        } catch (Throwable th) {
            VN.ZAy("GeckoHub", "findRes error", th);
            return null;
        }
    }

    public int ZAy(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(uLe.ZAy()).getResCount(iLoader, str);
        } catch (Throwable th) {
            VN.ZAy("GeckoHub", "getResCount error", th);
            return 0;
        }
    }
}
