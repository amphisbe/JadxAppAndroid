package com.kwai.network.a;

import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class le {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<rf> f22627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f22628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f22629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22631e;

    public le(List<rf> list, char c5, double d9, double d10, String str, String str2) {
        this.f22627a = list;
        this.f22628b = c5;
        this.f22629c = d10;
        this.f22630d = str;
        this.f22631e = str2;
    }

    public static int a(char c5, String str, String str2) {
        return str2.hashCode() + AbstractC3879d.f(c5 * 31, 31, str);
    }

    public int hashCode() {
        return a(this.f22628b, this.f22631e, this.f22630d);
    }
}
