package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f20692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f20693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ z[] f20694c;

    static {
        z zVar = new z("ALLOW", 0);
        f20692a = zVar;
        z zVar2 = new z("INDECISIVE", 1);
        z zVar3 = new z("BLOCK_INACCESSIBLE", 2);
        z zVar4 = new z("BLOCK_ALL", 3);
        f20693b = zVar4;
        f20694c = new z[]{zVar, zVar2, zVar3, zVar4};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f20694c.clone();
    }
}
