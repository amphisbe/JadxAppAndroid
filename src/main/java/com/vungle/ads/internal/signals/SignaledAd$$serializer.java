package com.vungle.ads.internal.signals;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.E;
import Eb.L;
import Eb.P;
import Eb.X;
import Eb.Z;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/signals/SignaledAd.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/signals/SignaledAd;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/signals/SignaledAd;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/signals/SignaledAd;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SignaledAd$$serializer implements E {
    public static final SignaledAd$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        SignaledAd$$serializer signaledAd$$serializer = new SignaledAd$$serializer();
        INSTANCE = signaledAd$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.signals.SignaledAd", signaledAd$$serializer, 5);
        z3.j("500", true);
        z3.j("109", false);
        z3.j("107", true);
        z3.j("110", true);
        z3.j("108", true);
        descriptor = z3;
    }

    private SignaledAd$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        l0 l0Var = l0.f2514a;
        c cVarU = AbstractC4550a.u(l0Var);
        c cVarU2 = AbstractC4550a.u(l0Var);
        P p7 = P.f2455a;
        return new c[]{cVarU, p7, cVarU2, p7, L.f2449a};
    }

    @Override // Ab.c
    public SignaledAd deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        Object objO = null;
        int i7 = 0;
        int iS = 0;
        long jC = 0;
        long jC2 = 0;
        boolean z3 = true;
        Object objO2 = null;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            if (iJ == -1) {
                z3 = false;
            } else if (iJ == 0) {
                objO = aVarB.o(descriptor2, 0, l0.f2514a, objO);
                i7 |= 1;
            } else if (iJ == 1) {
                jC = aVarB.C(descriptor2, 1);
                i7 |= 2;
            } else if (iJ == 2) {
                objO2 = aVarB.o(descriptor2, 2, l0.f2514a, objO2);
                i7 |= 4;
            } else if (iJ == 3) {
                jC2 = aVarB.C(descriptor2, 3);
                i7 |= 8;
            } else {
                if (iJ != 4) {
                    throw new m(iJ);
                }
                iS = aVarB.s(descriptor2, 4);
                i7 |= 16;
            }
        }
        aVarB.c(descriptor2);
        return new SignaledAd(i7, (String) objO, jC, (String) objO2, jC2, iS, null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, SignaledAd value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        SignaledAd.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
