package com.bytedance.bdtracker;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.l0;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.vungle.ads.internal.ConfigManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class s1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f17922l = {"channel", "package", "app_version"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f17923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f17924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q1 f17925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile JSONObject f17926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17927e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f17929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q4 f17930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f17931i;

    @Deprecated
    public boolean k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<l1> f17928f = new HashSet(32);
    public int j = 0;

    public class a implements EventBus.DataFetcher {
        public a() {
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("appId", s1.this.f17931i.f17470m);
                jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, s1.this.f17926d.optString("device_id", ""));
                jSONObject.put("bdDid", s1.this.c());
                jSONObject.put("ssid", s1.this.i());
                jSONObject.put("installId", s1.this.f());
                jSONObject.put("uuid", s1.this.k());
                jSONObject.put("uuidType", s1.this.l());
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public s1(d dVar, Context context, q1 q1Var) {
        this.k = false;
        this.f17931i = dVar;
        this.f17924b = context;
        this.f17925c = q1Var;
        SharedPreferences sharedPreferences = q1Var.f17884f;
        this.f17929g = sharedPreferences;
        this.f17926d = new JSONObject();
        this.f17930h = dVar.f17463d.a(dVar, context, q1Var);
        this.k = sharedPreferences.getBoolean("forbid_report_phone_detail_info", false);
        boolean z3 = q1Var.f17884f.getBoolean("is_first_app_launch", true);
        String userUniqueId = q1Var.f17881c.getUserUniqueId();
        String userUniqueIdType = q1Var.f17881c.getUserUniqueIdType();
        if (l0.b.d(userUniqueId) && z3) {
            h(userUniqueId);
        }
        if (l0.b.d(userUniqueIdType) && z3) {
            i(userUniqueIdType);
        }
        if (z3) {
            q1Var.f17884f.edit().putBoolean("is_first_app_launch", false).apply();
        }
    }

    public final String a(Set<String> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public void b(String str) {
        q4 q4Var = this.f17930h;
        if (q4Var instanceof m4) {
            m4 m4Var = (m4) q4Var;
            Context context = this.f17924b;
            IAppLogLogger iAppLogLogger = m4Var.f17765e.f17455D;
            List<String> list = m4Var.f17767g;
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("DeviceParamsProvider#clearDidAndIid clearKey=", str, " sDeviceId=");
            sbK.append(m4.j);
            iAppLogLogger.debug(list, sbK.toString(), new Object[0]);
            if (!TextUtils.isEmpty(str)) {
                m4.j = null;
                String strL = Z1.a.l("clear_key_prefix", str);
                SharedPreferences sharedPreferencesA = f4.a(context, m4Var.f17766f.f17881c.getSpName(), 0);
                if (sharedPreferencesA.getBoolean(strL, false)) {
                    m4Var.f17765e.f17455D.debug(m4Var.f17767g, "clearKey:{} is already cleared", str);
                } else {
                    SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                    editorEdit.putBoolean(strL, true);
                    if (sharedPreferencesA.contains("device_id")) {
                        editorEdit.remove("device_id");
                    }
                    if (sharedPreferencesA.contains("install_id")) {
                        editorEdit.remove("install_id");
                    }
                    editorEdit.apply();
                    m4Var.f17762b.a("device_id");
                    m4Var.f17765e.f17455D.debug(m4Var.f17767g, "clearKey:{} installId and deviceId finish", str);
                }
            }
        }
        this.f17925c.f17884f.edit().remove("device_token").apply();
    }

    public final Set<String> c(String str) {
        String[] strArrSplit;
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(",")) != null && strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2)) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    public void d(String str) {
        JSONObject jSONObjectD;
        if (TextUtils.isEmpty(str) || (jSONObjectD = d()) == null || !jSONObjectD.has(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        l0.b.a(jSONObject, jSONObjectD);
        jSONObject.remove(str);
        b(jSONObject);
    }

    public JSONObject e() {
        if (this.f17923a) {
            return this.f17926d;
        }
        return null;
    }

    public String f() {
        return this.f17926d.optString("install_id", "");
    }

    public boolean g(String str) {
        if (!a("ssid", (Object) str)) {
            return false;
        }
        this.f17929g.edit().putString(this.f17925c.e(), str).apply();
        return true;
    }

    public int h() {
        if (p()) {
            return this.f17929g.getInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, 0) == this.f17926d.optInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, -1) ? 1 : 2;
        }
        return 0;
    }

    public String i() {
        if (this.f17923a) {
            return this.f17926d.optString("ssid", "");
        }
        q1 q1Var = this.f17925c;
        return q1Var != null ? q1Var.f17884f.getString(q1Var.e(), "") : "";
    }

    public String j() {
        return this.f17926d.optString("udid", "");
    }

    public String k() {
        if (this.f17923a) {
            return this.f17926d.optString("user_unique_id", "");
        }
        q1 q1Var = this.f17925c;
        return q1Var != null ? q1Var.f() : "";
    }

    public String l() {
        return this.f17926d.optString("user_unique_id_type", this.f17925c.f17882d.getString("user_unique_id_type", null));
    }

    public int m() {
        int iOptInt = this.f17923a ? this.f17926d.optInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, -1) : t4.a(this.f17924b);
        for (int i7 = 0; i7 < 3 && iOptInt == -1; i7++) {
            iOptInt = this.f17923a ? this.f17926d.optInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, -1) : t4.a(this.f17924b);
        }
        return iOptInt;
    }

    public String n() {
        String strOptString = this.f17923a ? this.f17926d.optString("app_version") : t4.b(this.f17924b);
        for (int i7 = 0; i7 < 3 && TextUtils.isEmpty(strOptString); i7++) {
            strOptString = this.f17923a ? this.f17926d.optString("app_version") : t4.b(this.f17924b);
        }
        return strOptString;
    }

    public boolean o() {
        return this.f17927e;
    }

    public boolean p() {
        JSONObject jSONObject = this.f17926d;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("device_id", "");
            String strOptString2 = jSONObject.optString("install_id", "");
            String strOptString3 = jSONObject.optString("bd_did", "");
            if ((l0.b.a(strOptString) || l0.b.a(strOptString3)) && l0.b.a(strOptString2)) {
                return true;
            }
        }
        return false;
    }

    public boolean q() {
        e1 e1Var;
        this.f17928f.add(new m1(this.f17931i, this.f17925c));
        this.f17928f.add(new p1(this.f17931i, this.f17924b, this.f17925c));
        this.f17928f.add(new w1(this.f17931i, this.f17924b));
        this.f17928f.add(new y1(this.f17924b));
        Set<l1> set = this.f17928f;
        if (this.f17931i.getInitConfig() != null) {
            this.f17931i.getInitConfig().getSensitiveInfoProvider();
        }
        set.add(new d2());
        this.f17928f.add(new z1(this.f17924b));
        this.f17928f.add(new b2(this.f17931i, this.f17924b, this.f17925c));
        this.f17928f.add(new c2());
        this.f17928f.add(new e2(this.f17924b, this.f17925c, this));
        this.f17928f.add(new f2(this.f17931i, this.f17924b));
        this.f17928f.add(new g2(this.f17924b));
        this.f17928f.add(new u1(this.f17924b, this.f17925c, this));
        this.f17928f.add(new a2(this.f17924b, this.f17925c));
        this.f17928f.add(new o1(this.f17925c));
        this.f17928f.add(new j1(this.f17924b));
        this.f17928f.add(new n1(this.f17931i));
        this.f17928f.add(new x1(this.f17924b, this.f17925c));
        JSONObject jSONObject = this.f17926d;
        JSONObject jSONObject2 = new JSONObject();
        l0.b.a(jSONObject2, jSONObject);
        int i7 = 0;
        int i9 = 0;
        boolean z3 = true;
        for (l1 l1Var : this.f17928f) {
            if (this.f17925c.f17881c.getLoaderFilters().contains(l1Var.a())) {
                IAppLogLogger iAppLogLogger = this.f17931i.f17455D;
                StringBuilder sbA = com.bytedance.bdtracker.a.a("Filter ");
                sbA.append(l1Var.a());
                sbA.append(" Loader");
                iAppLogLogger.debug(sbA.toString(), new Object[0]);
            } else {
                if (!l1Var.f17745a || l1Var.f17747c || (!this.f17925c.h() && l1Var.f17748d)) {
                    try {
                        l1Var.f17745a = l1Var.a(jSONObject2);
                    } catch (SecurityException e2) {
                        if (!l1Var.f17746b) {
                            i7++;
                            IAppLogLogger iAppLogLogger2 = this.f17931i.f17455D;
                            List<String> listSingletonList = Collections.singletonList("DeviceManager");
                            StringBuilder sbA2 = com.bytedance.bdtracker.a.a("loadHeader mCountPermission: ");
                            sbA2.append(this.j);
                            iAppLogLogger2.warn(listSingletonList, sbA2.toString(), e2);
                            if (!l1Var.f17745a && this.j > 10) {
                                l1Var.f17745a = true;
                            }
                        }
                    } catch (JSONException e10) {
                        this.f17931i.f17455D.error("loader load error", e10, new Object[0]);
                    }
                    if (!l1Var.f17745a && !l1Var.f17746b) {
                        i9++;
                    }
                }
                this.f17931i.f17455D.debug(Collections.singletonList("DeviceManager"), "Loader:{} is ready:{}", l1Var.a(), Boolean.valueOf(l1Var.f17745a));
                z3 &= l1Var.f17745a || l1Var.f17746b;
            }
        }
        if (z3) {
            for (String str : f17922l) {
                boolean zIsEmpty = TextUtils.isEmpty(jSONObject2.optString(str));
                z3 &= !zIsEmpty;
                if (zIsEmpty) {
                    this.f17931i.f17455D.warn(Collections.singletonList("DeviceManager"), AbstractC4549a.g("Key ", str, " is empty!"), new Object[0]);
                }
            }
        }
        synchronized (this) {
            try {
                JSONObject jSONObject3 = this.f17926d;
                this.f17926d = jSONObject2;
                LogUtils.sendJsonFetcher("set_header", new t1(this, jSONObject2));
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    a(next, jSONObject3.opt(next));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f17923a = z3;
        this.f17931i.f17455D.debug(Collections.singletonList("DeviceManager"), "Loader header ready:{}, permission count:{}, header:{}", Boolean.valueOf(this.f17923a), Integer.valueOf(this.j), this.f17926d);
        if (i7 > 0 && i7 == i9) {
            this.j++;
            if (h() != 0) {
                this.j += 10;
            }
        }
        if (this.f17923a && (e1Var = this.f17931i.f17482y) != null) {
            e1Var.onIdLoaded(c(), f(), i());
        }
        if (l0.b.d(i())) {
            LogUtils.sendJsonFetcher("local_did_load", new a());
        }
        return this.f17923a;
    }

    @Deprecated
    public boolean r() {
        return !this.k;
    }

    public static void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    public String c() {
        return this.f17926d.optString("bd_did", "");
    }

    public final JSONObject d() {
        if (this.f17923a) {
            return this.f17926d.optJSONObject("custom");
        }
        q1 q1Var = this.f17925c;
        if (q1Var != null) {
            try {
                return new JSONObject(q1Var.f17882d.getString("header_custom_info", null));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void e(String str) {
        if (a("ab_sdk_version", (Object) str)) {
            com.bytedance.bdtracker.a.a(this.f17925c.f17882d, "ab_sdk_version", str);
        }
    }

    public String g() {
        return this.f17926d.optString("openudid", "");
    }

    public final synchronized void a(String str) {
        String strOptString = this.f17926d.optString("ab_sdk_version");
        if (!TextUtils.isEmpty(strOptString)) {
            for (String str2 : strOptString.split(",")) {
                if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                    this.f17931i.f17455D.debug(Collections.singletonList("DeviceManager"), "addExposedVid ready added: " + strOptString, new Object[0]);
                    return;
                }
            }
            str = strOptString + "," + str;
        }
        e(str);
        a(str, this.f17925c.c());
    }

    public synchronized void f(String str) {
        Set<String> setC = c(this.f17925c.c());
        Set<String> setC2 = c(this.f17926d.optString("ab_sdk_version"));
        setC2.removeAll(setC);
        setC2.addAll(c(str));
        q1 q1Var = this.f17925c;
        q1Var.f17880b.f17455D.debug(Collections.singletonList(ConfigManager.TAG), "setExternalAbVersion:{}", str);
        com.bytedance.bdtracker.a.a(q1Var.f17882d, "external_ab_version", str);
        q1Var.f17886h = null;
        e(a(setC2));
    }

    public boolean h(String str) {
        if (!a("user_unique_id", (Object) str)) {
            return false;
        }
        this.f17925c.f17882d.edit().putString("user_unique_id", l0.b.a((Object) str)).apply();
        return true;
    }

    public final synchronized void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                this.f17931i.f17455D.warn("null abconfig", new Object[0]);
            } catch (Throwable th) {
                throw th;
            }
        }
        String strOptString = this.f17926d.optString("ab_sdk_version");
        if (!TextUtils.isEmpty(strOptString)) {
            Set<String> setC = c(strOptString);
            HashSet hashSet = new HashSet();
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next instanceof String) {
                        String str = next;
                        if (!TextUtils.isEmpty(str)) {
                            try {
                                hashSet.add(jSONObject.getJSONObject(str).optString("vid"));
                            } catch (JSONException e2) {
                                this.f17931i.f17455D.error(Collections.singletonList("DeviceManager"), "JSON handle failed", e2, new Object[0]);
                            }
                        }
                    }
                }
            }
            String strC = this.f17925c.c();
            hashSet.addAll(c(strC));
            setC.retainAll(hashSet);
            String strA = a(setC);
            e(strA);
            if (!TextUtils.equals(strOptString, strA)) {
                a(strA, strC);
            }
        }
    }

    public void i(String str) {
        if (a("user_unique_id_type", (Object) str)) {
            com.bytedance.bdtracker.a.a(this.f17925c.f17882d, "user_unique_id_type", str);
        }
    }

    public String a() {
        if (this.f17923a) {
            return this.f17926d.optString("ab_sdk_version", "");
        }
        q1 q1Var = this.f17925c;
        return q1Var != null ? q1Var.f17882d.getString("ab_sdk_version", "") : "";
    }

    public <T> T a(String str, T t10, Class<T> cls) {
        return (T) this.f17931i.j.a(this.f17926d, str, t10, cls);
    }

    public final void a(String str, String str2) {
        if (this.f17925c.g() && this.f17925c.f17881c.isAbEnable()) {
            Set<String> setC = c(str);
            setC.removeAll(c(str2));
            e1 e1Var = this.f17931i.f17482y;
            if (e1Var != null) {
                e1Var.onAbVidsChange(a(setC), str2);
            }
        }
    }

    public synchronized boolean a(JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, String str6) {
        boolean z3;
        boolean z7;
        this.f17931i.f17455D.debug(Collections.singletonList("DeviceManager"), "saveRegisterInfo -> uuid:" + str + ", did:" + str2 + ", iid:" + str3 + ", ssid:" + str4 + ", did:" + str5 + ", cd:" + str6 + ", response:{}", jSONObject);
        if (!l0.b.a(k(), str)) {
            this.f17931i.f17455D.debug(1, "saveRegisterInfo interrupted for uuid is changed", new Object[0]);
            return true;
        }
        this.f17927e = jSONObject.optInt("new_user", 0) > 0;
        String strOptString = jSONObject.optString("device_token", "");
        boolean zA = l0.b.a(str2);
        boolean zA2 = l0.b.a(str3);
        boolean zA3 = l0.b.a(str5);
        boolean zA4 = l0.b.a(str6);
        try {
            boolean zA5 = l0.b.a(str4);
            int i7 = this.f17929g.getInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, 0);
            int iOptInt = this.f17926d.optInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, 0);
            SharedPreferences.Editor editorEdit = this.f17929g.edit();
            if (i7 != iOptInt) {
                editorEdit.putInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, iOptInt);
            }
            String string = this.f17929g.getString("channel", "");
            String strOptString2 = this.f17926d.optString("channel", "");
            if (!TextUtils.equals(string, strOptString2)) {
                editorEdit.putString("channel", strOptString2);
            }
            editorEdit.putString("device_token", strOptString);
            if ((zA || (zA3 && zA4)) && zA2) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                editorEdit.putLong("register_time", jCurrentTimeMillis);
                a("register_time", Long.valueOf(jCurrentTimeMillis));
            } else if (!zA && (!zA3 || !zA4)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("response", jSONObject);
                this.f17931i.onEventV3("tt_fetch_did_error", jSONObject2, 0);
            }
            String strB = ((m4) this.f17930h).b();
            String string2 = this.f17929g.getString("bd_did", null);
            this.f17931i.f17455D.debug(Collections.singletonList("DeviceManager"), "device: od=" + strB + " nd=" + str2 + " ck=" + zA, new Object[0]);
            if (zA) {
                if (str2.equals(this.f17926d.optString("device_id"))) {
                    z7 = false;
                } else {
                    JSONObject jSONObject3 = this.f17926d;
                    JSONObject jSONObject4 = new JSONObject();
                    l0.b.a(jSONObject4, jSONObject3);
                    jSONObject4.put("device_id", str2);
                    this.f17926d = jSONObject4;
                    LogUtils.sendJsonFetcher("set_header", new t1(this, jSONObject4));
                    ((m4) this.f17930h).b(str2);
                    z7 = true;
                }
                if (!str2.equals(strB)) {
                    z7 = true;
                }
            } else {
                z7 = false;
            }
            if (zA3 && a("bd_did", (Object) str5)) {
                editorEdit.putString("bd_did", str5);
                z7 = true;
            }
            String strOptString3 = this.f17926d.optString("install_id", "");
            if (zA2 && a("install_id", (Object) str3)) {
                editorEdit.putString("install_id", str3);
                z7 = true;
            }
            String strOptString4 = this.f17926d.optString("ssid", "");
            boolean z10 = (zA5 && g(str4)) ? true : z7;
            e1 e1Var = this.f17931i.f17482y;
            if (e1Var != null) {
                e1Var.onRemoteIdGet(z10, string2, str5, strOptString3, str3, strOptString4, str4);
            }
            editorEdit.apply();
            z3 = false;
        } catch (Throwable th) {
            z3 = false;
            this.f17931i.f17455D.error(Collections.singletonList("DeviceManager"), "JSON handle failed", th, new Object[0]);
        }
        return ((zA || (zA3 && zA4)) && zA2) ? true : z3;
    }

    public String b() {
        return this.f17925c.f17881c.getAid();
    }

    public final void b(JSONObject jSONObject) {
        if (a("custom", jSONObject)) {
            this.f17925c.f17882d.edit().putString("header_custom_info", jSONObject != null ? jSONObject.toString() : "").apply();
        }
    }

    public void a(JSONObject jSONObject) {
        q1 q1Var = this.f17925c;
        q1Var.f17880b.f17455D.debug(Collections.singletonList(ConfigManager.TAG), "setAbConfig:{}", jSONObject);
        com.bytedance.bdtracker.a.a(q1Var.f17882d, "ab_configure", jSONObject == null ? "" : jSONObject.toString());
        q1Var.f17885g = null;
        LogUtils.sendJsonFetcher("set_abconfig", new r1(q1Var, jSONObject));
        c(jSONObject);
    }

    public void a(HashMap<String, Object> map) {
        JSONObject jSONObject;
        if (map == null || map.isEmpty()) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            JSONObject jSONObjectD = d();
            if (jSONObjectD != null) {
                l0.b.a(jSONObject, jSONObjectD);
            }
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (Throwable th) {
                this.f17931i.f17455D.error(Collections.singletonList("DeviceManager"), "Set custom header failed", th, new Object[0]);
            }
        }
        b(jSONObject);
    }

    public final boolean a(String str, Object obj) {
        Object objOpt = this.f17926d.opt(str);
        if (l0.b.b(obj, objOpt)) {
            return false;
        }
        synchronized (this) {
            try {
                JSONObject jSONObject = this.f17926d;
                JSONObject jSONObject2 = new JSONObject();
                l0.b.a(jSONObject2, jSONObject);
                jSONObject2.put(str, obj);
                this.f17926d = jSONObject2;
                LogUtils.sendJsonFetcher("set_header", new t1(this, jSONObject2));
            } catch (JSONException e2) {
                this.f17931i.f17455D.error(Collections.singletonList("DeviceManager"), "Update header:{} to value:{} failed", e2, str, obj);
            }
        }
        this.f17931i.f17455D.debug(Collections.singletonList("DeviceManager"), "Update header:{} from old:{} to new value:{}", str, objOpt, obj);
        return true;
    }
}
