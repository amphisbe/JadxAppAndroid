package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f20984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f20985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f20986e;

    public a(b.InterfaceC0190b interfaceC0190b, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(interfaceC0190b);
        this.f20984c = new HashSet<>(hashSet);
        this.f20985d = jSONObject;
        this.f20986e = j;
    }
}
