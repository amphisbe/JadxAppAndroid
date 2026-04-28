package com.mbridge.msdk.setting;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.f0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.x0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f27601a = "h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile h f27602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile g f27603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static HashMap<String, l> f27604d = new HashMap<>();

    private h() {
    }

    public static void a(Context context, String str) {
        FastKV fastKVBuild;
        Map<String, Object> all = null;
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            try {
                fastKVBuild = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG), "mbridge").build();
            } catch (Exception unused) {
                fastKVBuild = null;
            }
        } else {
            fastKVBuild = null;
        }
        if (fastKVBuild == null) {
            try {
                Map<String, ?> all2 = context.getSharedPreferences("mbridge", 0).getAll();
                for (String str2 : all2.keySet()) {
                    if (str2.startsWith(str + "_")) {
                        f27604d.put(str2, l.l((String) all2.get(str2)));
                    }
                }
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        try {
            all = fastKVBuild.getAll();
        } catch (Exception unused2) {
        }
        if (all != null) {
            try {
                for (String str3 : all.keySet()) {
                    if (str3.startsWith(str + "_")) {
                        f27604d.put(str3, l.l((String) all.get(str3)));
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public static h b() {
        if (f27602b == null) {
            synchronized (h.class) {
                try {
                    if (f27602b == null) {
                        f27602b = new h();
                    }
                } finally {
                }
            }
        }
        return f27602b;
    }

    public g c() {
        return f27603c != null ? f27603c : a();
    }

    public g d(String str) {
        if (f27603c == null) {
            try {
                String strA = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(str);
                if (!TextUtils.isEmpty(strA)) {
                    JSONObject jSONObject = new JSONObject(strA);
                    if (jSONObject.has("b")) {
                        jSONObject.remove("b");
                    }
                    if (jSONObject.has(t.j)) {
                        jSONObject.remove(t.j);
                    }
                    f27603c = g.C(jSONObject.toString());
                    if (f27603c != null) {
                        f27603c.K0();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return f27603c;
    }

    public l e(String str, String str2) {
        l lVarB = b(str, str2);
        if (lVarB != null && lVarB.L() == 0) {
            lVarB.d(1);
        }
        return lVarB;
    }

    public String f(String str, String str2) {
        return com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(AbstractC3879d.n(str, "_", str2));
    }

    public boolean g(String str, String str2) {
        g gVarD = d(str2);
        if (f(str2) && a(str2, 1, str)) {
            new j().b(com.mbridge.msdk.foundation.controller.c.m().d(), str2, com.mbridge.msdk.foundation.controller.c.m().c());
        }
        l lVarE = e(str2, str);
        if (gVarD != null && lVarE != null) {
            long jQ0 = gVarD.q0() * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jO = lVarE.o() + jQ0;
            if (jO > jCurrentTimeMillis) {
                String str3 = f27601a;
                StringBuilder sbR = AbstractC3879d.r(jO, "unit setting  nexttime is not ready  [settingNextRequestTime= ", " currentTime = ");
                sbR.append(jCurrentTimeMillis);
                sbR.append("]");
                p0.c(str3, sbR.toString());
                return false;
            }
        }
        p0.c(f27601a, "unit setting timeout or not exists");
        return true;
    }

    public void h(String str) {
        try {
            String strE = e(str);
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strE);
            jSONObject.put("current_time", System.currentTimeMillis());
            h(str, jSONObject.toString());
        } catch (Throwable th) {
            p0.b(f27601a, th.getMessage());
        }
    }

    public void i(String str, String str2) {
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("ivreward_" + str, str2);
    }

    public void j(String str, String str2) {
        try {
            String strA = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(str + "_" + str2);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strA);
            jSONObject.put("current_time", System.currentTimeMillis());
            a(str, str2, jSONObject.toString());
        } catch (Throwable th) {
            p0.b(f27601a, th.getMessage());
        }
    }

    public String c(String str) {
        return com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("ivreward_" + str);
    }

    public String e(String str) {
        if (str == null) {
            return "";
        }
        try {
            String strA = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(str);
            return strA == null ? "" : strA;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return "";
        }
    }

    public l c(String str, String str2) {
        l lVarA = a(str, str2);
        return lVarA == null ? l.N() : lVarA;
    }

    public g b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return a();
            }
            g gVarD = d(str);
            return gVarD == null ? a() : gVarD;
        } catch (Exception unused) {
            return a();
        }
    }

    public void h(String str, String str2) {
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(str, str2);
        f27603c = g.C(str2);
        if (f27603c != null) {
            f27603c.K0();
        }
        i.a(f27603c);
        f0.a().a(f27603c.Q());
    }

    public boolean f(String str) {
        g gVarD = d(str);
        if (gVarD != null) {
            long jA = gVarD.A() * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jW = gVarD.w() + jA;
            if (jW > jCurrentTimeMillis) {
                String str2 = f27601a;
                StringBuilder sbR = AbstractC3879d.r(jW, "app setting nexttime is not ready  [settingNextRequestTime= ", " currentTime = ");
                sbR.append(jCurrentTimeMillis);
                sbR.append("]");
                p0.c(str2, sbR.toString());
                return false;
            }
        }
        p0.c(f27601a, "app setting timeout or not exists");
        return true;
    }

    private l b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = com.mbridge.msdk.foundation.controller.c.m().b();
        }
        String strN = AbstractC3879d.n(str, "_", str2);
        if (f27604d.containsKey(strN)) {
            return f27604d.get(strN);
        }
        l lVarL = null;
        try {
            lVarL = l.l(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(strN));
            f27604d.put(strN, lVarL);
            return lVarL;
        } catch (Exception e2) {
            l lVar = lVarL;
            e2.printStackTrace();
            return lVar;
        }
    }

    public l d(String str, String str2) {
        l lVarE = e(str, str2);
        return lVarE == null ? l.N() : lVarE;
    }

    public void g(String str) {
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().c("ivreward_" + str);
    }

    public void a(String str) {
        i.a(str, this);
    }

    public g a() {
        return i.a();
    }

    public l a(String str, String str2) {
        return b(str, str2);
    }

    public boolean a(String str, int i7, String str2) {
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            String str3 = str + "_" + i7 + "_" + str2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = 0;
            long jLongValue = ((Long) x0.a(contextD, str3, 0L)).longValue();
            g gVarD = d(str);
            if (gVarD == null) {
                gVarD = b().a();
            } else {
                j = jLongValue;
            }
            if ((gVarD.l0() * 1000) + j > jCurrentTimeMillis) {
                return false;
            }
            x0.b(contextD, str3, Long.valueOf(jCurrentTimeMillis));
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return jSONObject2;
        }
        if (jSONObject2 != null && jSONObject2.length() != 0) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if ("unitSetting".equals(next) && jSONObject.has("unitSetting")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("unitSetting");
                    jSONArray.put(0, a((JSONObject) jSONArray.get(0), (JSONObject) jSONObject2.getJSONArray("unitSetting").get(0)));
                    jSONObject.put(next, jSONArray);
                } else {
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            }
        }
        return jSONObject;
    }

    public void a(String str, String str2, String str3) {
        String strN = AbstractC3879d.n(str, "_", str2);
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(strN, str3);
        f27604d.put(strN, l.l(str3));
    }
}
