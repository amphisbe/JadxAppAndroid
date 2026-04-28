package com.google.gson;

import c7.AbstractC1079d;
import g7.C3517a;
import g7.C3520d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public abstract class F implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f20511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C f20512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ F[] f20513c;

    static {
        B b8 = new B();
        f20511a = b8;
        C c5 = new C();
        f20512b = c5;
        f20513c = new F[]{b8, c5, new F() { // from class: com.google.gson.D
            public static Double a(String str, C3517a c3517a) throws C3520d {
                try {
                    Double dValueOf = Double.valueOf(str);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        boolean z3 = true;
                        if (c3517a.f32361o != 1) {
                            z3 = false;
                        }
                        if (!z3) {
                            throw new C3520d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c3517a.s());
                        }
                    }
                    return dValueOf;
                } catch (NumberFormatException e2) {
                    StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Cannot parse ", str, "; at path ");
                    sbK.append(c3517a.s());
                    throw new w(sbK.toString(), e2);
                }
            }

            @Override // com.google.gson.G
            public final Number readNumber(C3517a c3517a) {
                String strX = c3517a.X();
                if (strX.indexOf(46) >= 0) {
                    return a(strX, c3517a);
                }
                try {
                    return Long.valueOf(Long.parseLong(strX));
                } catch (NumberFormatException unused) {
                    return a(strX, c3517a);
                }
            }
        }, new F() { // from class: com.google.gson.E
            @Override // com.google.gson.G
            public final Number readNumber(C3517a c3517a) {
                String strX = c3517a.X();
                try {
                    return AbstractC1079d.k(strX);
                } catch (NumberFormatException e2) {
                    StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Cannot parse ", strX, "; at path ");
                    sbK.append(c3517a.s());
                    throw new w(sbK.toString(), e2);
                }
            }
        }};
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) f20513c.clone();
    }
}
