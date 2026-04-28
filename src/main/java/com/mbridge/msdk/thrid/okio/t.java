package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f28774d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f28775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f28776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f28777c;

    public static class a extends t {
        @Override // com.mbridge.msdk.thrid.okio.t
        public t a(long j) {
            return this;
        }

        @Override // com.mbridge.msdk.thrid.okio.t
        public void e() throws IOException {
        }

        @Override // com.mbridge.msdk.thrid.okio.t
        public t a(long j, TimeUnit timeUnit) {
            return this;
        }
    }

    public t a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "timeout < 0: "));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.f28777c = timeUnit.toNanos(j);
        return this;
    }

    public t b() {
        this.f28777c = 0L;
        return this;
    }

    public long c() {
        if (this.f28775a) {
            return this.f28776b;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean d() {
        return this.f28775a;
    }

    public void e() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f28775a && this.f28776b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long f() {
        return this.f28777c;
    }

    public t a(long j) {
        this.f28775a = true;
        this.f28776b = j;
        return this;
    }

    public t a() {
        this.f28775a = false;
        return this;
    }
}
