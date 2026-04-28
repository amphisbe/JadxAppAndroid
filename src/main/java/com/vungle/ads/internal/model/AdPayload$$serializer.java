package com.vungle.ads.internal.model;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.d;
import Eb.C0431c;
import Eb.C0434f;
import Eb.E;
import Eb.G;
import Eb.X;
import Eb.Z;
import Eb.l0;
import ba.InterfaceC0999d;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/AdPayload.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/model/AdPayload;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/model/AdPayload;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/model/AdPayload;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdPayload$$serializer implements E {
    public static final AdPayload$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        AdPayload$$serializer adPayload$$serializer = new AdPayload$$serializer();
        INSTANCE = adPayload$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.model.AdPayload", adPayload$$serializer, 5);
        z3.j(b.JSON_KEY_ADS, true);
        z3.j("config", true);
        z3.j("mraidFiles", true);
        z3.j("incentivizedTextSettings", true);
        z3.j("assetsFullyDownloaded", true);
        descriptor = z3;
    }

    private AdPayload$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        c cVarU = AbstractC4550a.u(new C0431c(AdPayload$PlacementAdUnit$$serializer.INSTANCE, 0));
        c cVarU2 = AbstractC4550a.u(ConfigPayload$$serializer.INSTANCE);
        InterfaceC0999d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ConcurrentHashMap.class);
        l0 l0Var = l0.f2514a;
        return new c[]{cVarU, cVarU2, new Ab.b(orCreateKotlinClass, new c[]{l0Var, l0Var}), new G(l0Var, l0Var, 1), C0434f.f2495a};
    }

    @Override // Ab.c
    public AdPayload deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        Object objO = null;
        int i7 = 0;
        boolean zN = false;
        boolean z3 = true;
        Object objO2 = null;
        Object objM = null;
        Object objM2 = null;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            if (iJ == -1) {
                z3 = false;
            } else if (iJ == 0) {
                objO = aVarB.o(descriptor2, 0, new C0431c(AdPayload$PlacementAdUnit$$serializer.INSTANCE, 0), objO);
                i7 |= 1;
            } else if (iJ == 1) {
                objO2 = aVarB.o(descriptor2, 1, ConfigPayload$$serializer.INSTANCE, objO2);
                i7 |= 2;
            } else if (iJ == 2) {
                InterfaceC0999d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ConcurrentHashMap.class);
                l0 l0Var = l0.f2514a;
                objM = aVarB.m(descriptor2, 2, new Ab.b(orCreateKotlinClass, new c[]{l0Var, l0Var}), objM);
                i7 |= 4;
            } else if (iJ == 3) {
                l0 l0Var2 = l0.f2514a;
                objM2 = aVarB.m(descriptor2, 3, new G(l0Var2, l0Var2, 1), objM2);
                i7 |= 8;
            } else {
                if (iJ != 4) {
                    throw new m(iJ);
                }
                zN = aVarB.n(descriptor2, 4);
                i7 |= 16;
            }
        }
        aVarB.c(descriptor2);
        return new AdPayload(i7, (List) objO, (ConfigPayload) objO2, (ConcurrentHashMap) objM, (Map) objM2, zN, null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, AdPayload value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        Db.b bVarB = encoder.b(descriptor2);
        AdPayload.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
