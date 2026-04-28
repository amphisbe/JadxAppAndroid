package com.bumptech.glide;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f16583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f16584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f16585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f16586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ g[] f16587e;

    static {
        g gVar = new g("IMMEDIATE", 0);
        f16583a = gVar;
        g gVar2 = new g("HIGH", 1);
        f16584b = gVar2;
        g gVar3 = new g("NORMAL", 2);
        f16585c = gVar3;
        g gVar4 = new g("LOW", 3);
        f16586d = gVar4;
        f16587e = new g[]{gVar, gVar2, gVar3, gVar4};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f16587e.clone();
    }
}
