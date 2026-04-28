package com.google.gson.internal.bind;

import c7.AbstractC1079d;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends AbstractC3048q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wc.b f20621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.gson.o f20622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3471a f20623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.gson.I f20624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile com.google.gson.H f20626f;

    public r(wc.b bVar, com.google.gson.o oVar, C3471a c3471a, com.google.gson.I i7, boolean z3) {
        this.f20621a = bVar;
        this.f20622b = oVar;
        this.f20623c = c3471a;
        this.f20624d = i7;
        this.f20625e = z3;
    }

    public static com.google.gson.I c(final C3471a c3471a, final wc.b bVar) {
        final boolean z3 = c3471a.f31914b == c3471a.f31913a;
        return new com.google.gson.I(bVar, c3471a, z3) { // from class: com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C3471a f20535a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f20536b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final wc.b f20537c;

            {
                this.f20537c = bVar;
                this.f20535a = c3471a;
                this.f20536b = z3;
            }

            @Override // com.google.gson.I
            public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a2) {
                C3471a c3471a3 = this.f20535a;
                if (c3471a3 == null) {
                    Class cls = c3471a2.f31913a;
                    throw null;
                }
                if (!c3471a3.equals(c3471a2)) {
                    if (!this.f20536b) {
                        return null;
                    }
                    if (c3471a3.f31914b != c3471a2.f31913a) {
                        return null;
                    }
                }
                return new r(this.f20537c, oVar, c3471a2, this, true);
            }
        };
    }

    @Override // com.google.gson.internal.bind.AbstractC3048q
    public final com.google.gson.H a() {
        return b();
    }

    public final com.google.gson.H b() {
        com.google.gson.H h9 = this.f20626f;
        if (h9 != null) {
            return h9;
        }
        com.google.gson.H hE = this.f20622b.e(this.f20624d, this.f20623c);
        this.f20626f = hE;
        return hE;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        wc.b bVar = this.f20621a;
        if (bVar == null) {
            return b().read(c3517a);
        }
        com.google.gson.s sVarJ = AbstractC1079d.j(c3517a);
        if (this.f20625e) {
            sVarJ.getClass();
            if (sVarJ instanceof com.google.gson.u) {
                return null;
            }
        }
        Type type = this.f20623c.f31914b;
        switch (bVar.f38663a) {
            case 0:
                return sVarJ instanceof com.google.gson.x ? sVarJ.j() : sVarJ.toString();
            case 1:
                return Integer.valueOf(wc.d.d(sVarJ) ? 0 : sVarJ.g());
            case 2:
                return Float.valueOf(wc.d.d(sVarJ) ? 0.0f : sVarJ.c());
            case 3:
                return Double.valueOf(wc.d.d(sVarJ) ? 0.0d : sVarJ.b());
            default:
                return Long.valueOf(wc.d.d(sVarJ) ? 0L : sVarJ.i());
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) {
        b().write(c3519c, obj);
    }
}
