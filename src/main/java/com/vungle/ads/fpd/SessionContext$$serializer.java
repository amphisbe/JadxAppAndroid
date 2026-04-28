package com.vungle.ads.fpd;

import Ab.c;
import Ab.m;
import Cb.g;
import Db.a;
import Db.b;
import Db.d;
import Eb.C0431c;
import Eb.D;
import Eb.E;
import Eb.L;
import Eb.X;
import Eb.Z;
import Eb.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/fpd/SessionContext.$serializer", "LEb/E;", "Lcom/vungle/ads/fpd/SessionContext;", "<init>", "()V", "", "LAb/c;", "childSerializers", "()[LAb/c;", "LDb/c;", "decoder", "deserialize", "(LDb/c;)Lcom/vungle/ads/fpd/SessionContext;", "LDb/d;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "LJ9/A;", "serialize", "(LDb/d;Lcom/vungle/ads/fpd/SessionContext;)V", "LCb/g;", "getDescriptor", "()LCb/g;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SessionContext$$serializer implements E {
    public static final SessionContext$$serializer INSTANCE;
    public static final /* synthetic */ g descriptor;

    static {
        SessionContext$$serializer sessionContext$$serializer = new SessionContext$$serializer();
        INSTANCE = sessionContext$$serializer;
        Z z3 = new Z("com.vungle.ads.fpd.SessionContext", sessionContext$$serializer, 12);
        z3.j("level_percentile", true);
        z3.j("page", true);
        z3.j("time_spent", true);
        z3.j("signup_date", true);
        z3.j("user_score_percentile", true);
        z3.j(TTVideoEngineInterface.PLAY_API_KEY_USERID, true);
        z3.j("friends", true);
        z3.j("user_level_percentile", true);
        z3.j("health_percentile", true);
        z3.j("session_start_time", true);
        z3.j("session_duration", true);
        z3.j("in_game_purchases_usd", true);
        descriptor = z3;
    }

    private SessionContext$$serializer() {
    }

    @Override // Eb.E
    public c[] childSerializers() {
        D d9 = D.f2435a;
        c cVarU = AbstractC4550a.u(d9);
        l0 l0Var = l0.f2514a;
        c cVarU2 = AbstractC4550a.u(l0Var);
        L l9 = L.f2449a;
        return new c[]{cVarU, cVarU2, AbstractC4550a.u(l9), AbstractC4550a.u(l9), AbstractC4550a.u(d9), AbstractC4550a.u(l0Var), AbstractC4550a.u(new C0431c(l0Var, 0)), AbstractC4550a.u(d9), AbstractC4550a.u(d9), AbstractC4550a.u(l9), AbstractC4550a.u(l9), AbstractC4550a.u(d9)};
    }

    @Override // Ab.c
    public SessionContext deserialize(Db.c decoder) {
        Object obj;
        Object obj2;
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
        int i7 = 0;
        boolean z3 = true;
        while (z3) {
            int iJ = aVarB.j(descriptor2);
            switch (iJ) {
                case -1:
                    obj2 = objO12;
                    z3 = false;
                    objO12 = obj2;
                    break;
                case 0:
                    obj2 = objO12;
                    objO = aVarB.o(descriptor2, 0, D.f2435a, objO);
                    i7 |= 1;
                    objO12 = obj2;
                    break;
                case 1:
                    obj = objO;
                    objO2 = aVarB.o(descriptor2, 1, l0.f2514a, objO2);
                    i7 |= 2;
                    objO = obj;
                    break;
                case 2:
                    obj = objO;
                    objO3 = aVarB.o(descriptor2, 2, L.f2449a, objO3);
                    i7 |= 4;
                    objO = obj;
                    break;
                case 3:
                    obj = objO;
                    objO4 = aVarB.o(descriptor2, 3, L.f2449a, objO4);
                    i7 |= 8;
                    objO = obj;
                    break;
                case 4:
                    obj = objO;
                    objO5 = aVarB.o(descriptor2, 4, D.f2435a, objO5);
                    i7 |= 16;
                    objO = obj;
                    break;
                case 5:
                    obj = objO;
                    objO6 = aVarB.o(descriptor2, 5, l0.f2514a, objO6);
                    i7 |= 32;
                    objO = obj;
                    break;
                case 6:
                    obj2 = objO12;
                    objO7 = aVarB.o(descriptor2, 6, new C0431c(l0.f2514a, 0), objO7);
                    i7 |= 64;
                    objO = objO;
                    objO12 = obj2;
                    break;
                case 7:
                    obj = objO;
                    objO8 = aVarB.o(descriptor2, 7, D.f2435a, objO8);
                    i7 |= 128;
                    objO = obj;
                    break;
                case 8:
                    obj = objO;
                    objO9 = aVarB.o(descriptor2, 8, D.f2435a, objO9);
                    i7 |= 256;
                    objO = obj;
                    break;
                case 9:
                    obj = objO;
                    objO10 = aVarB.o(descriptor2, 9, L.f2449a, objO10);
                    i7 |= 512;
                    objO = obj;
                    break;
                case 10:
                    obj = objO;
                    objO11 = aVarB.o(descriptor2, 10, L.f2449a, objO11);
                    i7 |= 1024;
                    objO = obj;
                    break;
                case 11:
                    obj = objO;
                    objO12 = aVarB.o(descriptor2, 11, D.f2435a, objO12);
                    i7 |= 2048;
                    objO = obj;
                    break;
                default:
                    throw new m(iJ);
            }
        }
        aVarB.c(descriptor2);
        return new SessionContext(i7, (Float) objO, (String) objO2, (Integer) objO3, (Integer) objO4, (Float) objO5, (String) objO6, (List) objO7, (Float) objO8, (Float) objO9, (Integer) objO10, (Integer) objO11, (Float) objO12, null);
    }

    @Override // Ab.c
    public g getDescriptor() {
        return descriptor;
    }

    @Override // Ab.c
    public void serialize(d encoder, SessionContext value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        g descriptor2 = getDescriptor();
        b bVarB = encoder.b(descriptor2);
        SessionContext.write$Self(value, bVarB, descriptor2);
        bVarB.c(descriptor2);
    }

    @Override // Eb.E
    public c[] typeParametersSerializers() {
        return X.f2471b;
    }
}
