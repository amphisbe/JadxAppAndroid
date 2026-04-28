package com.mbridge.msdk.thrid.okhttp;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x {

    public static class a extends x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f28693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f28694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28695c;

        public a(s sVar, int i7, byte[] bArr, int i9) {
            this.f28693a = i7;
            this.f28694b = bArr;
            this.f28695c = i9;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.x
        public long a() {
            return this.f28693a;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.x
        public s b() {
            return null;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.x
        public void a(com.mbridge.msdk.thrid.okio.d dVar) throws IOException {
            dVar.write(this.f28694b, this.f28695c, this.f28693a);
        }
    }

    public static x a(s sVar, byte[] bArr) {
        return a(sVar, bArr, 0, bArr.length);
    }

    public abstract long a() throws IOException;

    public abstract void a(com.mbridge.msdk.thrid.okio.d dVar) throws IOException;

    public abstract s b();

    public static x a(s sVar, byte[] bArr, int i7, int i9) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(bArr.length, i7, i9);
        return new a(sVar, i9, bArr, i7);
    }
}
