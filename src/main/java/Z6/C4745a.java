package z6;

import K6.d;
import R1.q;
import android.util.Base64;
import android.util.JsonReader;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m.AbstractC3879d;
import y0.C4652n;
import y6.A0;
import y6.B0;
import y6.C0;
import y6.C4676A;
import y6.C4677B;
import y6.C4678C;
import y6.C4679D;
import y6.C4680E;
import y6.C4681a;
import y6.C4682a0;
import y6.C4683b;
import y6.C4685c;
import y6.C4686c0;
import y6.C4687d;
import y6.C4688d0;
import y6.C4689e;
import y6.C4691f;
import y6.C4692f0;
import y6.C4693g;
import y6.C4694g0;
import y6.C4695h;
import y6.C4696h0;
import y6.C4697i;
import y6.C4698i0;
import y6.C4699j;
import y6.C4700j0;
import y6.C4701k;
import y6.C4702k0;
import y6.C4703l;
import y6.C4705m;
import y6.C4707n;
import y6.C4709o;
import y6.C4711p;
import y6.C4712q;
import y6.C4713s;
import y6.C4714t;
import y6.C4715u;
import y6.C4716v;
import y6.C4717w;
import y6.C4718x;
import y6.C4719y;
import y6.C4720z;
import y6.D0;
import y6.E0;
import y6.F;
import y6.F0;
import y6.G;
import y6.G0;
import y6.H;
import y6.H0;
import y6.I;
import y6.I0;
import y6.J;
import y6.J0;
import y6.K;
import y6.K0;
import y6.L;
import y6.L0;
import y6.M;
import y6.M0;
import y6.N;
import y6.N0;
import y6.O0;
import y6.P;
import y6.Q;
import y6.S;
import y6.T;
import y6.U;
import y6.V;
import y6.W;
import y6.X;
import y6.Y;
import y6.Z;
import y6.p0;
import y6.q0;
import y6.r;
import y6.r0;
import y6.s0;
import y6.t0;
import y6.u0;
import y6.v0;
import y6.w0;
import y6.x0;
import y6.y0;
import y6.z0;

