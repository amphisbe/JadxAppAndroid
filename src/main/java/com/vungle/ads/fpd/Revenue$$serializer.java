package com.vungle.ads.fpd;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.C0431c;
import Eb.C0434f;
import Eb.D;
import Eb.E;
import Eb.X;
import Eb.Z;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/fpd/Revenue.$serializer", "LEb/E;", "Lcom/vungle/ads/fpd/Revenue;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/fpd/Revenue;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/fpd/Revenue;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Revenue$$serializer implements E {
    public static final Revenue$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        Revenue$$serializer revenue$$serializer = new Revenue$$serializer();
        INSTANCE = revenue$$serializer;
        Z z3 = new Z("com.vungle.ads.fpd.Revenue", revenue$$serializer, 17);
        z3.j("total_earnings_usd", true);
        z3.j("earnings_by_placement_usd", true);
        z3.j("top_n_adomain", true);
        z3.j("is_user_a_purchaser", true);
        z3.j("is_user_a_subscriber", true);
        z3.j("last_7_days_total_spend_usd", true);
        z3.j("last_7_days_median_spend_usd", true);
        z3.j("last_7_days_mean_spend_usd", true);
        z3.j("last_30_days_total_spend_usd", true);
        z3.j("last_30_days_median_spend_usd", true);
        z3.j("last_30_days_mean_spend_usd", true);
        z3.j("last_7_days_user_pltv_usd", true);
        z3.j("last_7_days_user_ltv_usd", true);
        z3.j("last_30_days_user_pltv_usd", true);
        z3.j("last_30_days_user_ltv_usd", true);
        z3.j("last_7_days_placement_fill_rate", true);
        z3.j("last_30_days_placement_fill_rate", true);
        descriptor = z3;
    }

    private Revenue$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        D d9 = D.f2435a;
        c cVarU = AbstractC4550a.u(d9);
        c cVarU2 = AbstractC4550a.u(d9);
        c cVarU3 = AbstractC4550a.u(new C0431c(l0.f2514a, 0));
        C0434f c0434f = C0434f.f2495a;
        return new c[]{cVarU, cVarU2, cVarU3, AbstractC4550a.u(c0434f), AbstractC4550a.u(c0434f), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(d9)};
    }

    @Override // Ab.c
    public Revenue deserialize(Db.c decoder) {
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
        Object objO14 = null;
        Object objO15 = null;
        Object objO16 = null;
        Object objO17 = null;
        int i9 = 0;
        boolean z3 = true;
        while (z3) {
            Object obj7 = objO6;
            int iJ = aVarB.j(descriptor2);
            switch (iJ) {
                case -1:
                    z3 = false;
                    objO3 = objO3;
                    objO17 = objO17;
                    objO6 = obj7;
                    objO7 = objO7;
                    objO = objO;
                    objO4 = objO4;
                    objO5 = objO5;
                    objO14 = objO14;
                    objO13 = objO13;
                    break;
                case 0:
                    obj2 = objO;
                    obj3 = objO5;
                    obj4 = objO17;
                    i9 |= 1;
                    objO6 = obj7;
                    objO3 = objO3;
                    objO13 = objO13;
                    objO4 = objO4;
                    objO14 = aVarB.o(descriptor2, 0, D.f2435a, objO14);
                    objO7 = objO7;
                    objO2 = objO2;
                    objO5 = obj3;
                    objO17 = obj4;
                    objO = obj2;
                    break;
                case 1:
                    Object obj8 = objO;
                    obj5 = objO5;
                    objO15 = aVarB.o(descriptor2, 1, D.f2435a, objO15);
                    i9 |= 2;
                    objO6 = obj7;
                    objO3 = objO3;
                    objO2 = objO2;
                    objO4 = objO4;
                    objO17 = objO17;
                    objO7 = objO7;
                    objO = obj8;
                    objO5 = obj5;
                    break;
                case 2:
                    obj2 = objO;
                    obj3 = objO5;
                    obj4 = objO17;
                    objO16 = aVarB.o(descriptor2, 2, new C0431c(l0.f2514a, 0), objO16);
                    i9 |= 4;
                    objO6 = obj7;
                    objO7 = objO7;
                    objO2 = objO2;
                    objO4 = objO4;
                    objO5 = obj3;
                    objO17 = obj4;
                    objO = obj2;
                    break;
                case 3:
                    obj6 = objO4;
                    obj5 = objO5;
                    objO17 = aVarB.o(descriptor2, 3, C0434f.f2495a, objO17);
                    i9 |= 8;
                    objO6 = obj7;
                    objO7 = objO7;
                    objO = objO;
                    objO4 = obj6;
                    objO5 = obj5;
                    break;
                case 4:
                    obj5 = objO5;
                    obj6 = objO4;
                    objO6 = aVarB.o(descriptor2, 4, C0434f.f2495a, obj7);
                    i9 |= 16;
                    objO7 = objO7;
                    objO4 = obj6;
                    objO5 = obj5;
                    break;
                case 5:
                    obj5 = objO5;
                    objO7 = aVarB.o(descriptor2, 5, D.f2435a, objO7);
                    i9 |= 32;
                    objO6 = obj7;
                    objO5 = obj5;
                    break;
                case 6:
                    obj = objO7;
                    objO8 = aVarB.o(descriptor2, 6, D.f2435a, objO8);
                    i9 |= 64;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 7:
                    obj = objO7;
                    objO9 = aVarB.o(descriptor2, 7, D.f2435a, objO9);
                    i9 |= 128;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 8:
                    obj = objO7;
                    objO10 = aVarB.o(descriptor2, 8, D.f2435a, objO10);
                    i9 |= 256;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 9:
                    obj = objO7;
                    objO11 = aVarB.o(descriptor2, 9, D.f2435a, objO11);
                    i9 |= 512;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 10:
                    obj = objO7;
                    objO12 = aVarB.o(descriptor2, 10, D.f2435a, objO12);
                    i9 |= 1024;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 11:
                    obj = objO7;
                    objO13 = aVarB.o(descriptor2, 11, D.f2435a, objO13);
                    i9 |= 2048;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 12:
                    obj = objO7;
                    objO3 = aVarB.o(descriptor2, 12, D.f2435a, objO3);
                    i9 |= 4096;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 13:
                    obj = objO7;
                    objO2 = aVarB.o(descriptor2, 13, D.f2435a, objO2);
                    i9 |= 8192;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 14:
                    obj = objO7;
                    objO = aVarB.o(descriptor2, 14, D.f2435a, objO);
                    i9 |= 16384;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 15:
                    obj = objO7;
                    objO4 = aVarB.o(descriptor2, 15, D.f2435a, objO4);
                    i7 = 32768;
                    i9 |= i7;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                case 16:
                    obj = objO7;
                    objO5 = aVarB.o(descriptor2, 16, D.f2435a, objO5);
                    i7 = 65536;
                    i9 |= i7;
                    objO6 = obj7;
                    objO7 = obj;
                    break;
                default:
                    throw new m(iJ);
            }
        }
        Object obj9 = objO3;
        Object obj10 = objO;
        Object obj11 = objO4;
        Object obj12 = objO5;
        Object obj13 = objO7;
        Object obj14 = objO17;
        Object obj15 = objO14;
        aVarB.c(descriptor2);
        return new Revenue(i9, (Float) obj15, (Float) objO15, (List) objO16, (Boolean) obj14, (Boolean) objO6, (Float) obj13, (Float) objO8, (Float) objO9, (Float) objO10, (Float) objO11, (Float) objO12, (Float) objO13, (Float) obj9, (Float) objO2, (Float) obj10, (Float) obj11, (Float) obj12, null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, Revenue value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        Revenue.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
