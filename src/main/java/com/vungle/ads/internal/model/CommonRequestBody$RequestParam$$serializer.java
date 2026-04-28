package com.vungle.ads.internal.model;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.C0431c;
import Eb.E;
import Eb.P;
import Eb.X;
import Eb.Z;
import Eb.h0;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.model.CommonRequestBody;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/CommonRequestBody.RequestParam.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/model/CommonRequestBody$RequestParam;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/model/CommonRequestBody$RequestParam;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/model/CommonRequestBody$RequestParam;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRequestBody$RequestParam$$serializer implements E {
    public static final CommonRequestBody$RequestParam$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        CommonRequestBody$RequestParam$$serializer commonRequestBody$RequestParam$$serializer = new CommonRequestBody$RequestParam$$serializer();
        INSTANCE = commonRequestBody$RequestParam$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", commonRequestBody$RequestParam$$serializer, 6);
        z3.j("placements", true);
        z3.j("ad_size", true);
        z3.j("ad_start_time", true);
        z3.j(MBridgeConstans.APP_ID, true);
        z3.j("placement_reference_id", true);
        z3.j("user", true);
        descriptor = z3;
    }

    private CommonRequestBody$RequestParam$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        l0 l0Var = l0.f2514a;
        return new c[]{AbstractC4550a.u(new C0431c(l0Var, 0)), AbstractC4550a.u(CommonRequestBody$AdSizeParam$$serializer.INSTANCE), AbstractC4550a.u(P.f2455a), AbstractC4550a.u(l0Var), AbstractC4550a.u(l0Var), AbstractC4550a.u(l0Var)};
    }

    @Override // Ab.c
    public CommonRequestBody.RequestParam deserialize(Db.c decoder) {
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
        Object objO6 = null;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            switch (iJ) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    objO = aVarB.o(descriptor2, 0, new C0431c(l0.f2514a, 0), objO);
                    i7 |= 1;
                    break;
                case 1:
                    objO2 = aVarB.o(descriptor2, 1, CommonRequestBody$AdSizeParam$$serializer.INSTANCE, objO2);
                    i7 |= 2;
                    break;
                case 2:
                    objO3 = aVarB.o(descriptor2, 2, P.f2455a, objO3);
                    i7 |= 4;
                    break;
                case 3:
                    objO4 = aVarB.o(descriptor2, 3, l0.f2514a, objO4);
                    i7 |= 8;
                    break;
                case 4:
                    objO5 = aVarB.o(descriptor2, 4, l0.f2514a, objO5);
                    i7 |= 16;
                    break;
                case 5:
                    objO6 = aVarB.o(descriptor2, 5, l0.f2514a, objO6);
                    i7 |= 32;
                    break;
                default:
                    throw new m(iJ);
            }
        }
        aVarB.c(descriptor2);
        return new CommonRequestBody.RequestParam(i7, (List) objO, (CommonRequestBody.AdSizeParam) objO2, (Long) objO3, (String) objO4, (String) objO5, (String) objO6, (h0) null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, CommonRequestBody.RequestParam value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        CommonRequestBody.RequestParam.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
