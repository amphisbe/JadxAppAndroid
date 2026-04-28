package com.mbridge.msdk.foundation.same.net.exception;

/* JADX INFO: loaded from: classes3.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.mbridge.msdk.foundation.same.net.toolbox.a f25571c;

    public a(int i7, com.mbridge.msdk.foundation.same.net.toolbox.a aVar) {
        this.f25569a = i7;
        this.f25571c = aVar;
    }

    public a(int i7, com.mbridge.msdk.foundation.same.net.toolbox.a aVar, String str) {
        this.f25569a = i7;
        this.f25571c = aVar;
        this.f25570b = str;
    }
}
