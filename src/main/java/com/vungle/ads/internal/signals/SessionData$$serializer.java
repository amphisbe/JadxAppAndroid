package com.vungle.ads.internal.signals;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.C0431c;
import Eb.E;
import Eb.L;
import Eb.P;
import Eb.X;
import Eb.Z;
import Eb.l0;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.vungle.ads.internal.model.UnclosedAd$$serializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/signals/SessionData.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/signals/SessionData;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/signals/SessionData;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/signals/SessionData;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SessionData$$serializer implements E {
    public static final SessionData$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        SessionData$$serializer sessionData$$serializer = new SessionData$$serializer();
        INSTANCE = sessionData$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.signals.SessionData", sessionData$$serializer, 7);
        z3.j("103", false);
        z3.j(StatisticData.ERROR_CODE_IO_ERROR, true);
        z3.j(StatisticData.ERROR_CODE_NOT_FOUND, true);
        z3.j("106", true);
        z3.j("102", true);
        z3.j("104", true);
        z3.j("105", true);
        descriptor = z3;
    }

    private SessionData$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        C0431c c0431c = new C0431c(SignaledAd$$serializer.INSTANCE, 0);
        C0431c c0431c2 = new C0431c(UnclosedAd$$serializer.INSTANCE, 0);
        L l9 = L.f2449a;
        P p7 = P.f2455a;
        return new c[]{l9, l0.f2514a, p7, c0431c, p7, l9, c0431c2};
    }

    @Override // Ab.c
    public SessionData deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        Object objM = null;
        String strX = null;
        long jC = 0;
        long jC2 = 0;
        int i7 = 0;
        int iS = 0;
        int iS2 = 0;
        boolean z3 = true;
        Object objM2 = null;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            switch (iJ) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    iS = aVarB.s(descriptor2, 0);
                    i7 |= 1;
                    break;
                case 1:
                    strX = aVarB.x(descriptor2, 1);
                    i7 |= 2;
                    break;
                case 2:
                    jC = aVarB.C(descriptor2, 2);
                    i7 |= 4;
                    break;
                case 3:
                    objM = aVarB.m(descriptor2, 3, new C0431c(SignaledAd$$serializer.INSTANCE, 0), objM);
                    i7 |= 8;
                    break;
                case 4:
                    jC2 = aVarB.C(descriptor2, 4);
                    i7 |= 16;
                    break;
                case 5:
                    iS2 = aVarB.s(descriptor2, 5);
                    i7 |= 32;
                    break;
                case 6:
                    objM2 = aVarB.m(descriptor2, 6, new C0431c(UnclosedAd$$serializer.INSTANCE, 0), objM2);
                    i7 |= 64;
                    break;
                default:
                    throw new m(iJ);
            }
        }
        aVarB.c(descriptor2);
        return new SessionData(i7, iS, strX, jC, (List) objM, jC2, iS2, (List) objM2, null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, SessionData value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        SessionData.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
