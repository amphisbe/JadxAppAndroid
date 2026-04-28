package com.iab.omid.library.applovin.walking;

import com.iab.omid.library.applovin.walking.async.b;
import com.iab.omid.library.applovin.walking.async.d;
import com.iab.omid.library.applovin.walking.async.e;
import com.iab.omid.library.applovin.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b implements b.InterfaceC0186b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f20869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.applovin.walking.async.c f20870b;

    public b(com.iab.omid.library.applovin.walking.async.c cVar) {
        this.f20870b = cVar;
    }

    @Override // com.iab.omid.library.applovin.walking.async.b.InterfaceC0186b
    public JSONObject a() {
        return this.f20869a;
    }

    public void b() {
        this.f20870b.b(new d(this));
    }

    @Override // com.iab.omid.library.applovin.walking.async.b.InterfaceC0186b
    public void a(JSONObject jSONObject) {
        this.f20869a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f20870b.b(new f(this, hashSet, jSONObject, j));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f20870b.b(new e(this, hashSet, jSONObject, j));
    }
}
