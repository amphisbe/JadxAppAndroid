package com.mbridge.msdk.tracker;

import com.mbridge.msdk.tracker.network.t;
import com.mbridge.msdk.tracker.network.v;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class v<T> extends com.mbridge.msdk.tracker.network.t<T> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private com.mbridge.msdk.tracker.network.e f29045A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Map<String, String> f29046w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private t.a f29047x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private v.b<T> f29048y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private w f29049z;

    public v(String str, int i7) {
        super(i7, str);
    }

    public v.b<T> C() {
        return this.f29048y;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public boolean a() {
        return false;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public Map<String, String> f() {
        return Z1.a.r(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/x-www-form-urlencoded", "Charset", "UTF-8");
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public Map<String, String> i() {
        return this.f29046w;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public t.a l() {
        return this.f29047x;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public com.mbridge.msdk.tracker.network.x o() {
        if (y.b(this.f29045A)) {
            this.f29045A = new com.mbridge.msdk.tracker.network.e(30000, 0);
        }
        return this.f29045A;
    }

    public v(String str, int i7, int i9) {
        super(i7, str, i9);
    }

    public void a(w wVar) {
        this.f29049z = wVar;
    }

    public void a(t.a aVar) {
        this.f29047x = aVar;
    }

    public void a(Map<String, String> map) {
        this.f29046w = map;
    }

    public void a(v.b<T> bVar) {
        this.f29048y = bVar;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public com.mbridge.msdk.tracker.network.v<T> a(com.mbridge.msdk.tracker.network.q qVar) {
        return this.f29049z.a(qVar);
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public void a(T t10) {
        v.b<T> bVarC = C();
        this.f29048y = bVarC;
        if (bVarC != null) {
            bVarC.a(t10);
        }
    }
}
