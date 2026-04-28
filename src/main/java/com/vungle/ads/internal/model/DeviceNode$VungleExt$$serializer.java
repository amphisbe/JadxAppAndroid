package com.vungle.ads.internal.model;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.C0434f;
import Eb.D;
import Eb.E;
import Eb.L;
import Eb.P;
import Eb.X;
import Eb.Z;
import Eb.h0;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.ttm.player.MediaFormat;
import com.vungle.ads.internal.model.DeviceNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/DeviceNode.VungleExt.$serializer", "LEb/E;", "Lcom/vungle/ads/internal/model/DeviceNode$VungleExt;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/internal/model/DeviceNode$VungleExt;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/internal/model/DeviceNode$VungleExt;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceNode$VungleExt$$serializer implements E {
    public static final DeviceNode$VungleExt$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        DeviceNode$VungleExt$$serializer deviceNode$VungleExt$$serializer = new DeviceNode$VungleExt$$serializer();
        INSTANCE = deviceNode$VungleExt$$serializer;
        Z z3 = new Z("com.vungle.ads.internal.model.DeviceNode.VungleExt", deviceNode$VungleExt$$serializer, 22);
        z3.j("is_google_play_services_available", true);
        z3.j("app_set_id", true);
        z3.j("app_set_id_scope", true);
        z3.j("battery_level", true);
        z3.j("battery_state", true);
        z3.j("battery_saver_enabled", true);
        z3.j("connection_type", true);
        z3.j("connection_type_detail", true);
        z3.j("locale", true);
        z3.j(MediaFormat.KEY_LANGUAGE, true);
        z3.j("time_zone", true);
        z3.j("volume_level", true);
        z3.j("sound_enabled", true);
        z3.j("is_tv", true);
        z3.j("sd_card_available", true);
        z3.j("is_sideload_enabled", true);
        z3.j("gaid", true);
        z3.j("amazon_advertising_id", true);
        z3.j("sit", true);
        z3.j("oit", true);
        z3.j("ort", true);
        z3.j("obt", true);
        descriptor = z3;
    }

    private DeviceNode$VungleExt$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        l0 l0Var = l0.f2514a;
        c cVarU = AbstractC4550a.u(l0Var);
        L l9 = L.f2449a;
        c cVarU2 = AbstractC4550a.u(l9);
        c cVarU3 = AbstractC4550a.u(l0Var);
        c cVarU4 = AbstractC4550a.u(l0Var);
        c cVarU5 = AbstractC4550a.u(l0Var);
        c cVarU6 = AbstractC4550a.u(l0Var);
        c cVarU7 = AbstractC4550a.u(l0Var);
        c cVarU8 = AbstractC4550a.u(l0Var);
        c cVarU9 = AbstractC4550a.u(l0Var);
        c cVarU10 = AbstractC4550a.u(l0Var);
        P p7 = P.f2455a;
        c cVarU11 = AbstractC4550a.u(p7);
        c cVarU12 = AbstractC4550a.u(p7);
        c cVarU13 = AbstractC4550a.u(p7);
        c cVarU14 = AbstractC4550a.u(p7);
        C0434f c0434f = C0434f.f2495a;
        D d9 = D.f2435a;
        return new c[]{c0434f, cVarU, cVarU2, d9, cVarU3, l9, cVarU4, cVarU5, cVarU6, cVarU7, cVarU8, d9, l9, c0434f, l9, c0434f, cVarU9, cVarU10, cVarU11, cVarU12, cVarU13, cVarU14};
    }

    @Override // Ab.c
    public DeviceNode.VungleExt deserialize(Db.c decoder) {
        Object obj;
        int i7;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        g descriptor2 = getDescriptor();
        a aVarB = decoder.b(descriptor2);
        Object objO = null;
        Object objO2 = null;
        Object objO3 = null;
        Object objO4 = null;
        Object objO5 = null;
        Object objO6 = null;
        Object objO7 = null;
        Object objO8 = null;
        Object objO9 = null;
        Object objO10 = null;
        Object objO11 = null;
        Object objO12 = null;
        Object objO13 = null;
        float fE = 0.0f;
        float fE2 = 0.0f;
        boolean z3 = true;
        boolean zN = false;
        int iS = 0;
        int iS2 = 0;
        boolean zN2 = false;
        int iS3 = 0;
        boolean zN3 = false;
        Object objO14 = null;
        int i9 = 0;
        while (z3) {
            Object obj7 = objO14;
            int iJ = aVarB.j(descriptor2);
            switch (iJ) {
                case -1:
                    objO3 = objO3;
                    z3 = false;
                    objO12 = objO12;
                    objO = objO;
                    objO14 = obj7;
                    objO2 = objO2;
                    break;
                case 0:
                    obj2 = objO;
                    obj3 = objO2;
                    obj4 = objO3;
                    obj5 = objO12;
                    obj6 = obj7;
                    zN = aVarB.n(descriptor2, 0);
                    i9 |= 1;
                    objO3 = obj4;
                    objO14 = obj6;
                    objO12 = obj5;
                    objO2 = obj3;
                    objO = obj2;
                    break;
                case 1:
                    obj2 = objO;
                    obj3 = objO2;
                    obj4 = objO3;
                    obj6 = obj7;
                    obj5 = objO12;
                    objO13 = aVarB.o(descriptor2, 1, l0.f2514a, objO13);
                    i9 |= 2;
                    objO3 = obj4;
                    objO14 = obj6;
                    objO12 = obj5;
                    objO2 = obj3;
                    objO = obj2;
                    break;
                case 2:
                    obj2 = objO;
                    obj3 = objO2;
                    objO14 = aVarB.o(descriptor2, 2, L.f2449a, obj7);
                    i9 |= 4;
                    objO3 = objO3;
                    objO2 = obj3;
                    objO = obj2;
                    break;
                case 3:
                    obj2 = objO;
                    fE = aVarB.E(descriptor2, 3);
                    i9 |= 8;
                    objO14 = obj7;
                    objO = obj2;
                    break;
                case 4:
                    obj2 = objO;
                    objO3 = aVarB.o(descriptor2, 4, l0.f2514a, objO3);
                    i9 |= 16;
                    objO14 = obj7;
                    objO = obj2;
                    break;
                case 5:
                    iS = aVarB.s(descriptor2, 5);
                    i9 |= 32;
                    objO14 = obj7;
                    break;
                case 6:
                    obj = objO3;
                    objO4 = aVarB.o(descriptor2, 6, l0.f2514a, objO4);
                    i9 |= 64;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 7:
                    obj = objO3;
                    objO5 = aVarB.o(descriptor2, 7, l0.f2514a, objO5);
                    i9 |= 128;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 8:
                    obj = objO3;
                    objO6 = aVarB.o(descriptor2, 8, l0.f2514a, objO6);
                    i9 |= 256;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 9:
                    obj = objO3;
                    objO7 = aVarB.o(descriptor2, 9, l0.f2514a, objO7);
                    i9 |= 512;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 10:
                    obj = objO3;
                    objO8 = aVarB.o(descriptor2, 10, l0.f2514a, objO8);
                    i9 |= 1024;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 11:
                    fE2 = aVarB.E(descriptor2, 11);
                    i9 |= 2048;
                    objO14 = obj7;
                    break;
                case 12:
                    iS2 = aVarB.s(descriptor2, 12);
                    i9 |= 4096;
                    objO14 = obj7;
                    break;
                case 13:
                    zN2 = aVarB.n(descriptor2, 13);
                    i9 |= 8192;
                    objO14 = obj7;
                    break;
                case 14:
                    iS3 = aVarB.s(descriptor2, 14);
                    i9 |= 16384;
                    objO14 = obj7;
                    break;
                case 15:
                    zN3 = aVarB.n(descriptor2, 15);
                    i9 |= 32768;
                    objO14 = obj7;
                    break;
                case 16:
                    obj = objO3;
                    objO9 = aVarB.o(descriptor2, 16, l0.f2514a, objO9);
                    i7 = 65536;
                    i9 |= i7;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 17:
                    obj = objO3;
                    objO10 = aVarB.o(descriptor2, 17, l0.f2514a, objO10);
                    i7 = 131072;
                    i9 |= i7;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 18:
                    obj = objO3;
                    objO11 = aVarB.o(descriptor2, 18, P.f2455a, objO11);
                    i7 = 262144;
                    i9 |= i7;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 19:
                    obj = objO3;
                    objO12 = aVarB.o(descriptor2, 19, P.f2455a, objO12);
                    i7 = 524288;
                    i9 |= i7;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 20:
                    obj = objO3;
                    objO2 = aVarB.o(descriptor2, 20, P.f2455a, objO2);
                    i7 = 1048576;
                    i9 |= i7;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                case 21:
                    obj = objO3;
                    objO = aVarB.o(descriptor2, 21, P.f2455a, objO);
                    i7 = 2097152;
                    i9 |= i7;
                    objO14 = obj7;
                    objO3 = obj;
                    break;
                default:
                    throw new m(iJ);
            }
        }
        Object obj8 = objO;
        Object obj9 = objO2;
        Object obj10 = objO12;
        aVarB.c(descriptor2);
        return new DeviceNode.VungleExt(i9, zN, (String) objO13, (Integer) objO14, fE, (String) objO3, iS, (String) objO4, (String) objO5, (String) objO6, (String) objO7, (String) objO8, fE2, iS2, zN2, iS3, zN3, (String) objO9, (String) objO10, (Long) objO11, (Long) obj10, (Long) obj9, (Long) obj8, (h0) null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, DeviceNode.VungleExt value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        DeviceNode.VungleExt.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
