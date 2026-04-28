package com.kwai.network.a;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class uf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f23395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final re f23396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final re f23397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final re f23398e;

    public enum a {
        Simultaneously,
        Individually;

        public static a a(int i7) {
            if (i7 == 1) {
                return Simultaneously;
            }
            if (i7 == 2) {
                return Individually;
            }
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "Unknown trim path type "));
        }
    }

    public uf(String str, a aVar, re reVar, re reVar2, re reVar3) {
        this.f23394a = str;
        this.f23395b = aVar;
        this.f23396c = reVar;
        this.f23397d = reVar2;
        this.f23398e = reVar3;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new pd(vfVar, this);
    }

    public String b() {
        return this.f23394a;
    }

    public re c() {
        return this.f23398e;
    }

    public re d() {
        return this.f23396c;
    }

    public a e() {
        return this.f23395b;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f23396c + ", end: " + this.f23397d + ", offset: " + this.f23398e + "}";
    }

    public re a() {
        return this.f23397d;
    }
}
