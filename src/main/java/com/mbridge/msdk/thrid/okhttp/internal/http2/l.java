package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f28527a = new a();

    public static class a implements l {
        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.l
        public void a(int i7, b bVar) {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.l
        public boolean a(int i7, List<c> list) {
            return true;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.l
        public boolean a(int i7, List<c> list, boolean z3) {
            return true;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.l
        public boolean a(int i7, com.mbridge.msdk.thrid.okio.e eVar, int i9, boolean z3) throws IOException {
            eVar.skip(i9);
            return true;
        }
    }

    void a(int i7, b bVar);

    boolean a(int i7, com.mbridge.msdk.thrid.okio.e eVar, int i9, boolean z3) throws IOException;

    boolean a(int i7, List<c> list);

    boolean a(int i7, List<c> list, boolean z3);
}