/* JADX INFO: renamed from: z6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4745a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f39938a;

    static {
        d dVar = new d();
        C4687d c4687d = C4687d.f39599a;
        dVar.a(O0.class, c4687d);
        dVar.a(C4677B.class, c4687d);
        C4699j c4699j = C4699j.f39652a;
        dVar.a(N0.class, c4699j);
        dVar.a(J.class, c4699j);
        C4693g c4693g = C4693g.f39626a;
        dVar.a(v0.class, c4693g);
        dVar.a(K.class, c4693g);
        C4695h c4695h = C4695h.f39636a;
        dVar.a(u0.class, c4695h);
        dVar.a(L.class, c4695h);
        C4720z c4720z = C4720z.f39767a;
        dVar.a(M0.class, c4720z);
        dVar.a(C4702k0.class, c4720z);
        C4719y c4719y = C4719y.f39762a;
        dVar.a(L0.class, c4719y);
        dVar.a(C4700j0.class, c4719y);
        C4697i c4697i = C4697i.f39638a;
        dVar.a(w0.class, c4697i);
        dVar.a(N.class, c4697i);
        C4714t c4714t = C4714t.f39740a;
        dVar.a(K0.class, c4714t);
        dVar.a(P.class, c4714t);
        C4701k c4701k = C4701k.f39667a;
        dVar.a(E0.class, c4701k);
        dVar.a(Q.class, c4701k);
        C4705m c4705m = C4705m.f39684a;
        dVar.a(C0.class, c4705m);
        dVar.a(S.class, c4705m);
        C4711p c4711p = C4711p.f39718a;
        dVar.a(B0.class, c4711p);
        dVar.a(W.class, c4711p);
        C4712q c4712q = C4712q.f39722a;
        dVar.a(A0.class, c4712q);
        dVar.a(Y.class, c4712q);
        C4707n c4707n = C4707n.f39696a;
        dVar.a(y0.class, c4707n);
        dVar.a(U.class, c4707n);
        C4683b c4683b = C4683b.f39574a;
        dVar.a(q0.class, c4683b);
        dVar.a(C4679D.class, c4683b);
        C4681a c4681a = C4681a.f39566a;
        dVar.a(p0.class, c4681a);
        dVar.a(C4680E.class, c4681a);
        C4709o c4709o = C4709o.f39711a;
        dVar.a(z0.class, c4709o);
        dVar.a(V.class, c4709o);
        C4703l c4703l = C4703l.f39676a;
        dVar.a(x0.class, c4703l);
        dVar.a(T.class, c4703l);
        C4685c c4685c = C4685c.f39590a;
        dVar.a(r0.class, c4685c);
        dVar.a(F.class, c4685c);
        r rVar = r.f39728a;
        dVar.a(D0.class, rVar);
        dVar.a(C4682a0.class, rVar);
        C4713s c4713s = C4713s.f39733a;
        dVar.a(F0.class, c4713s);
        dVar.a(C4686c0.class, c4713s);
        C4715u c4715u = C4715u.f39747a;
        dVar.a(G0.class, c4715u);
        dVar.a(C4688d0.class, c4715u);
        C4718x c4718x = C4718x.f39760a;
        dVar.a(J0.class, c4718x);
        dVar.a(C4696h0.class, c4718x);
        C4716v c4716v = C4716v.f39752a;
        dVar.a(I0.class, c4716v);
        dVar.a(C4692f0.class, c4716v);
        C4717w c4717w = C4717w.f39757a;
        dVar.a(H0.class, c4717w);
        dVar.a(C4694g0.class, c4717w);
        C4689e c4689e = C4689e.f39611a;
        dVar.a(t0.class, c4689e);
        dVar.a(G.class, c4689e);
        C4691f c4691f = C4691f.f39619a;
        dVar.a(s0.class, c4691f);
        dVar.a(H.class, c4691f);
        dVar.f4724d = true;
        f39938a = new q(dVar, 22);
    }

    public static Y a(JsonReader jsonReader) throws IOException {
        X x3 = new X();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    x3.f39553d = jsonReader.nextLong();
                    x3.f39555f = (byte) (x3.f39555f | 2);
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null symbol");
                    }
                    x3.f39551b = strNextString;
                    break;
                    break;
                case "pc":
                    x3.f39550a = jsonReader.nextLong();
                    x3.f39555f = (byte) (x3.f39555f | 1);
                    break;
                case "file":
                    x3.f39552c = jsonReader.nextString();
                    break;
                case "importance":
                    x3.f39554e = jsonReader.nextInt();
                    x3.f39555f = (byte) (x3.f39555f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return x3.a();
    }

    public static F b(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    throw new NullPointerException("Null key");
                }
            } else if (strNextName.equals(AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
                strNextString2 = jsonReader.nextString();
                if (strNextString2 == null) {
                    throw new NullPointerException("Null value");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && strNextString2 != null) {
            return new F(strNextString, strNextString2);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" key");
        }
        if (strNextString2 == null) {
            sb2.append(" value");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }

    public static C4679D c(JsonReader jsonReader) throws IOException {
        C4678C c4678c = new C4678C();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    c4678c.f39445i = d(jsonReader, new C4652n(18));
                    break;
                case "pid":
                    c4678c.f39437a = jsonReader.nextInt();
                    c4678c.j = (byte) (c4678c.j | 1);
                    break;
                case "pss":
                    c4678c.f39441e = jsonReader.nextLong();
                    c4678c.j = (byte) (c4678c.j | 8);
                    break;
                case "rss":
                    c4678c.f39442f = jsonReader.nextLong();
                    c4678c.j = (byte) (c4678c.j | 16);
                    break;
                case "timestamp":
                    c4678c.f39443g = jsonReader.nextLong();
                    c4678c.j = (byte) (c4678c.j | 32);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    c4678c.f39438b = strNextString;
                    break;
                    break;
                case "reasonCode":
                    c4678c.f39439c = jsonReader.nextInt();
                    c4678c.j = (byte) (c4678c.j | 2);
                    break;
                case "traceFile":
                    c4678c.f39444h = jsonReader.nextString();
                    break;
                case "importance":
                    c4678c.f39440d = jsonReader.nextInt();
                    c4678c.j = (byte) (c4678c.j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c4678c.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List d(android.util.JsonReader r21, y0.C4652n r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1074
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z6.C4745a.d(android.util.JsonReader, y0.n):java.util.List");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static y6.P e(android.util.JsonReader r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z6.C4745a.e(android.util.JsonReader):y6.P");
    }

    public static U f(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        int iNextInt = 0;
        String str = null;
        String strNextString = null;
        List list = null;
        U uF = null;
        byte b8 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    List listD = d(jsonReader, new C4652n(23));
                    if (listD == null) {
                        throw new NullPointerException("Null frames");
                    }
                    list = listD;
                    break;
                    break;
                case "reason":
                    strNextString = jsonReader.nextString();
                    break;
                case "type":
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null type");
                    }
                    str = strNextString2;
                    break;
                    break;
                case "causedBy":
                    uF = f(jsonReader);
                    break;
                case "overflowCount":
                    iNextInt = jsonReader.nextInt();
                    b8 = (byte) (b8 | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (b8 == 1 && str != null && list != null) {
            return new U(str, strNextString, list, uF, iNextInt);
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            sb2.append(" type");
        }
        if (list == null) {
            sb2.append(" frames");
        }
        if ((b8 & 1) == 0) {
            sb2.append(" overflowCount");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }

    public static C4682a0 g(JsonReader jsonReader) throws IOException {
        Z z3 = new Z();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    z3.f39562b = jsonReader.nextInt();
                    z3.f39565e = (byte) (z3.f39565e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    z3.f39561a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    z3.f39564d = jsonReader.nextBoolean();
                    z3.f39565e = (byte) (z3.f39565e | 4);
                    break;
                case "importance":
                    z3.f39563c = jsonReader.nextInt();
                    z3.f39565e = (byte) (z3.f39565e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return z3.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public static C4677B h(JsonReader jsonReader) throws IOException {
        ?? r10;
        byte b8;
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15 = 4;
        boolean z3 = false;
        Charset charset = O0.f39516a;
        C4676A c4676a = new C4676A();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName.hashCode()) {
                case -2118372775:
                    r10 = !strNextName.equals("ndkPayload") ? -1 : z3;
                    break;
                case -1962630338:
                    r10 = !strNextName.equals("sdkVersion") ? -1 : 1;
                    break;
                case -1907185581:
                    r10 = !strNextName.equals("appQualitySessionId") ? -1 : 2;
                    break;
                case -1375141843:
                    r10 = !strNextName.equals("appExitInfo") ? -1 : 3;
                    break;
                case -911706486:
                    r10 = !strNextName.equals("buildVersion") ? -1 : b15;
                    break;
                case -401988390:
                    r10 = !strNextName.equals("firebaseAuthenticationToken") ? -1 : 5;
                    break;
                case 344431858:
                    r10 = !strNextName.equals("gmpAppId") ? -1 : 6;
                    break;
                case 719853845:
                    r10 = !strNextName.equals("installationUuid") ? -1 : 7;
                    break;
                case 1047652060:
                    r10 = !strNextName.equals("firebaseInstallationId") ? -1 : 8;
                    break;
                case 1874684019:
                    r10 = !strNextName.equals("platform") ? -1 : 9;
                    break;
                case 1975623094:
                    r10 = !strNextName.equals("displayVersion") ? -1 : 10;
                    break;
                case 1984987798:
                    r10 = !strNextName.equals("session") ? -1 : 11;
                    break;
                default:
                    r10 = -1;
                    break;
            }
            switch (r10) {
                case 0:
                    b8 = b15;
                    jsonReader.beginObject();
                    List listD = null;
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            listD = d(jsonReader, new C4652n(19));
                            if (listD == null) {
                                throw new NullPointerException("Null files");
                            }
                        } else if (strNextName2.equals("orgId")) {
                            strNextString = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (listD == null) {
                        throw new IllegalStateException("Missing required properties: files");
                    }
                    c4676a.k = new G(listD, strNextString);
                    continue;
                    b15 = b8;
                    z3 = false;
                    break;
                    break;
                case 1:
                    b8 = b15;
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null sdkVersion");
                    }
                    c4676a.f39416a = strNextString2;
                    break;
                    break;
                case 2:
                    b8 = b15;
                    c4676a.f39422g = jsonReader.nextString();
                    break;
                case 3:
                    b8 = b15;
                    c4676a.f39425l = c(jsonReader);
                    break;
                case 4:
                    b8 = b15;
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null buildVersion");
                    }
                    c4676a.f39423h = strNextString3;
                    break;
                    break;
                case 5:
                    b8 = b15;
                    c4676a.f39421f = jsonReader.nextString();
                    break;
                case 6:
                    b8 = b15;
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null gmpAppId");
                    }
                    c4676a.f39417b = strNextString4;
                    break;
                    break;
                case 7:
                    b8 = b15;
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        throw new NullPointerException("Null installationUuid");
                    }
                    c4676a.f39419d = strNextString5;
                    break;
                    break;
                case 8:
                    b8 = b15;
                    c4676a.f39420e = jsonReader.nextString();
                    break;
                case 9:
                    b8 = b15;
                    c4676a.f39418c = jsonReader.nextInt();
                    c4676a.f39426m = (byte) (c4676a.f39426m | 1);
                    break;
                case 10:
                    b8 = b15;
                    String strNextString6 = jsonReader.nextString();
                    if (strNextString6 == null) {
                        throw new NullPointerException("Null displayVersion");
                    }
                    c4676a.f39424i = strNextString6;
                    break;
                    break;
                case 11:
                    I i7 = new I();
                    i7.f39469f = z3;
                    i7.f39474m = (byte) (i7.f39474m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3.hashCode()) {
                            case -2128794476:
                                b10 = !strNextName3.equals("startedAt") ? (byte) -1 : (byte) 0;
                                break;
                            case -1907185581:
                                b10 = !strNextName3.equals("appQualitySessionId") ? (byte) -1 : (byte) 1;
                                break;
                            case -1618432855:
                                b10 = !strNextName3.equals("identifier") ? (byte) -1 : (byte) 2;
                                break;
                            case -1606742899:
                                b10 = !strNextName3.equals("endedAt") ? (byte) -1 : (byte) 3;
                                break;
                            case -1335157162:
                                b10 = !strNextName3.equals("device") ? (byte) -1 : b15;
                                break;
                            case -1291329255:
                                b10 = !strNextName3.equals("events") ? (byte) -1 : (byte) 5;
                                break;
                            case 3556:
                                b10 = !strNextName3.equals("os") ? (byte) -1 : (byte) 6;
                                break;
                            case 96801:
                                b10 = !strNextName3.equals(MBridgeConstans.DYNAMIC_VIEW_WX_APP) ? (byte) -1 : (byte) 7;
                                break;
                            case 3599307:
                                b10 = !strNextName3.equals("user") ? (byte) -1 : (byte) 8;
                                break;
                            case 286956243:
                                b10 = !strNextName3.equals("generator") ? (byte) -1 : (byte) 9;
                                break;
                            case 1025385094:
                                b10 = !strNextName3.equals("crashed") ? (byte) -1 : (byte) 10;
                                break;
                            case 2047016109:
                                b10 = !strNextName3.equals("generatorType") ? (byte) -1 : (byte) 11;
                                break;
                            default:
                                b10 = -1;
                                break;
                        }
                        switch (b10) {
                            case 0:
                                b11 = b15;
                                i7.f39467d = jsonReader.nextLong();
                                i7.f39474m = (byte) (i7.f39474m | 1);
                                b15 = b11;
                                break;
                            case 1:
                                b11 = b15;
                                i7.f39466c = jsonReader.nextString();
                                b15 = b11;
                                break;
                            case 2:
                                b11 = b15;
                                i7.f39465b = new String(Base64.decode(jsonReader.nextString(), 2), O0.f39516a);
                                b15 = b11;
                                break;
                            case 3:
                                b11 = b15;
                                i7.f39468e = Long.valueOf(jsonReader.nextLong());
                                b15 = b11;
                                break;
                            case 4:
                                M m3 = new M();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4.hashCode()) {
                                        case -1981332476:
                                            b12 = !strNextName4.equals("simulator") ? (byte) -1 : (byte) 0;
                                            break;
                                        case -1969347631:
                                            b12 = !strNextName4.equals("manufacturer") ? (byte) -1 : (byte) 1;
                                            break;
                                        case 112670:
                                            b12 = !strNextName4.equals("ram") ? (byte) -1 : (byte) 2;
                                            break;
                                        case 3002454:
                                            b12 = !strNextName4.equals("arch") ? (byte) -1 : (byte) 3;
                                            break;
                                        case 81784169:
                                            b12 = !strNextName4.equals("diskSpace") ? (byte) -1 : b15;
                                            break;
                                        case 94848180:
                                            b12 = !strNextName4.equals("cores") ? (byte) -1 : (byte) 5;
                                            break;
                                        case 104069929:
                                            b12 = !strNextName4.equals("model") ? (byte) -1 : (byte) 6;
                                            break;
                                        case 109757585:
                                            b12 = !strNextName4.equals("state") ? (byte) -1 : (byte) 7;
                                            break;
                                        case 2078953423:
                                            b12 = !strNextName4.equals("modelClass") ? (byte) -1 : (byte) 8;
                                            break;
                                        default:
                                            b12 = -1;
                                            break;
                                    }
                                    switch (b12) {
                                        case 0:
                                            b13 = b15;
                                            m3.f39496f = jsonReader.nextBoolean();
                                            m3.j = (byte) (m3.j | 16);
                                            b15 = b13;
                                            break;
                                        case 1:
                                            b13 = b15;
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                throw new NullPointerException("Null manufacturer");
                                            }
                                            m3.f39498h = strNextString7;
                                            b15 = b13;
                                            break;
                                            break;
                                        case 2:
                                            m3.f39494d = jsonReader.nextLong();
                                            b13 = 4;
                                            m3.j = (byte) (m3.j | 4);
                                            b15 = b13;
                                            break;
                                        case 3:
                                            m3.f39491a = jsonReader.nextInt();
                                            m3.j = (byte) (m3.j | 1);
                                            b13 = b15;
                                            b15 = b13;
                                            break;
                                        case 4:
                                            m3.f39495e = jsonReader.nextLong();
                                            m3.j = (byte) (m3.j | 8);
                                            b13 = b15;
                                            b15 = b13;
                                            break;
                                        case 5:
                                            m3.f39493c = jsonReader.nextInt();
                                            m3.j = (byte) (m3.j | 2);
                                            b13 = b15;
                                            b15 = b13;
                                            break;
                                        case 6:
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                throw new NullPointerException("Null model");
                                            }
                                            m3.f39492b = strNextString8;
                                            b13 = b15;
                                            b15 = b13;
                                            break;
                                            break;
                                        case 7:
                                            m3.f39497g = jsonReader.nextInt();
                                            m3.j = (byte) (m3.j | 32);
                                            b13 = b15;
                                            b15 = b13;
                                            break;
                                        case 8:
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                throw new NullPointerException("Null modelClass");
                                            }
                                            m3.f39499i = strNextString9;
                                            b13 = b15;
                                            b15 = b13;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            b13 = b15;
                                            b15 = b13;
                                            break;
                                    }
                                }
                                b11 = b15;
                                jsonReader.endObject();
                                i7.j = m3.a();
                                b15 = b11;
                                break;
                            case 5:
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(e(jsonReader));
                                }
                                jsonReader.endArray();
                                i7.k = Collections.unmodifiableList(arrayList);
                                b11 = b15;
                                b15 = b11;
                                break;
                            case 6:
                                C4698i0 c4698i0 = new C4698i0();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            String strNextString10 = jsonReader.nextString();
                                            if (strNextString10 == null) {
                                                throw new NullPointerException("Null buildVersion");
                                            }
                                            c4698i0.f39649c = strNextString10;
                                            break;
                                            break;
                                        case "jailbroken":
                                            c4698i0.f39650d = jsonReader.nextBoolean();
                                            c4698i0.f39651e = (byte) (c4698i0.f39651e | 2);
                                            break;
                                        case "version":
                                            String strNextString11 = jsonReader.nextString();
                                            if (strNextString11 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            c4698i0.f39648b = strNextString11;
                                            break;
                                            break;
                                        case "platform":
                                            c4698i0.f39647a = jsonReader.nextInt();
                                            c4698i0.f39651e = (byte) (c4698i0.f39651e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                i7.f39472i = c4698i0.a();
                                b11 = b15;
                                b15 = b11;
                                break;
                            case 7:
                                jsonReader.beginObject();
                                String strNextString12 = null;
                                String strNextString13 = null;
                                String strNextString14 = null;
                                String strNextString15 = null;
                                String strNextString16 = null;
                                String strNextString17 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6.hashCode()) {
                                        case -1618432855:
                                            b14 = !strNextName6.equals("identifier") ? (byte) -1 : (byte) 0;
                                            break;
                                        case -519438642:
                                            b14 = !strNextName6.equals("developmentPlatform") ? (byte) -1 : (byte) 1;
                                            break;
                                        case 213652010:
                                            b14 = !strNextName6.equals("developmentPlatformVersion") ? (byte) -1 : (byte) 2;
                                            break;
                                        case 351608024:
                                            b14 = !strNextName6.equals("version") ? (byte) -1 : (byte) 3;
                                            break;
                                        case 719853845:
                                            b14 = !strNextName6.equals("installationUuid") ? (byte) -1 : b15;
                                            break;
                                        case 1975623094:
                                            b14 = !strNextName6.equals("displayVersion") ? (byte) -1 : (byte) 5;
                                            break;
                                        default:
                                            b14 = -1;
                                            break;
                                    }
                                    switch (b14) {
                                        case 0:
                                            strNextString12 = jsonReader.nextString();
                                            if (strNextString12 == null) {
                                                throw new NullPointerException("Null identifier");
                                            }
                                            break;
                                            break;
                                        case 1:
                                            strNextString16 = jsonReader.nextString();
                                            break;
                                        case 2:
                                            strNextString17 = jsonReader.nextString();
                                            break;
                                        case 3:
                                            strNextString13 = jsonReader.nextString();
                                            if (strNextString13 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            break;
                                            break;
                                        case 4:
                                            strNextString15 = jsonReader.nextString();
                                            break;
                                        case 5:
                                            strNextString14 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString12 == null || strNextString13 == null) {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (strNextString12 == null) {
                                        sb2.append(" identifier");
                                    }
                                    if (strNextString13 == null) {
                                        sb2.append(" version");
                                    }
                                    throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
                                }
                                i7.f39470g = new K(strNextString12, strNextString13, strNextString14, strNextString15, strNextString16, strNextString17);
                                b11 = b15;
                                b15 = b11;
                                break;
                            case 8:
                                jsonReader.beginObject();
                                String strNextString18 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        strNextString18 = jsonReader.nextString();
                                        if (strNextString18 == null) {
                                            throw new NullPointerException("Null identifier");
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString18 == null) {
                                    throw new IllegalStateException("Missing required properties: identifier");
                                }
                                i7.f39471h = new C4702k0(strNextString18);
                                b11 = b15;
                                b15 = b11;
                                break;
                                break;
                            case 9:
                                String strNextString19 = jsonReader.nextString();
                                if (strNextString19 == null) {
                                    throw new NullPointerException("Null generator");
                                }
                                i7.f39464a = strNextString19;
                                b11 = b15;
                                b15 = b11;
                                break;
                                break;
                            case 10:
                                i7.f39469f = jsonReader.nextBoolean();
                                i7.f39474m = (byte) (i7.f39474m | 2);
                                b11 = b15;
                                b15 = b11;
                                break;
                            case 11:
                                i7.f39473l = jsonReader.nextInt();
                                i7.f39474m = (byte) (i7.f39474m | b15);
                                b11 = b15;
                                b15 = b11;
                                break;
                            default:
                                jsonReader.skipValue();
                                b11 = b15;
                                b15 = b11;
                                break;
                        }
                    }
                    b8 = b15;
                    jsonReader.endObject();
                    c4676a.j = i7.a();
                    break;
                default:
                    jsonReader.skipValue();
                    b8 = b15;
                    continue;
                    b15 = b8;
                    z3 = false;
                    break;
            }
            b15 = b8;
            z3 = false;
        }
        jsonReader.endObject();
        return c4676a.a();
    }

    public static C4677B i(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                C4677B c4677bH = h(jsonReader);
                jsonReader.close();
                return c4677bH;
            } finally {
            }
        } catch (IllegalStateException e2) {
            throw new IOException(e2);
        }
    }
}
