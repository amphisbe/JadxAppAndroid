package com.google.gson.internal.bind;

import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.gson.internal.bind.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3041j extends com.google.gson.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.I f20598b = a(com.google.gson.F.f20512b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.gson.F f20599a;

    public C3041j(com.google.gson.F f5) {
        this.f20599a = f5;
    }

    public static com.google.gson.I a(com.google.gson.F f5) {
        final C3041j c3041j = new C3041j(f5);
        return new com.google.gson.I() { // from class: com.google.gson.internal.bind.NumberTypeAdapter$1
            @Override // com.google.gson.I
            public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
                if (c3471a.f31913a == Number.class) {
                    return this.f20525a;
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        EnumC3518b enumC3518bZ = c3517a.Z();
        int iOrdinal = enumC3518bZ.ordinal();
        if (iOrdinal == 5 || iOrdinal == 6) {
            return this.f20599a.readNumber(c3517a);
        }
        if (iOrdinal == 8) {
            c3517a.U();
            return null;
        }
        throw new com.google.gson.y("Expecting number, got: " + enumC3518bZ + "; at path " + c3517a.p());
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        c3519c.P((Number) obj);
    }
}
