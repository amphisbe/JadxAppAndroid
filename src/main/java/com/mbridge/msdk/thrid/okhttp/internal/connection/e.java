package com.mbridge.msdk.thrid.okhttp.internal.connection;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOException f28278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f28279b;

    public e(IOException iOException) {
        super(iOException);
        this.f28278a = iOException;
        this.f28279b = iOException;
    }

    public IOException a() {
        return this.f28278a;
    }

    public IOException b() {
        return this.f28279b;
    }

    public void a(IOException iOException) {
        com.mbridge.msdk.thrid.okhttp.internal.c.a((Throwable) this.f28278a, (Throwable) iOException);
        this.f28279b = iOException;
    }
}
