package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f13760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f13761d;

    private c7(String str, List list, String str2, Set set) {
        this.f13758a = str;
        this.f13759b = list;
        this.f13760c = str2;
        this.f13761d = set;
    }

    public static c7 a(c8 c8Var, f7 f7Var, com.applovin.impl.sdk.k kVar) {
        try {
            String str = (String) c8Var.a().get("vendor");
            c8 c8VarB = c8Var.b("VerificationParameters");
            String strD = c8VarB != null ? c8VarB.d() : null;
            List listA = c8Var.a("JavaScriptResource");
            ArrayList arrayList = new ArrayList(listA.size());
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                i7 i7VarA = i7.a((c8) it.next(), kVar);
                if (i7VarA != null) {
                    arrayList.add(i7VarA);
                }
            }
            HashMap map = new HashMap();
            n7.a(c8Var, map, f7Var, kVar);
            return new c7(str, arrayList, strD, (Set) map.get("verificationNotExecuted"));
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastAdVerification", "Error occurred while initializing", th);
            }
            kVar.E().a("VastAdVerification", th);
            return null;
        }
    }

    public Set b() {
        return this.f13761d;
    }

    public List c() {
        return this.f13759b;
    }

    public String d() {
        return this.f13758a;
    }

    public String e() {
        return this.f13760c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c7 c7Var = (c7) obj;
        String str = this.f13758a;
        if (str == null ? c7Var.f13758a != null : !str.equals(c7Var.f13758a)) {
            return false;
        }
        List list = this.f13759b;
        if (list == null ? c7Var.f13759b != null : !list.equals(c7Var.f13759b)) {
            return false;
        }
        String str2 = this.f13760c;
        if (str2 == null ? c7Var.f13760c != null : !str2.equals(c7Var.f13760c)) {
            return false;
        }
        Set set = this.f13761d;
        Set set2 = c7Var.f13761d;
        return set != null ? set.equals(set2) : set2 == null;
    }

    public int hashCode() {
        String str = this.f13758a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List list = this.f13759b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f13760c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Set set = this.f13761d;
        return iHashCode3 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "VastAdVerification{vendorId='" + this.f13758a + "'javascriptResources='" + this.f13759b + "'verificationParameters='" + this.f13760c + "'errorEventTrackers='" + this.f13761d + "'}";
    }

    public static c7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "vendor_id", null);
        JSONArray jSONArrayU = Z1.a.u("javascript_resources", jSONObject);
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            i7 i7VarA = i7.a(JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null), kVar);
            if (i7VarA != null) {
                arrayList.add(i7VarA);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "verification_parameters", null);
        JSONArray jSONArrayU2 = Z1.a.u("error_event_trackers", jSONObject);
        HashSet hashSet = new HashSet();
        for (int i9 = 0; i9 < jSONArrayU2.length(); i9++) {
            l7 l7VarA = l7.a(JsonUtils.getJSONObject(jSONArrayU2, i9, (JSONObject) null), kVar);
            if (l7VarA != null) {
                hashSet.add(l7VarA);
            }
        }
        return new c7(string, arrayList, string2, hashSet);
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "vendor_id", this.f13758a);
        if (this.f13759b != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f13759b.iterator();
            while (it.hasNext()) {
                jSONArray.put(((i7) it.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "javascript_resources", jSONArray);
        }
        JsonUtils.putString(jSONObject, "verification_parameters", this.f13760c);
        if (this.f13761d != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.f13761d.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((l7) it2.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_event_trackers", jSONArray2);
        }
        return jSONObject;
    }
}
