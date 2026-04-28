package n0;

import J9.A;
import K9.F;
import K9.t;
import androidx.datastore.preferences.protobuf.AbstractC0743u;
import androidx.datastore.preferences.protobuf.C0732i;
import androidx.datastore.preferences.protobuf.C0748z;
import androidx.datastore.preferences.protobuf.InterfaceC0745w;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import k0.C3735a;
import k0.InterfaceC3747m;
import k0.s;
import kotlin.jvm.internal.Intrinsics;
import m0.C3904c;
import t.AbstractC4428f;

/* JADX INFO: renamed from: n0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4012i implements InterfaceC3747m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4012i f34868a = new C4012i();

    @Override // k0.InterfaceC3747m
    public final Object getDefaultValue() {
        return new C4005b(true);
    }

    @Override // k0.InterfaceC3747m
    public final Object readFrom(InputStream input, N9.d dVar) throws C3735a {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            m0.e eVarL = m0.e.l((FileInputStream) input);
            Intrinsics.checkNotNullExpressionValue(eVarL, "{\n                PreferencesProto.PreferenceMap.parseFrom(input)\n            }");
            AbstractC4009f[] pairs = new AbstractC4009f[0];
            Intrinsics.checkNotNullParameter(pairs, "pairs");
            C4005b c4005b = new C4005b(false);
            AbstractC4009f[] pairs2 = (AbstractC4009f[]) Arrays.copyOf(pairs, 0);
            Intrinsics.checkNotNullParameter(pairs2, "pairs");
            if (c4005b.f34858b.get()) {
                throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
            }
            if (pairs2.length > 0) {
                AbstractC4009f abstractC4009f = pairs2[0];
                throw null;
            }
            Map mapJ = eVarL.j();
            Intrinsics.checkNotNullExpressionValue(mapJ, "preferencesProto.preferencesMap");
            for (Map.Entry entry : mapJ.entrySet()) {
                String name = (String) entry.getKey();
                m0.i value = (m0.i) entry.getValue();
                Intrinsics.checkNotNullExpressionValue(name, "name");
                Intrinsics.checkNotNullExpressionValue(value, "value");
                int iX = value.x();
                switch (iX == 0 ? -1 : AbstractC4011h.f34867a[AbstractC4428f.d(iX)]) {
                    case -1:
                        throw new C3735a("Value case is null.");
                    case 0:
                    default:
                        throw new A0.f();
                    case 1:
                        Intrinsics.checkNotNullParameter(name, "name");
                        C4008e key = new C4008e(name);
                        Boolean boolValueOf = Boolean.valueOf(value.p());
                        Intrinsics.checkNotNullParameter(key, "key");
                        c4005b.b(key, boolValueOf);
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(name, "name");
                        C4008e key2 = new C4008e(name);
                        Float fValueOf = Float.valueOf(value.s());
                        Intrinsics.checkNotNullParameter(key2, "key");
                        c4005b.b(key2, fValueOf);
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(name, "name");
                        C4008e key3 = new C4008e(name);
                        Double dValueOf = Double.valueOf(value.r());
                        Intrinsics.checkNotNullParameter(key3, "key");
                        c4005b.b(key3, dValueOf);
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(name, "name");
                        C4008e key4 = new C4008e(name);
                        Integer numValueOf = Integer.valueOf(value.t());
                        Intrinsics.checkNotNullParameter(key4, "key");
                        c4005b.b(key4, numValueOf);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(name, "name");
                        C4008e key5 = new C4008e(name);
                        Long lValueOf = Long.valueOf(value.u());
                        Intrinsics.checkNotNullParameter(key5, "key");
                        c4005b.b(key5, lValueOf);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(name, "name");
                        C4008e key6 = new C4008e(name);
                        String strV = value.v();
                        Intrinsics.checkNotNullExpressionValue(strV, "value.string");
                        Intrinsics.checkNotNullParameter(key6, "key");
                        c4005b.b(key6, strV);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(name, "name");
                        C4008e key7 = new C4008e(name);
                        InterfaceC0745w interfaceC0745wK = value.w().k();
                        Intrinsics.checkNotNullExpressionValue(interfaceC0745wK, "value.stringSet.stringsList");
                        Set setG1 = t.g1(interfaceC0745wK);
                        Intrinsics.checkNotNullParameter(key7, "key");
                        c4005b.b(key7, setG1);
                        break;
                    case 8:
                        throw new C3735a("Value not set.");
                }
            }
            Map mapUnmodifiableMap = Collections.unmodifiableMap(c4005b.f34857a);
            Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(preferencesMap)");
            return new C4005b(F.K(mapUnmodifiableMap), true);
        } catch (C0748z e2) {
            Intrinsics.checkNotNullParameter("Unable to parse preferences proto.", PglCryptUtils.KEY_MESSAGE);
            throw new C3735a("Unable to parse preferences proto.", e2);
        }
    }

    @Override // k0.InterfaceC3747m
    public final Object writeTo(Object obj, OutputStream outputStream, N9.d dVar) throws IOException {
        AbstractC0743u abstractC0743uA;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(((C4005b) obj).f34857a);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(preferencesMap)");
        C3904c c3904cK = m0.e.k();
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            C4008e c4008e = (C4008e) entry.getKey();
            Object value = entry.getValue();
            String str = c4008e.f34863a;
            if (value instanceof Boolean) {
                m0.h hVarY = m0.i.y();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                hVarY.c();
                m0.i.m((m0.i) hVarY.f9857b, zBooleanValue);
                abstractC0743uA = hVarY.a();
                Intrinsics.checkNotNullExpressionValue(abstractC0743uA, "newBuilder().setBoolean(value).build()");
            } else if (value instanceof Float) {
                m0.h hVarY2 = m0.i.y();
                float fFloatValue = ((Number) value).floatValue();
                hVarY2.c();
                m0.i.n((m0.i) hVarY2.f9857b, fFloatValue);
                abstractC0743uA = hVarY2.a();
                Intrinsics.checkNotNullExpressionValue(abstractC0743uA, "newBuilder().setFloat(value).build()");
            } else if (value instanceof Double) {
                m0.h hVarY3 = m0.i.y();
                double dDoubleValue = ((Number) value).doubleValue();
                hVarY3.c();
                m0.i.l((m0.i) hVarY3.f9857b, dDoubleValue);
                abstractC0743uA = hVarY3.a();
                Intrinsics.checkNotNullExpressionValue(abstractC0743uA, "newBuilder().setDouble(value).build()");
            } else if (value instanceof Integer) {
                m0.h hVarY4 = m0.i.y();
                int iIntValue = ((Number) value).intValue();
                hVarY4.c();
                m0.i.o((m0.i) hVarY4.f9857b, iIntValue);
                abstractC0743uA = hVarY4.a();
                Intrinsics.checkNotNullExpressionValue(abstractC0743uA, "newBuilder().setInteger(value).build()");
            } else if (value instanceof Long) {
                m0.h hVarY5 = m0.i.y();
                long jLongValue = ((Number) value).longValue();
                hVarY5.c();
                m0.i.i((m0.i) hVarY5.f9857b, jLongValue);
                abstractC0743uA = hVarY5.a();
                Intrinsics.checkNotNullExpressionValue(abstractC0743uA, "newBuilder().setLong(value).build()");
            } else if (value instanceof String) {
                m0.h hVarY6 = m0.i.y();
                hVarY6.c();
                m0.i.j((m0.i) hVarY6.f9857b, (String) value);
                abstractC0743uA = hVarY6.a();
                Intrinsics.checkNotNullExpressionValue(abstractC0743uA, "newBuilder().setString(value).build()");
            } else {
                if (!(value instanceof Set)) {
                    throw new IllegalStateException(Intrinsics.stringPlus("PreferencesSerializer does not support type: ", value.getClass().getName()));
                }
                m0.h hVarY7 = m0.i.y();
                m0.f fVarL = m0.g.l();
                fVarL.c();
                m0.g.i((m0.g) fVarL.f9857b, (Set) value);
                hVarY7.c();
                m0.i.k((m0.i) hVarY7.f9857b, fVarL);
                abstractC0743uA = hVarY7.a();
                Intrinsics.checkNotNullExpressionValue(abstractC0743uA, "newBuilder().setStringSet(\n                    StringSet.newBuilder().addAllStrings(value as Set<String>)\n                ).build()");
            }
            c3904cK.getClass();
            str.getClass();
            c3904cK.c();
            m0.e.i((m0.e) c3904cK.f9857b).put(str, (m0.i) abstractC0743uA);
        }
        m0.e eVar = (m0.e) c3904cK.a();
        int iA = eVar.a();
        Logger logger = C0732i.f9821h;
        if (iA > 4096) {
            iA = 4096;
        }
        C0732i c0732i = new C0732i((s) outputStream, iA);
        eVar.c(c0732i);
        if (c0732i.f9826f > 0) {
            c0732i.P();
        }
        return A.f4453a;
    }
}
