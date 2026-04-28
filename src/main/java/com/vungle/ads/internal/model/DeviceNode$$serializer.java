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
import Eb.h0;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.vungle.ads.internal.model.DeviceNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/DeviceNode.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/model/DeviceNode;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/model/DeviceNode;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/model/DeviceNode;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceNode$$serializer implements E {
    public static final DeviceNode$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        DeviceNode$$serializer deviceNode$$serializer = new DeviceNode$$serializer();
        INSTANCE = deviceNode$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.model.DeviceNode", deviceNode$$serializer, 11);
        z3.j("make", false);
        z3.j("model", false);
        z3.j("osv", false);
        z3.j("carrier", true);
        z3.j("os", false);
        z3.j(SRStrategy.MEDIAINFO_KEY_WIDTH, false);
        z3.j("h", false);
        z3.j("ua", true);
        z3.j("ifa", true);
        z3.j("lmt", true);
        z3.j("ext", true);
        descriptor = z3;
    }

    private DeviceNode$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        l0 l0Var = l0.f2514a;
        c cVarU = AbstractC4550a.u(l0Var);
        L l9 = L.f2449a;
        return new c[]{l0Var, l0Var, l0Var, cVarU, l0Var, l9, l9, AbstractC4550a.u(l0Var), AbstractC4550a.u(l0Var), AbstractC4550a.u(l9), AbstractC4550a.u(DeviceNode$VungleExt$$serializer.INSTANCE)};
    }

    @Override // Ab.c
    public DeviceNode deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        Object objO = null;
        Object objO2 = null;
        Object objO3 = null;
        String strX = null;
        Object objO4 = null;
        Object objO5 = null;
        String strX2 = null;
        String strX3 = null;
        String strX4 = null;
        int i7 = 0;
        int iS = 0;
        int iS2 = 0;
        boolean z3 = true;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            switch (iJ) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    strX = aVarB.x(descriptor2, 0);
                    i7 |= 1;
                    break;
                case 1:
                    strX2 = aVarB.x(descriptor2, 1);
                    i7 |= 2;
                    break;
                case 2:
                    strX3 = aVarB.x(descriptor2, 2);
                    i7 |= 4;
                    break;
                case 3:
                    objO = aVarB.o(descriptor2, 3, l0.f2514a, objO);
                    i7 |= 8;
                    break;
                case 4:
                    strX4 = aVarB.x(descriptor2, 4);
                    i7 |= 16;
                    break;
                case 5:
                    iS = aVarB.s(descriptor2, 5);
                    i7 |= 32;
                    break;
                case 6:
                    iS2 = aVarB.s(descriptor2, 6);
                    i7 |= 64;
                    break;
                case 7:
                    objO2 = aVarB.o(descriptor2, 7, l0.f2514a, objO2);
                    i7 |= 128;
                    break;
                case 8:
                    objO3 = aVarB.o(descriptor2, 8, l0.f2514a, objO3);
                    i7 |= 256;
                    break;
                case 9:
                    objO4 = aVarB.o(descriptor2, 9, L.f2449a, objO4);
                    i7 |= 512;
                    break;
                case 10:
                    objO5 = aVarB.o(descriptor2, 10, DeviceNode$VungleExt$$serializer.INSTANCE, objO5);
                    i7 |= 1024;
                    break;
                default:
                    throw new m(iJ);
            }
        }
        aVarB.c(descriptor2);
        return new DeviceNode(i7, strX, strX2, strX3, (String) objO, strX4, iS, iS2, (String) objO2, (String) objO3, (Integer) objO4, (DeviceNode.VungleExt) objO5, (h0) null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, DeviceNode value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        DeviceNode.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
