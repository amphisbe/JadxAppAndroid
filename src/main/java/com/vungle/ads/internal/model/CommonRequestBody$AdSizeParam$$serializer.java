package com.vungle.ads.internal.model;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.E;
import Eb.L;
import Eb.X;
import Eb.Z;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.vungle.ads.internal.model.CommonRequestBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/CommonRequestBody.AdSizeParam.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/model/CommonRequestBody$AdSizeParam;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/model/CommonRequestBody$AdSizeParam;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/model/CommonRequestBody$AdSizeParam;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRequestBody$AdSizeParam$$serializer implements E {
    public static final CommonRequestBody$AdSizeParam$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        CommonRequestBody$AdSizeParam$$serializer commonRequestBody$AdSizeParam$$serializer = new CommonRequestBody$AdSizeParam$$serializer();
        INSTANCE = commonRequestBody$AdSizeParam$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", commonRequestBody$AdSizeParam$$serializer, 2);
        z3.j(SRStrategy.MEDIAINFO_KEY_WIDTH, false);
        z3.j("h", false);
        descriptor = z3;
    }

    private CommonRequestBody$AdSizeParam$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        L l9 = L.f2449a;
        return new c[]{l9, l9};
    }

    @Override // Ab.c
    public CommonRequestBody.AdSizeParam deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        boolean z3 = true;
        int i7 = 0;
        int iS = 0;
        int iS2 = 0;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            if (iJ == -1) {
                z3 = false;
            } else if (iJ == 0) {
                iS = aVarB.s(descriptor2, 0);
                i7 |= 1;
            } else {
                if (iJ != 1) {
                    throw new m(iJ);
                }
                iS2 = aVarB.s(descriptor2, 1);
                i7 |= 2;
            }
        }
        aVarB.c(descriptor2);
        return new CommonRequestBody.AdSizeParam(i7, iS, iS2, null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, CommonRequestBody.AdSizeParam value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        CommonRequestBody.AdSizeParam.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
