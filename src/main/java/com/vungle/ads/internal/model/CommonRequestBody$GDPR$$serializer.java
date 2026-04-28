package com.vungle.ads.internal.model;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.E;
import Eb.P;
import Eb.X;
import Eb.Z;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.vungle.ads.internal.model.CommonRequestBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/CommonRequestBody.GDPR.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/model/CommonRequestBody$GDPR;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/model/CommonRequestBody$GDPR;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/model/CommonRequestBody$GDPR;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRequestBody$GDPR$$serializer implements E {
    public static final CommonRequestBody$GDPR$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        CommonRequestBody$GDPR$$serializer commonRequestBody$GDPR$$serializer = new CommonRequestBody$GDPR$$serializer();
        INSTANCE = commonRequestBody$GDPR$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.model.CommonRequestBody.GDPR", commonRequestBody$GDPR$$serializer, 4);
        z3.j("consent_status", false);
        z3.j("consent_source", false);
        z3.j("consent_timestamp", false);
        z3.j("consent_message_version", false);
        descriptor = z3;
    }

    private CommonRequestBody$GDPR$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        l0 l0Var = l0.f2514a;
        return new c[]{l0Var, l0Var, P.f2455a, l0Var};
    }

    @Override // Ab.c
    public CommonRequestBody.GDPR deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        int i7 = 0;
        String strX = null;
        String strX2 = null;
        String strX3 = null;
        long jC = 0;
        boolean z3 = true;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            if (iJ == -1) {
                z3 = false;
            } else if (iJ == 0) {
                strX = aVarB.x(descriptor2, 0);
                i7 |= 1;
            } else if (iJ == 1) {
                strX2 = aVarB.x(descriptor2, 1);
                i7 |= 2;
            } else if (iJ == 2) {
                jC = aVarB.C(descriptor2, 2);
                i7 |= 4;
            } else {
                if (iJ != 3) {
                    throw new m(iJ);
                }
                strX3 = aVarB.x(descriptor2, 3);
                i7 |= 8;
            }
        }
        aVarB.c(descriptor2);
        return new CommonRequestBody.GDPR(i7, strX, strX2, jC, strX3, null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, CommonRequestBody.GDPR value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        CommonRequestBody.GDPR.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
