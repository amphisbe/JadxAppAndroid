package com.applovin.impl;

import com.applovin.impl.g5;
import com.applovin.impl.i5;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1084a0 implements i5.b, g5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f13498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C1130y f13499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f13500d;

    /* JADX INFO: renamed from: com.applovin.impl.a0$a */
    public interface a {
        void a(b bVar, String str);

        void a(C1130y c1130y, String str);
    }

    /* JADX INFO: renamed from: com.applovin.impl.a0$b */
    public enum b {
        APP_DETAILS_NOT_FOUND,
        INVALID_DEVELOPER_URI,
        APPADSTXT_NOT_FOUND,
        MISSING_APPLOVIN_ENTRIES,
        MISSING_NON_APPLOVIN_ENTRIES
    }

    public C1084a0(com.applovin.impl.sdk.k kVar, a aVar) {
        this.f13497a = kVar;
        this.f13498b = aVar;
    }

    public void a() {
        C1130y c1130y = this.f13499c;
        if (c1130y != null) {
            this.f13498b.a(c1130y, this.f13500d);
        } else {
            this.f13497a.q0().a(new i5(this.f13497a, this));
        }
    }

    @Override // com.applovin.impl.i5.b
    public void a(String str) {
        this.f13497a.q0().a(new g5(this.f13497a, str, this));
    }

    @Override // com.applovin.impl.i5.b
    public void a(b bVar) {
        this.f13498b.a(bVar, (String) null);
    }

    @Override // com.applovin.impl.g5.b
    public void a(String str, String str2) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 1;
        for (String str3 : str.split("\n")) {
            String strTrim = str3.split("#", 2)[0].trim();
            if (StringUtils.isValidString(strTrim)) {
                C1132z c1132z = new C1132z(strTrim, i7);
                if (c1132z.h()) {
                    String strB = c1132z.b();
                    List arrayList2 = map.containsKey(strB) ? (List) map.get(strB) : new ArrayList();
                    if (arrayList2 != null) {
                        arrayList2.add(c1132z);
                        map.put(strB, arrayList2);
                    }
                } else {
                    arrayList.add(c1132z);
                }
            }
            i7++;
        }
        this.f13499c = new C1130y(map, arrayList);
        this.f13500d = str2;
        this.f13497a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13497a.O().a("AppAdsTxtService", "app-ads.txt fetched: " + this.f13499c);
        }
        this.f13498b.a(this.f13499c, str2);
    }

    @Override // com.applovin.impl.g5.b
    public void a(b bVar, String str) {
        this.f13498b.a(bVar, str);
    }
}
