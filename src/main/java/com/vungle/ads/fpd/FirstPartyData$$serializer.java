package com.vungle.ads.fpd;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.E;
import Eb.G;
import Eb.X;
import Eb.Z;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/fpd/FirstPartyData.$serializer", "LEb/E;", "Lcom/vungle/ads/fpd/FirstPartyData;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/fpd/FirstPartyData;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/fpd/FirstPartyData;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FirstPartyData$$serializer implements E {
    public static final FirstPartyData$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        FirstPartyData$$serializer firstPartyData$$serializer = new FirstPartyData$$serializer();
        INSTANCE = firstPartyData$$serializer;
        Z z3 = new Z("com.vungle.ads.fpd.FirstPartyData", firstPartyData$$serializer, 5);
        z3.j("session_context", true);
        z3.j("demographic", true);
        z3.j("location", true);
        z3.j("revenue", true);
        z3.j("custom_data", true);
        descriptor = z3;
    }

    private FirstPartyData$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        c cVarU = AbstractC4550a.u(SessionContext$$serializer.INSTANCE);
        c cVarU2 = AbstractC4550a.u(Demographic$$serializer.INSTANCE);
        c cVarU3 = AbstractC4550a.u(Location$$serializer.INSTANCE);
        c cVarU4 = AbstractC4550a.u(Revenue$$serializer.INSTANCE);
        l0 l0Var = l0.f2514a;
        return new c[]{cVarU, cVarU2, cVarU3, cVarU4, AbstractC4550a.u(new G(l0Var, l0Var, 1))};
    }

    @Override // Ab.c
    public FirstPartyData deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        Object objO = null;
        boolean z3 = true;
        int i7 = 0;
        Object objO2 = null;
        Object objO3 = null;
        Object objO4 = null;
        Object objO5 = null;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            if (iJ == -1) {
                z3 = false;
            } else if (iJ == 0) {
                objO = aVarB.o(descriptor2, 0, SessionContext$$serializer.INSTANCE, objO);
                i7 |= 1;
            } else if (iJ == 1) {
                objO2 = aVarB.o(descriptor2, 1, Demographic$$serializer.INSTANCE, objO2);
                i7 |= 2;
            } else if (iJ == 2) {
                objO3 = aVarB.o(descriptor2, 2, Location$$serializer.INSTANCE, objO3);
                i7 |= 4;
            } else if (iJ == 3) {
                objO4 = aVarB.o(descriptor2, 3, Revenue$$serializer.INSTANCE, objO4);
                i7 |= 8;
            } else {
                if (iJ != 4) {
                    throw new m(iJ);
                }
                l0 l0Var = l0.f2514a;
                objO5 = aVarB.o(descriptor2, 4, new G(l0Var, l0Var, 1), objO5);
                i7 |= 16;
            }
        }
        aVarB.c(descriptor2);
        return new FirstPartyData(i7, (SessionContext) objO, (Demographic) objO2, (Location) objO3, (Revenue) objO4, (Map) objO5, null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, FirstPartyData value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        FirstPartyData.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
