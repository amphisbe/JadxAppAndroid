package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.core.JXf.qQ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JEb {
    private static boolean TH = false;
    public static TH ZAy;
    public static final Set<String> ed = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.JEb.1
        {
            add("8025677");
            add("5001121");
        }
    };
    private String CjQ;
    private boolean GEA;
    private String HFI;
    private int JEb;
    private boolean JXf;
    private String NJ;
    private int QgL;
    private volatile ConcurrentHashMap<String, qQ.ZAy> YF;
    private String bzE;
    private Bitmap cMH;
    private Integer par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18477pc;
    private int qQ;
    private com.bytedance.sdk.openadsdk.core.QgL.JXf.JXf uLe;
    private String ys;

    public static class ZAy {
        private static final JEb ZAy = new JEb();
    }

    public static int HFI() {
        try {
            String strZAy = ZAy("config_fail_times", Long.MAX_VALUE);
            if (TextUtils.isEmpty(strZAy)) {
                return 0;
            }
            return Integer.valueOf(strZAy).intValue();
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    public static JEb ed() {
        return ZAy.ZAy;
    }

    public static void hjQ() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            TH = true;
        }
    }

    public static boolean lw() {
        return TH;
    }

    public static int ys() {
        try {
            String strZAy = ZAy("domain_index", Long.MAX_VALUE);
            if (TextUtils.isEmpty(strZAy)) {
                return 0;
            }
            return Integer.valueOf(strZAy).intValue();
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    public String CjQ() {
        if (TextUtils.isEmpty(this.HFI)) {
            this.HFI = ZAy(uLe.ZAy());
        }
        return this.HFI;
    }

    public boolean GEA() {
        return true;
    }

    public int JEb() {
        return com.bytedance.sdk.openadsdk.multipro.ed.JXf() ? com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_icon_id", "icon_id", 0) : this.qQ;
    }

    public boolean JXf() {
        return com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_file", "sdk_activate_init", true);
    }

    public Bitmap NJ() {
        return com.bytedance.sdk.openadsdk.multipro.ed.JXf() ? com.bytedance.sdk.component.utils.pc.ZAy(com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("sp_global_file", "pause_icon", null)) : this.cMH;
    }

    public boolean QgL() {
        int i7 = this.QgL;
        return i7 < -1 || i7 > 1;
    }

    public String TH() {
        return com.bytedance.sdk.openadsdk.multipro.ed.JXf() ? com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("sp_global_file", "extra_data", null) : this.CjQ;
    }

    public String VN() {
        if (!TextUtils.isEmpty(this.NJ)) {
            return this.NJ;
        }
        String strZAy = com.bytedance.sdk.openadsdk.utils.QgL.ZAy();
        this.NJ = strZAy;
        if (!TextUtils.isEmpty(strZAy)) {
            return this.NJ;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.QgL.ZAy(strValueOf);
        this.NJ = strValueOf;
        return strValueOf;
    }

    public boolean YF() {
        return "5001121".contains(this.f18477pc);
    }

    public boolean blP() {
        return "com.union_test.internationad".equals(pOH.HFI());
    }

    public com.bytedance.sdk.openadsdk.core.QgL.JXf.JXf bzE() {
        if (this.uLe == null) {
            this.uLe = new com.bytedance.sdk.openadsdk.core.QgL.JXf.JXf(10, 8);
        }
        return this.uLe;
    }

    public int cMH() {
        Integer num = this.par;
        return num != null ? num.intValue() : com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_privacy", "tt_gdpr", -1);
    }

    public void nZD() {
        try {
            if (this.YF == null || this.YF.size() != 0) {
                return;
            }
            this.YF = null;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public int par() {
        return this.QgL;
    }

    public String pc() {
        if (TextUtils.isEmpty(this.f18477pc)) {
            String strZAy = ZAy(MBridgeConstans.APP_ID, Long.MAX_VALUE);
            if (!TextUtils.isEmpty(strZAy)) {
                this.f18477pc = strZAy;
            }
        }
        return this.f18477pc;
    }

    public String qQ() {
        String str = this.ys;
        if (str != null) {
            return str;
        }
        String strZAy = ZAy("mediation_info", Long.MAX_VALUE);
        this.ys = strZAy;
        if (strZAy == null) {
            this.ys = "";
        }
        return this.ys;
    }

    public boolean uLe() {
        return ed.contains(this.f18477pc);
    }

    public String ycf() {
        return com.bytedance.sdk.openadsdk.multipro.ed.JXf() ? com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("sp_global_file", "adx_id", "") : this.bzE;
    }

    private JEb() {
        this.JXf = false;
        this.JEb = 0;
        this.cMH = null;
        this.par = null;
        this.QgL = -1;
        this.YF = null;
    }

    private static JSONObject QgL(String str) {
        String strEd = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("sp_global_file", str, null);
        if (TextUtils.isEmpty(strEd)) {
            return null;
        }
        try {
            return new JSONObject(strEd);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.GlobalInfo", e2.getMessage());
            return null;
        }
    }

    private static void par(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        TH th = ZAy;
        if (th != null) {
            th.fail(4000, "Data is very long, the longest is 1000");
        }
        com.bytedance.sdk.component.utils.VN.JXf("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    public void JXf(int i7) {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_icon_id", "icon_id", Integer.valueOf(i7));
        }
        this.qQ = i7;
    }

    public void ed(boolean z3) {
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_file", "sdk_activate_init", Boolean.valueOf(z3));
    }

    public static void ZAy(TH th) {
        ZAy = th;
    }

    public static void ed(int i7) {
        if (i7 >= 0) {
            ZAy("config_fail_times", String.valueOf(i7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JEb(String str) {
        if (!TextUtils.isEmpty(this.CjQ)) {
            try {
                HashMap map = new HashMap();
                JSONArray jSONArray = new JSONArray(this.CjQ);
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("name");
                        if (!TextUtils.isEmpty(strOptString)) {
                            map.put(strOptString, jSONObjectOptJSONObject);
                        }
                    }
                }
                JSONArray jSONArray2 = new JSONArray(str);
                for (int i9 = 0; i9 < jSONArray2.length(); i9++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i9);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString2 = jSONObjectOptJSONObject2.optString("name");
                        String strOptString3 = jSONObjectOptJSONObject2.optString(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                        if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                            map.put(strOptString2, jSONObjectOptJSONObject2);
                        }
                    }
                }
                Collection collectionValues = map.values();
                JSONArray jSONArray3 = new JSONArray();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    jSONArray3.put((JSONObject) it.next());
                }
                this.CjQ = jSONArray3.toString();
            } catch (Throwable th) {
                th.getMessage();
            }
        } else {
            this.CjQ = str;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_file", "extra_data", this.CjQ);
        }
    }

    private static void cMH(String str) {
        TH th;
        if (TextUtils.isEmpty(str) && (th = ZAy) != null) {
            th.fail(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.VN.JXf("TTAD.GlobalInfo", "appid cannot be empty");
    }

    public void CjQ(String str) {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_file", "adx_id", str);
        }
        this.bzE = str;
    }

    public boolean ZAy() {
        return this.GEA;
    }

    public void ed(String str) {
        this.ys = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ZAy("mediation_info", str);
    }

    public static boolean qQ(String str) {
        return (TextUtils.isEmpty(str) || !com.bytedance.sdk.openadsdk.utils.Vgq.ZAy || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }

    public void HFI(int i7) {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_file", "title_bar_theme", Integer.valueOf(i7));
        }
        this.JEb = i7;
    }

    public void JXf(final String str) {
        par(str);
        if (com.bytedance.sdk.openadsdk.utils.Dvk.HFI()) {
            bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.JEb.3
                @Override // java.lang.Runnable
                public void run() {
                    JEb.this.JEb(str);
                }
            });
        } else {
            JEb(str);
        }
    }

    public void ZAy(boolean z3) {
        this.GEA = z3;
    }

    public void ys(int i7) {
        this.QgL = i7;
    }

    public static void ZAy(int i7) {
        if (i7 >= 0) {
            ZAy("domain_index", String.valueOf(i7));
        }
    }

    public void pc(final int i7) {
        if (i7 == 1) {
            i7 = 0;
        } else if (i7 == 0) {
            i7 = 1;
        }
        if (i7 == 0 || i7 == 1 || i7 == -1) {
            final Integer num = this.par;
            if (num == null || num.intValue() != i7) {
                this.par = Integer.valueOf(i7);
                if (!com.bytedance.sdk.openadsdk.utils.Dvk.HFI()) {
                    ZAy(num, i7);
                } else {
                    bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.JEb.2
                        @Override // java.lang.Runnable
                        public void run() {
                            JEb.this.ZAy(num, i7);
                        }
                    });
                }
            }
        }
    }

    public qQ.ZAy ys(String str) {
        try {
            if (this.YF == null || str == null) {
                return null;
            }
            return this.YF.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void ZAy(String str) {
        cMH(str);
        this.f18477pc = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ZAy(MBridgeConstans.APP_ID, str);
        com.bytedance.sdk.openadsdk.core.settings.TH.JA().pc(7);
    }

    public void HFI(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                com.bytedance.sdk.openadsdk.JXf.cMH.ZAy(6, str);
            } else if (this.YF != null) {
                this.YF.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    public void JXf(boolean z3) {
        this.JXf = z3;
    }

    private String ZAy(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static Pair<String, Long> pc(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectQgL = QgL(str);
            if (jSONObjectQgL == null) {
                return null;
            }
            return new Pair<>(jSONObjectQgL.getString(AppMeasurementSdk.ConditionalUserProperty.VALUE), Long.valueOf(jSONObjectQgL.getLong("time")));
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.GlobalInfo", e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(Integer num, int i7) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_privacy", "tt_gdpr", Integer.valueOf(i7));
            com.bytedance.sdk.openadsdk.core.settings.TH.JA().ZAy(4, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_privacy", "tt_gdpr", -1) != i7) {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_privacy", "tt_gdpr", Integer.valueOf(i7));
            com.bytedance.sdk.openadsdk.core.settings.TH.JA().ZAy(4, true);
        }
    }

    public static void ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, str2);
            jSONObject.put("time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.GlobalInfo", e2.getMessage());
        }
    }

    public static String ZAy(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectQgL = QgL(str);
            if (jSONObjectQgL == null) {
                return null;
            }
            if (System.currentTimeMillis() - jSONObjectQgL.getLong("time") <= j) {
                return jSONObjectQgL.getString(AppMeasurementSdk.ConditionalUserProperty.VALUE);
            }
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.GlobalInfo", e2.getMessage());
        }
        return null;
    }

    public void ZAy(String str, qQ.ZAy zAy) {
        try {
            if (TextUtils.isEmpty(str) || zAy == null) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                com.bytedance.sdk.openadsdk.JXf.cMH.ZAy(6, str, zAy);
                return;
            }
            if (this.YF == null) {
                synchronized (JEb.class) {
                    try {
                        if (this.YF == null) {
                            this.YF = new ConcurrentHashMap<>();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (this.YF != null) {
                this.YF.put(str, zAy);
            }
        } catch (Throwable unused) {
        }
    }
}
