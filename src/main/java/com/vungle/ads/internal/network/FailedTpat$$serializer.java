package com.vungle.ads.internal.network;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.b;
import Db.d;
import Eb.E;
import Eb.G;
import Eb.L;
import Eb.X;
import Eb.Z;
import Eb.h0;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/network/FailedTpat.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/network/FailedTpat;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/network/FailedTpat;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/network/FailedTpat;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FailedTpat$$serializer implements E {
    public static final FailedTpat$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        FailedTpat$$serializer failedTpat$$serializer = new FailedTpat$$serializer();
        INSTANCE = failedTpat$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.network.FailedTpat", failedTpat$$serializer, 6);
        z3.j("method", true);
        z3.j(IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS, true);
        z3.j(TtmlNode.TAG_BODY, true);
        z3.j("retryAttempt", true);
        z3.j("retryCount", false);
        z3.j("tpatKey", true);
        descriptor = z3;
    }

    private FailedTpat$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        l0 l0Var = l0.f2514a;
        c cVarU = AbstractC4550a.u(new G(l0Var, l0Var, 1));
        c cVarU2 = AbstractC4550a.u(l0Var);
        c cVarU3 = AbstractC4550a.u(l0Var);
        L l9 = L.f2449a;
        return new c[]{HttpMethod$$serializer.INSTANCE, cVarU, cVarU2, l9, l9, cVarU3};
    }

    @Override // Ab.c
    public FailedTpat deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        Db.a aVarB = decoder.b(descriptor2);
        Object objM = null;
        boolean z3 = true;
        int i7 = 0;
        int iS = 0;
        int iS2 = 0;
        Object objO = null;
        Object objO2 = null;
        Object objO3 = null;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            switch (iJ) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    objM = aVarB.m(descriptor2, 0, HttpMethod$$serializer.INSTANCE, objM);
                    i7 |= 1;
                    break;
                case 1:
                    l0 l0Var = l0.f2514a;
                    objO = aVarB.o(descriptor2, 1, new G(l0Var, l0Var, 1), objO);
                    i7 |= 2;
                    break;
                case 2:
                    objO2 = aVarB.o(descriptor2, 2, l0.f2514a, objO2);
                    i7 |= 4;
                    break;
                case 3:
                    iS = aVarB.s(descriptor2, 3);
                    i7 |= 8;
                    break;
                case 4:
                    iS2 = aVarB.s(descriptor2, 4);
                    i7 |= 16;
                    break;
                case 5:
                    objO3 = aVarB.o(descriptor2, 5, l0.f2514a, objO3);
                    i7 |= 32;
                    break;
                default:
                    throw new m(iJ);
            }
        }
        aVarB.c(descriptor2);
        return new FailedTpat(i7, (HttpMethod) objM, (Map) objO, (String) objO2, iS, iS2, (String) objO3, (h0) null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, FailedTpat value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        FailedTpat.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
