package com.applovin.impl;

import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f15470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f15472c;

    public s6(com.applovin.impl.sdk.k kVar) {
        this.f15470a = kVar;
        n4 n4Var = n4.f15095G;
        this.f15471b = ((Boolean) kVar.a(n4Var, Boolean.FALSE)).booleanValue() || C1128x.a(com.applovin.impl.sdk.k.o()).a("applovin.sdk.is_test_environment") || AppLovinSdkUtils.isEmulator() || kVar.B().R();
        kVar.c(n4Var);
    }

    private void e() {
        com.applovin.impl.sdk.j jVarU = this.f15470a.u();
        if (this.f15471b) {
            jVarU.b(this.f15472c);
        } else {
            jVarU.a(this.f15472c);
        }
    }

    public void a(String str) {
        if (StringUtils.isValidString(str)) {
            a(Collections.singletonList(str));
        } else {
            a((List) null);
        }
    }

    public List b() {
        return this.f15472c;
    }

    public boolean c() {
        return this.f15471b;
    }

    public boolean d() {
        List list = this.f15472c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public void a(List list) {
        if (list == null && this.f15472c == null) {
            return;
        }
        if (list == null || !list.equals(this.f15472c)) {
            this.f15472c = list;
            e();
        }
    }

    public void a() {
        this.f15470a.b(n4.f15095G, Boolean.TRUE);
    }

    public void a(JSONObject jSONObject) {
        if (this.f15471b) {
            return;
        }
        JSONArray jSONArrayU = Z1.a.u("test_mode_idfas", jSONObject);
        com.applovin.impl.sdk.l lVarB = this.f15470a.B();
        boolean zR = lVarB.R();
        String strA = lVarB.f().a();
        l.b bVarE = lVarB.E();
        this.f15471b = zR || JsonUtils.containsCaseInsensitiveString(strA, jSONArrayU) || JsonUtils.containsCaseInsensitiveString(bVarE != null ? bVarE.f15784a : null, jSONArrayU);
    }
}
