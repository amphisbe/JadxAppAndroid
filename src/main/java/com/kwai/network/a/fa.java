package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public class fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f22061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f22062b;

    public enum a {
        IO_ERROR,
        DECODING_ERROR,
        NETWORK_DENIED,
        OUT_OF_MEMORY,
        UNKNOWN
    }

    public fa(a aVar, Throwable th) {
        this.f22061a = aVar;
        this.f22062b = th;
    }

    public String toString() {
        return "FailReason{type=" + this.f22061a + ", cause=" + this.f22062b + '}';
    }
}
