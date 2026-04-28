package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes3.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f21465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ClassLoader f21466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f21467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f21468i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ActivityInfo[] f21469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f21470m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f21471n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f21472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f21473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public PackageInfo f21475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f21476s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f21477t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f21478u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f21479v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f21480w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f21481x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f21482y;

    public s() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        String str = this.f21462c;
        String str2 = ((s) obj).f21462c;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f21462c;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public s(PackageInfo packageInfo, int i7, String str, String str2, String str3, String str4) {
        this.f21475r = packageInfo;
        this.f21460a = i7;
        this.f21462c = str;
        this.f21463d = str2;
        this.f21468i = str3;
        this.j = str4;
    }
}
