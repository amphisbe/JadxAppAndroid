package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public class sf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xe f23251c;

    public sf(String str, int i7, xe xeVar) {
        this.f23249a = str;
        this.f23250b = i7;
        this.f23251c = xeVar;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new nd(pcVar, vfVar, this);
    }

    public xe b() {
        return this.f23251c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePath{name=");
        sb2.append(this.f23249a);
        sb2.append(", index=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f23250b, '}');
    }

    public String a() {
        return this.f23249a;
    }
}
