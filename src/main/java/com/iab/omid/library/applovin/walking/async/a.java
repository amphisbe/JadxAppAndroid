package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f20860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f20861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f20862e;

    public a(b.InterfaceC0186b interfaceC0186b, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(interfaceC0186b);
        this.f20860c = new HashSet<>(hashSet);
        this.f20861d = jSONObject;
        this.f20862e = j;
    }
}
