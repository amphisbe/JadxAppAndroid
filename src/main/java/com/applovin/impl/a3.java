package com.applovin.impl;

import android.os.Bundle;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f13512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f13513b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f13515d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f13517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v4 f13518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final v4 f13519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f13520i;
    private String j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f13514c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Object f13516e = new Object();

    public a3(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (jSONObject2 == null) {
            throw new IllegalArgumentException("No full response specified");
        }
        if (jSONObject == null) {
            throw new IllegalArgumentException("No ad object specified");
        }
        this.f13512a = kVar;
        if (((Boolean) kVar.a(l4.f14433Y5)).booleanValue()) {
            this.f13518g = new v4(jSONObject2);
            this.f13519h = new v4(jSONObject);
            this.f13513b = null;
            this.f13515d = null;
        } else {
            this.f13513b = jSONObject2;
            this.f13515d = jSONObject;
            this.f13518g = null;
            this.f13519h = null;
        }
        this.f13517f = map;
    }

    private int j() {
        return a("mute_state", b("mute_state", ((Integer) this.f13512a.a(g3.z7)).intValue()));
    }

    public JSONObject a() {
        JSONObject jSONObject;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a();
        }
        synchronized (this.f13516e) {
            jSONObject = this.f13515d;
        }
        return jSONObject;
    }

    public Boolean b(String str, Boolean bool) {
        Boolean bool2;
        v4 v4Var = this.f13518g;
        if (v4Var != null) {
            return v4Var.a(str, bool);
        }
        synchronized (this.f13514c) {
            bool2 = JsonUtils.getBoolean(this.f13513b, str, bool);
        }
        return bool2;
    }

    public boolean c(String str) {
        boolean zHas;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a(str);
        }
        synchronized (this.f13516e) {
            zHas = this.f13515d.has(str);
        }
        return zHas;
    }

    public boolean d(String str) {
        boolean zHas;
        v4 v4Var = this.f13518g;
        if (v4Var != null) {
            return v4Var.a(str);
        }
        synchronized (this.f13514c) {
            zHas = this.f13513b.has(str);
        }
        return zHas;
    }

    public Object e(String str) {
        Object objOpt;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.b(str);
        }
        synchronized (this.f13516e) {
            objOpt = this.f13515d.opt(str);
        }
        return objOpt;
    }

    public Bundle f() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), l());
    }

    public JSONObject g() {
        JSONObject jSONObject;
        v4 v4Var = this.f13518g;
        if (v4Var != null) {
            return v4Var.a();
        }
        synchronized (this.f13514c) {
            jSONObject = this.f13513b;
        }
        return jSONObject;
    }

    public String getAdUnitId() {
        return b("ad_unit_id", "");
    }

    public String getPlacement() {
        return this.f13520i;
    }

    public Map i() {
        return this.f13517f;
    }

    public String k() {
        return c().split("_")[0];
    }

    public Bundle l() {
        Bundle bundle;
        if (e("server_parameters") instanceof JSONObject) {
            v4 v4Var = this.f13519h;
            bundle = v4Var != null ? (Bundle) v4Var.a(new A(0)) : JsonUtils.toBundle(a("server_parameters", (JSONObject) null));
        } else {
            bundle = new Bundle();
        }
        int iJ = j();
        if (iJ != -1) {
            if (iJ == 2) {
                bundle.putBoolean("is_muted", this.f13512a.n0().isMuted());
            } else {
                bundle.putBoolean("is_muted", iJ == 0);
            }
        }
        if (!bundle.containsKey("amount")) {
            bundle.putLong("amount", b("amount", 0L));
        }
        if (!bundle.containsKey("currency")) {
            bundle.putString("currency", b("currency", ""));
        }
        return bundle;
    }

    public long m() {
        return a("adapter_timeout_ms", ((Long) this.f13512a.a(g3.f13970U6)).longValue());
    }

    public Boolean n() {
        String str = this.f13512a.n0().getExtraParameters().get("huc");
        return StringUtils.isValidString(str) ? Boolean.valueOf(str) : c("huc") ? a("huc", Boolean.FALSE) : b("huc", (Boolean) null);
    }

    public Boolean o() {
        String str = this.f13512a.n0().getExtraParameters().get("dns");
        return StringUtils.isValidString(str) ? Boolean.valueOf(str) : c("dns") ? a("dns", Boolean.FALSE) : b("dns", (Boolean) null);
    }

    public boolean p() {
        return a("is_testing", Boolean.FALSE).booleanValue();
    }

    public boolean q() {
        return a("reinitialize_if_init_fails", Boolean.FALSE).booleanValue();
    }

    public boolean r() {
        return a("run_on_ui_thread", Boolean.TRUE).booleanValue();
    }

    public boolean s() {
        return a("eagerly_initialize", Boolean.TRUE).booleanValue();
    }

    public String toString() {
        return "MediationAdapterSpec{adapterClass='" + b() + "', adapterName='" + c() + "', isTesting=" + p() + '}';
    }

    public void f(String str) {
        this.j = str;
    }

    public long h() {
        return a("init_completion_delay_ms", -1L);
    }

    public Boolean a(String str, Boolean bool) {
        Boolean bool2;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a(str, bool);
        }
        synchronized (this.f13516e) {
            bool2 = JsonUtils.getBoolean(this.f13515d, str, bool);
        }
        return bool2;
    }

    public int b(String str, int i7) {
        int i9;
        v4 v4Var = this.f13518g;
        if (v4Var != null) {
            return v4Var.a(str, i7);
        }
        synchronized (this.f13514c) {
            i9 = JsonUtils.getInt(this.f13513b, str, i7);
        }
        return i9;
    }

    public void c(String str, int i7) {
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            v4Var.b(str, i7);
            return;
        }
        synchronized (this.f13516e) {
            JsonUtils.putInt(this.f13515d, str, i7);
        }
    }

    public String d() {
        if (c("consent_string")) {
            return a("consent_string", (String) null);
        }
        if (d("consent_string")) {
            return b("consent_string", (String) null);
        }
        return this.f13512a.r0().j();
    }

    public String e() {
        return this.j;
    }

    public void g(String str) {
        this.f13520i = str;
    }

    public float a(String str, float f5) {
        float f10;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a(str, f5);
        }
        synchronized (this.f13516e) {
            f10 = JsonUtils.getFloat(this.f13515d, str, f5);
        }
        return f10;
    }

    public JSONArray b(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        v4 v4Var = this.f13518g;
        if (v4Var != null) {
            return v4Var.a(str, jSONArray);
        }
        synchronized (this.f13514c) {
            jSONArray2 = JsonUtils.getJSONArray(this.f13513b, str, jSONArray);
        }
        return jSONArray2;
    }

    public void c(String str, long j) {
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            v4Var.b(str, j);
            return;
        }
        synchronized (this.f13516e) {
            JsonUtils.putLong(this.f13515d, str, j);
        }
    }

    public int a(String str, int i7) {
        int i9;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a(str, i7);
        }
        synchronized (this.f13516e) {
            i9 = JsonUtils.getInt(this.f13515d, str, i7);
        }
        return i9;
    }

    public long b(String str, long j) {
        long j9;
        v4 v4Var = this.f13518g;
        if (v4Var != null) {
            return v4Var.a(str, j);
        }
        synchronized (this.f13514c) {
            j9 = JsonUtils.getLong(this.f13513b, str, j);
        }
        return j9;
    }

    public void c(String str, String str2) {
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            v4Var.b(str, str2);
            return;
        }
        synchronized (this.f13516e) {
            JsonUtils.putString(this.f13515d, str, str2);
        }
    }

    public JSONArray a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a(str, jSONArray);
        }
        synchronized (this.f13516e) {
            jSONArray2 = JsonUtils.getJSONArray(this.f13515d, str, jSONArray);
        }
        return jSONArray2;
    }

    public String b(String str, String str2) {
        String string;
        v4 v4Var = this.f13518g;
        if (v4Var != null) {
            return v4Var.a(str, str2);
        }
        synchronized (this.f13514c) {
            string = JsonUtils.getString(this.f13513b, str, str2);
        }
        return string;
    }

    public String c() {
        return a("name", (String) null);
    }

    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a(str, jSONObject);
        }
        synchronized (this.f13516e) {
            jSONObject2 = JsonUtils.getJSONObject(this.f13515d, str, jSONObject);
        }
        return jSONObject2;
    }

    public String b() {
        return a("class", (String) null);
    }

    public List b(String str) {
        List listOptList;
        List listOptList2;
        if (str != null) {
            v4 v4Var = this.f13518g;
            if (v4Var != null) {
                listOptList = v4Var.b(str, Collections.emptyList());
            } else {
                listOptList = JsonUtils.optList(b(str, new JSONArray()), Collections.emptyList());
            }
            v4 v4Var2 = this.f13519h;
            if (v4Var2 != null) {
                listOptList2 = v4Var2.b(str, Collections.emptyList());
            } else {
                listOptList2 = JsonUtils.optList(a(str, new JSONArray()), Collections.emptyList());
            }
            ArrayList arrayList = new ArrayList(listOptList2.size() + listOptList.size());
            arrayList.addAll(listOptList);
            arrayList.addAll(listOptList2);
            return arrayList;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public long a(String str, long j) {
        long j9;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a(str, j);
        }
        synchronized (this.f13516e) {
            j9 = JsonUtils.getLong(this.f13515d, str, j);
        }
        return j9;
    }

    public String a(String str, String str2) {
        String string;
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            return v4Var.a(str, str2);
        }
        synchronized (this.f13516e) {
            string = JsonUtils.getString(this.f13515d, str, str2);
        }
        return string;
    }

    public void a(String str, Object obj) {
        v4 v4Var = this.f13519h;
        if (v4Var != null) {
            v4Var.a(str, obj);
            return;
        }
        synchronized (this.f13516e) {
            JsonUtils.putObject(this.f13515d, str, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle a(v4 v4Var) {
        return JsonUtils.toBundle(v4Var.a("server_parameters", (JSONObject) null));
    }

    public String a(String str) {
        String strA = a(str, "");
        return StringUtils.isValidString(strA) ? strA : b(str, "");
    }
}
