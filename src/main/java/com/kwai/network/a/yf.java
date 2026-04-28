package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class yf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ff> f23808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nc f23809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f23812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f23814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<kf> f23815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final bf f23816i;
    public final int j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f23817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f23818m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f23819n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f23820o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f23821p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final ze f23822q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final af f23823r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final re f23824s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List<yg<Float>> f23825t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f23826u;

    public enum a {
        PreComp,
        Solid,
        Image,
        Null,
        Shape,
        Text,
        Unknown
    }

    public enum b {
        None,
        Add,
        Invert,
        Unknown
    }

    public yf(List<ff> list, nc ncVar, String str, long j, a aVar, long j9, @Nullable String str2, List<kf> list2, bf bfVar, int i7, int i9, int i10, float f5, float f10, int i11, int i12, @Nullable ze zeVar, @Nullable af afVar, List<yg<Float>> list3, b bVar, @Nullable re reVar) {
        this.f23808a = list;
        this.f23809b = ncVar;
        this.f23810c = str;
        this.f23811d = j;
        this.f23812e = aVar;
        this.f23813f = j9;
        this.f23814g = str2;
        this.f23815h = list2;
        this.f23816i = bfVar;
        this.j = i7;
        this.k = i9;
        this.f23817l = i10;
        this.f23818m = f5;
        this.f23819n = f10;
        this.f23820o = i11;
        this.f23821p = i12;
        this.f23822q = zeVar;
        this.f23823r = afVar;
        this.f23825t = list3;
        this.f23826u = bVar;
        this.f23824s = reVar;
    }

    public nc a() {
        return this.f23809b;
    }

    public long b() {
        return this.f23811d;
    }

    public List<kf> c() {
        return this.f23815h;
    }

    public b d() {
        return this.f23826u;
    }

    public String e() {
        return this.f23810c;
    }

    public long f() {
        return this.f23813f;
    }

    public List<ff> g() {
        return this.f23808a;
    }

    public int h() {
        return this.f23817l;
    }

    @Nullable
    public ze i() {
        return this.f23822q;
    }

    @Nullable
    public af j() {
        return this.f23823r;
    }

    @Nullable
    public re k() {
        return this.f23824s;
    }

    public bf l() {
        return this.f23816i;
    }

    public String toString() {
        return a("");
    }

    public String a(String str) {
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(this.f23810c);
        sbB.append("\n");
        yf yfVarA = this.f23809b.a(this.f23813f);
        if (yfVarA != null) {
            sbB.append("\t\tParents: ");
            sbB.append(yfVarA.f23810c);
            nc ncVar = this.f23809b;
            while (true) {
                yfVarA = ncVar.a(yfVarA.f23813f);
                if (yfVarA == null) {
                    break;
                }
                sbB.append("->");
                sbB.append(yfVarA.f23810c);
                ncVar = this.f23809b;
            }
            sbB.append(str);
            sbB.append("\n");
        }
        if (!this.f23815h.isEmpty()) {
            sbB.append(str);
            sbB.append("\tMasks: ");
            sbB.append(this.f23815h.size());
            sbB.append("\n");
        }
        if (this.j != 0 && this.k != 0) {
            sbB.append(str);
            sbB.append("\tBackground: ");
            sbB.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.f23817l)));
        }
        if (!this.f23808a.isEmpty()) {
            sbB.append(str);
            sbB.append("\tShapes:\n");
            for (ff ffVar : this.f23808a) {
                sbB.append(str);
                sbB.append("\t\t");
                sbB.append(ffVar);
                sbB.append("\n");
            }
        }
        return sbB.toString();
    }
}
