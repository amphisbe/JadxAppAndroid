package com.vungle.ads.internal.model;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.E;
import Eb.X;
import Eb.Z;
import Eb.h0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.model.CommonRequestBody;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/CommonRequestBody.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/model/CommonRequestBody;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/model/CommonRequestBody;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/model/CommonRequestBody;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRequestBody$$serializer implements E {
    public static final CommonRequestBody$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        CommonRequestBody$$serializer commonRequestBody$$serializer = new CommonRequestBody$$serializer();
        INSTANCE = commonRequestBody$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.model.CommonRequestBody", commonRequestBody$$serializer, 5);
        z3.j("device", false);
        z3.j(MBridgeConstans.DYNAMIC_VIEW_WX_APP, true);
        z3.j("user", true);
        z3.j("ext", true);
        z3.j(AdActivity.REQUEST_KEY_EXTRA, true);
        descriptor = z3;
    }

    private CommonRequestBody$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        return new c[]{DeviceNode$$serializer.INSTANCE, AbstractC4550a.u(AppNode$$serializer.INSTANCE), AbstractC4550a.u(CommonRequestBody$User$$serializer.INSTANCE), AbstractC4550a.u(CommonRequestBody$RequestExt$$serializer.INSTANCE), AbstractC4550a.u(CommonRequestBody$RequestParam$$serializer.INSTANCE)};
    }

    @Override // Ab.c
    public CommonRequestBody deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        Object objM = null;
        boolean z3 = true;
        int i7 = 0;
        Object objO = null;
        Object objO2 = null;
        Object objO3 = null;
        Object objO4 = null;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            if (iJ == -1) {
                z3 = false;
            } else if (iJ == 0) {
                objM = aVarB.m(descriptor2, 0, DeviceNode$$serializer.INSTANCE, objM);
                i7 |= 1;
            } else if (iJ == 1) {
                objO = aVarB.o(descriptor2, 1, AppNode$$serializer.INSTANCE, objO);
                i7 |= 2;
            } else if (iJ == 2) {
                objO2 = aVarB.o(descriptor2, 2, CommonRequestBody$User$$serializer.INSTANCE, objO2);
                i7 |= 4;
            } else if (iJ == 3) {
                objO3 = aVarB.o(descriptor2, 3, CommonRequestBody$RequestExt$$serializer.INSTANCE, objO3);
                i7 |= 8;
            } else {
                if (iJ != 4) {
                    throw new m(iJ);
                }
                objO4 = aVarB.o(descriptor2, 4, CommonRequestBody$RequestParam$$serializer.INSTANCE, objO4);
                i7 |= 16;
            }
        }
        aVarB.c(descriptor2);
        return new CommonRequestBody(i7, (DeviceNode) objM, (AppNode) objO, (CommonRequestBody.User) objO2, (CommonRequestBody.RequestExt) objO3, (CommonRequestBody.RequestParam) objO4, (h0) null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, CommonRequestBody value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        CommonRequestBody.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
