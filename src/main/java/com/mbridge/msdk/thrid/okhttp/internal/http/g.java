package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<r> f28312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.internal.connection.g f28313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f28314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.internal.connection.c f28315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f28317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.d f28318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n f28319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f28320i;
    private final int j;
    private final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f28321l;

    public g(List<r> list, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c cVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar2, int i7, w wVar, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar, int i9, int i10, int i11) {
        this.f28312a = list;
        this.f28315d = cVar2;
        this.f28313b = gVar;
        this.f28314c = cVar;
        this.f28316e = i7;
        this.f28317f = wVar;
        this.f28318g = dVar;
        this.f28319h = nVar;
        this.f28320i = i9;
        this.j = i10;
        this.k = i11;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.r.a
    public int a() {
        return this.f28320i;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.r.a
    public int b() {
        return this.j;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.r.a
    public int c() {
        return this.k;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.r.a
    public w d() {
        return this.f28317f;
    }

    public com.mbridge.msdk.thrid.okhttp.d e() {
        return this.f28318g;
    }

    public com.mbridge.msdk.thrid.okhttp.g f() {
        return this.f28315d;
    }

    public n g() {
        return this.f28319h;
    }

    public c h() {
        return this.f28314c;
    }

    public com.mbridge.msdk.thrid.okhttp.internal.connection.g i() {
        return this.f28313b;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.r.a
    public y a(w wVar) throws IOException {
        return a(wVar, this.f28313b, this.f28314c, this.f28315d);
    }

    public y a(w wVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c cVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar2) throws IOException {
        if (this.f28316e < this.f28312a.size()) {
            this.f28321l++;
            if (this.f28314c != null && !this.f28315d.a(wVar.g())) {
                throw new IllegalStateException("network interceptor " + this.f28312a.get(this.f28316e - 1) + " must retain the same host and port");
            }
            if (this.f28314c != null && this.f28321l > 1) {
                throw new IllegalStateException("network interceptor " + this.f28312a.get(this.f28316e - 1) + " must call proceed() exactly once");
            }
            g gVar2 = new g(this.f28312a, gVar, cVar, cVar2, this.f28316e + 1, wVar, this.f28318g, this.f28319h, this.f28320i, this.j, this.k);
            r rVar = this.f28312a.get(this.f28316e);
            y yVarA = rVar.a(gVar2);
            if (cVar != null && this.f28316e + 1 < this.f28312a.size() && gVar2.f28321l != 1) {
                throw new IllegalStateException("network interceptor " + rVar + " must call proceed() exactly once");
            }
            if (yVarA != null) {
                if (yVarA.d() != null) {
                    return yVarA;
                }
                throw new IllegalStateException("interceptor " + rVar + " returned a response with no body");
            }
            throw new NullPointerException("interceptor " + rVar + " returned null");
        }
        throw new AssertionError();
    }
}
