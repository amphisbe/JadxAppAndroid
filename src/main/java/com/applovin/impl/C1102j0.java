package com.applovin.impl;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1102j0 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f14121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.applovin.impl.sdk.network.a f14122h;

    public C1102j0(String str, com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
        super("CommunicatorRequestTask", kVar, str);
        this.f14121g = str;
        this.f14122h = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f16225a.q0().a(new a(this.f14122h, this.f16225a, d()));
    }

    /* JADX INFO: renamed from: com.applovin.impl.j0$a */
    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z3) {
            super(aVar, kVar, z3);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, JSONObject jSONObject, int i7) {
            this.f16225a.u().a(C1102j0.this.f14121g, C1102j0.this.f14122h.f(), i7, jSONObject, null, true);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            this.f16225a.u().a(C1102j0.this.f14121g, C1102j0.this.f14122h.f(), i7, jSONObject, str2, false);
        }
    }
}
