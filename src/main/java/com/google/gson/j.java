package com.google.gson;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f20644d = new j("", "", false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f20645e = new j("\n", "  ", true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20648c;

    public j(String str, String str2, boolean z3) {
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f20646a = str;
        this.f20647b = str2;
        this.f20648c = z3;
    }
}
