package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.z;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f28323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okio.e f28324c;

    public h(String str, long j, com.mbridge.msdk.thrid.okio.e eVar) {
        this.f28322a = str;
        this.f28323b = j;
        this.f28324c = eVar;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.z
    public long h() {
        return this.f28323b;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.z
    public com.mbridge.msdk.thrid.okio.e k() {
        return this.f28324c;
    }
}
