package com.bytedance.sdk.openadsdk.HFI;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.GEA.JXf;
import com.bytedance.sdk.openadsdk.GEA.ZAy.pc;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.ms;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static volatile ed ZAy;
    private final ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.NJ.ZAy> ed = new ConcurrentHashMap<>();
    private com.bytedance.sdk.openadsdk.NJ.ZAy JXf = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private volatile boolean f18304pc = false;
    private volatile HandlerThread ys = null;
    private volatile Handler HFI = null;
    private String qQ = "";
    private int CjQ = 0;
    private volatile long JEb = 0;
    private final Runnable cMH = new Runnable() { // from class: com.bytedance.sdk.openadsdk.HFI.ed.6
        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (ZAy.ZAy().ys()) {
                        Set<String> setKeySet = ed.this.ed.keySet();
                        if (setKeySet.size() > ed.this.CjQ) {
                            ed.this.CjQ = setKeySet.size();
                        }
                        HashSet hashSet = new HashSet(5);
                        ArrayList arrayList = new ArrayList(setKeySet.size());
                        arrayList.addAll(ed.this.ed.values());
                        Collections.sort(arrayList);
                        for (int i7 = 0; i7 < arrayList.size() && i7 < 5; i7++) {
                            hashSet.add(((com.bytedance.sdk.openadsdk.NJ.ZAy) arrayList.get(i7)).ed());
                        }
                        try {
                            for (String str : setKeySet) {
                                com.bytedance.sdk.openadsdk.NJ.ZAy zAy = (com.bytedance.sdk.openadsdk.NJ.ZAy) ed.this.ed.get(str);
                                if (zAy != null) {
                                    JSONObject jSONObjectZAy = zAy.ZAy(jSONObject2);
                                    if (hashSet.contains(str)) {
                                        jSONObject.put(str, jSONObjectZAy);
                                    }
                                }
                            }
                            jSONObject.put(Module.COMMON, jSONObject2);
                        } catch (JSONException e2) {
                            VN.JXf(e2.getMessage(), new Object[0]);
                        }
                    } else {
                        try {
                            if (ed.this.JXf != null) {
                                jSONObject.put(Module.COMMON, ed.this.JXf.ZAy(jSONObject2));
                            }
                        } catch (JSONException e10) {
                            VN.JXf(e10.getMessage(), new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    VN.JXf(th.getMessage(), new Object[0]);
                }
                ed.this.qQ = jSONObject.toString();
                ed edVar = ed.this;
                edVar.ZAy(edVar.cMH, ZAy.ZAy().pc());
            } catch (OutOfMemoryError e11) {
                VN.JXf(e11.getMessage(), new Object[0]);
            }
        }
    };

    private ed() {
    }

    private void ys() {
        if (this.f18304pc) {
            return;
        }
        this.f18304pc = true;
        ZAy(this.cMH, ZAy.ZAy().pc());
    }

    private Handler JXf() {
        if (this.ys == null || !this.ys.isAlive()) {
            synchronized (bzE.class) {
                try {
                    if (this.ys == null || !this.ys.isAlive()) {
                        this.ys = CjQ.ZAy("csj_feature", -1);
                        this.HFI = new Handler(this.ys.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (this.HFI == null) {
            synchronized (bzE.class) {
                try {
                    if (this.HFI == null) {
                        this.HFI = new Handler(this.ys.getLooper());
                    }
                } finally {
                }
            }
        }
        return this.HFI;
    }

    private void pc() {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.JEb > 10000) {
            JXf.ZAy("track_feature_result", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.HFI.ed.1
                @Override // com.bytedance.sdk.openadsdk.GEA.ed
                public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                    ed.this.JEb = jElapsedRealtime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("msg", String.valueOf(ed.this.CjQ));
                    return pc.ed().ZAy("track_feature_result").ed(jSONObject.toString());
                }
            });
        }
    }

    public void ed() {
        try {
            if (ZAy.ZAy().JXf()) {
                ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.HFI.ed.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!ZAy.ZAy().ys()) {
                            if (ed.this.JXf != null) {
                                ed.this.JXf.ZAy();
                            }
                        } else {
                            Iterator it = ed.this.ed.keySet().iterator();
                            while (it.hasNext()) {
                                com.bytedance.sdk.openadsdk.NJ.ZAy zAy = (com.bytedance.sdk.openadsdk.NJ.ZAy) ed.this.ed.get((String) it.next());
                                if (zAy != null) {
                                    zAy.ZAy();
                                }
                            }
                        }
                    }
                });
            }
        } catch (OutOfMemoryError e2) {
            VN.JXf(e2.getMessage(), new Object[0]);
        }
    }

    private void ZAy(Runnable runnable) {
        if (ms.ZAy || runnable == null) {
            return;
        }
        try {
            JXf().post(runnable);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(Runnable runnable, long j) {
        if (ms.ZAy || runnable == null) {
            return;
        }
        try {
            JXf().postDelayed(runnable, j);
        } catch (Throwable unused) {
        }
    }

    public static ed ZAy() {
        if (ZAy == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.JXf.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ed();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public void ZAy(JSONObject jSONObject) {
        if (ZAy.ZAy().JXf()) {
            try {
                jSONObject.put("feature_data", this.qQ);
                pc();
            } catch (JSONException e2) {
                VN.JXf(e2.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && ZAy.ZAy().JXf()) {
                ys();
                if (ZAy.ZAy().ys()) {
                    com.bytedance.sdk.openadsdk.NJ.ZAy zAy = this.ed.get(str2);
                    if (zAy == null) {
                        zAy = new com.bytedance.sdk.openadsdk.NJ.ZAy(str2);
                    }
                    zAy.ZAy(str, str3);
                    this.ed.put(str2, zAy);
                    return;
                }
                if (this.JXf == null) {
                    this.JXf = new com.bytedance.sdk.openadsdk.NJ.ZAy(str2);
                }
                this.JXf.ZAy(str, str3);
            }
        } catch (OutOfMemoryError e2) {
            VN.JXf(e2.getMessage(), new Object[0]);
        }
    }

    public void ZAy(final String str, final String str2, final String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !ZAy.ZAy().JXf()) {
            return;
        }
        if (!"show".equals(str) && !CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str) && !"dislike".equals(str)) {
            if (ZAy.ZAy().YF()) {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                if (!"rewarded_video".equals(str4) && !"fullscreen_interstitial_ad".equals(str4) && !"open_ad".equals(str4)) {
                    return;
                }
            }
            if ("feed_play".equals(str) || "feed_pause".equals(str) || "feed_continue".equals(str) || "feed_over".equals(str) || "feed_break".equals(str) || "play_error".equals(str)) {
                ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.HFI.ed.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ed.this.ZAy(str, str2, str3);
                    }
                });
                return;
            }
            return;
        }
        ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.HFI.ed.2
            @Override // java.lang.Runnable
            public void run() {
                ed.this.ZAy(str, str2, str3);
            }
        });
    }

    public void ZAy(final String str, final hjQ hjq) {
        if (!TextUtils.isEmpty(str) && ZAy.ZAy().JXf() && hjQ.ys(hjq)) {
            if (!ZAy.ZAy().YF() || hjq.uyq() == 8 || hjq.uyq() == 7 || hjq.uyq() == 3) {
                if ("videoPercent30".equals(str) || "videoForceBreak".equals(str)) {
                    ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.HFI.ed.4
                        @Override // java.lang.Runnable
                        public void run() {
                            String strNK = hjq.NK();
                            String strUd = hjq.Ud();
                            if (TextUtils.isEmpty(strNK)) {
                                return;
                            }
                            ed.this.ZAy(str, strNK, strUd);
                        }
                    });
                }
            }
        }
    }

    public void ZAy(final String str, final hjQ hjq, final String str2) {
        if (TextUtils.isEmpty(str) || !ZAy.ZAy().JXf()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.HFI.ed.5
                @Override // java.lang.Runnable
                public void run() {
                    hjQ hjq2 = hjq;
                    if (hjq2 == null || TextUtils.isEmpty(hjq2.NK())) {
                        return;
                    }
                    ed.this.ZAy(str, hjq.NK(), hjq.Ud() + str2);
                }
            });
        }
    }
}
