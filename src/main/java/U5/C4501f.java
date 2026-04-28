package u5;

import F0.C0470q;
import G0.t;
import L0.P;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import c3.C1034b;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import l5.C3845b;
import m.AbstractC3879d;
import m5.C3920a;
import m5.C3921b;
import m5.C3922c;
import n5.G;
import n5.H;
import n5.J;
import n5.l;
import n5.n;
import n5.o;
import n5.p;
import n5.q;
import n5.r;
import n5.s;
import n5.v;
import n5.z;
import o5.i;
import o5.k;
import o5.m;
import p5.C4210a;
import q6.C4273b;
import r5.C4342a;
import v5.h;
import w5.InterfaceC4564b;
import w5.InterfaceC4565c;
import x5.InterfaceC4591a;

/* JADX INFO: renamed from: u5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4501f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p5.f f37833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v5.d f37834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4498c f37835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f37836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC4565c f37837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC4591a f37838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC4591a f37839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v5.c f37840i;

    public C4501f(Context context, p5.f fVar, v5.d dVar, C4498c c4498c, Executor executor, InterfaceC4565c interfaceC4565c, InterfaceC4591a interfaceC4591a, InterfaceC4591a interfaceC4591a2, v5.c cVar) {
        this.f37832a = context;
        this.f37833b = fVar;
        this.f37834c = dVar;
        this.f37835d = c4498c;
        this.f37836e = executor;
        this.f37837f = interfaceC4565c;
        this.f37838g = interfaceC4591a;
        this.f37839h = interfaceC4591a2;
        this.f37840i = cVar;
    }

    public final void a(i iVar, int i7) {
        p5.g gVar;
        C4210a c4210a;
        String str;
        C4210a c4210a2;
        int i9;
        P pB;
        String str2;
        Integer numValueOf;
        String str3;
        D6.e eVar;
        int i10;
        final C4501f c4501f = this;
        final i iVar2 = iVar;
        final int i11 = 1;
        final int i12 = 0;
        p5.g gVarA = c4501f.f37833b.a(iVar2.f35503a);
        long jMax = 0;
        while (true) {
            InterfaceC4564b interfaceC4564b = new InterfaceC4564b(c4501f) { // from class: u5.e

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C4501f f37830b;

                {
                    this.f37830b = c4501f;
                }

                @Override // w5.InterfaceC4564b
                public final Object execute() {
                    Boolean bool;
                    switch (i12) {
                        case 0:
                            i iVar3 = iVar2;
                            h hVar = (h) this.f37830b.f37834c;
                            SQLiteDatabase sQLiteDatabaseD = hVar.d();
                            sQLiteDatabaseD.beginTransaction();
                            try {
                                Long lE = h.e(sQLiteDatabaseD, iVar3);
                                if (lE == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = hVar.d().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lE.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseD.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseD.endTransaction();
                            }
                        default:
                            h hVar2 = (h) this.f37830b.f37834c;
                            hVar2.getClass();
                            return (Iterable) hVar2.f(new C0470q(28, hVar2, iVar2));
                    }
                }
            };
            h hVar = (h) c4501f.f37837f;
            if (!((Boolean) hVar.j(interfaceC4564b)).booleanValue()) {
                hVar.j(new t(c4501f, jMax, iVar2));
                return;
            }
            Iterable iterable = (Iterable) hVar.j(new InterfaceC4564b(c4501f) { // from class: u5.e

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C4501f f37830b;

                {
                    this.f37830b = c4501f;
                }

                @Override // w5.InterfaceC4564b
                public final Object execute() {
                    Boolean bool;
                    switch (i11) {
                        case 0:
                            i iVar3 = iVar2;
                            h hVar2 = (h) this.f37830b.f37834c;
                            SQLiteDatabase sQLiteDatabaseD = hVar2.d();
                            sQLiteDatabaseD.beginTransaction();
                            try {
                                Long lE = h.e(sQLiteDatabaseD, iVar3);
                                if (lE == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = hVar2.d().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lE.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseD.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseD.endTransaction();
                            }
                        default:
                            h hVar22 = (h) this.f37830b.f37834c;
                            hVar22.getClass();
                            return (Iterable) hVar22.f(new C0470q(28, hVar22, iVar2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            byte[] bArr = iVar2.f35504b;
            if (gVarA == null) {
                com.facebook.appevents.i.d("Uploader", "Unknown backend for %s, deleting event batch for it...", iVar2);
                c4210a2 = new C4210a(3, -1L);
                gVar = gVarA;
            } else {
                ArrayList<o5.h> arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((v5.b) it.next()).f38192c);
                }
                String str4 = "proto";
                if ((bArr != null ? i11 : i12) != 0) {
                    v5.c cVar = c4501f.f37840i;
                    Objects.requireNonNull(cVar);
                    C4342a c4342a = (C4342a) hVar.j(new com.ss.ttvideoengine.strategy.f(cVar, 13));
                    C1034b c1034b = new C1034b();
                    c1034b.f11997f = new HashMap();
                    c1034b.f11995d = Long.valueOf(c4501f.f37838g.getTime());
                    c1034b.f11996e = Long.valueOf(c4501f.f37839h.getTime());
                    c1034b.f11992a = "GDT_CLIENT_METRICS";
                    C3845b c3845b = new C3845b("proto");
                    c4342a.getClass();
                    com.facebook.applinks.a aVar = m.f35515a;
                    aVar.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        aVar.C(c4342a, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    c1034b.f11994c = new k(c3845b, byteArrayOutputStream.toByteArray());
                    arrayList.add(((C3922c) gVarA).a(c1034b.f()));
                }
                C3922c c3922c = (C3922c) gVarA;
                HashMap map = new HashMap();
                for (o5.h hVar2 : arrayList) {
                    String str5 = hVar2.f35494a;
                    if (map.containsKey(str5)) {
                        ((List) map.get(str5)).add(hVar2);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(hVar2);
                        map.put(str5, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    o5.h hVar3 = (o5.h) ((List) entry.getValue()).get(0);
                    J j = J.f34920a;
                    long time = c3922c.f34512f.getTime();
                    long time2 = c3922c.f34511e.getTime();
                    n nVar = new n(new l(Integer.valueOf(hVar3.b("sdk-version")), hVar3.a("model"), hVar3.a("hardware"), hVar3.a("device"), hVar3.a(AppLovinEventTypes.USER_VIEWED_PRODUCT), hVar3.a("os-uild"), hVar3.a("manufacturer"), hVar3.a("fingerprint"), hVar3.a("locale"), hVar3.a("country"), hVar3.a("mcc_mnc"), hVar3.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = ((List) entry.getValue()).iterator();
                    while (it3.hasNext()) {
                        Iterator it4 = it2;
                        o5.h hVar4 = (o5.h) it3.next();
                        p5.g gVar2 = gVarA;
                        k kVar = hVar4.f35496c;
                        Iterator it5 = it3;
                        C3845b c3845b2 = kVar.f35512a;
                        boolean zEquals = c3845b2.equals(new C3845b(str4));
                        byte[] bArr2 = kVar.f35513b;
                        if (zEquals) {
                            eVar = new D6.e();
                            eVar.f1492e = bArr2;
                            str3 = str4;
                        } else {
                            str3 = str4;
                            if (c3845b2.equals(new C3845b("json"))) {
                                String str6 = new String(bArr2, Charset.forName("UTF-8"));
                                D6.e eVar2 = new D6.e();
                                eVar2.f1493f = str6;
                                eVar = eVar2;
                            } else {
                                String strConcat = "TRuntime.".concat("CctTransportBackend");
                                if (Log.isLoggable(strConcat, 5)) {
                                    Log.w(strConcat, "Received event of unsupported encoding " + c3845b2 + ". Skipping...");
                                }
                                it3 = it5;
                                it2 = it4;
                                gVarA = gVar2;
                                str4 = str3;
                            }
                        }
                        eVar.f1488a = Long.valueOf(hVar4.f35497d);
                        eVar.f1491d = Long.valueOf(hVar4.f35498e);
                        String str7 = (String) hVar4.f35499f.get("tz-offset");
                        eVar.f1494g = Long.valueOf(str7 == null ? 0L : Long.valueOf(str7).longValue());
                        eVar.f1495h = new v((H) H.f34918a.get(hVar4.b("net-type")), (G) G.f34916a.get(hVar4.b("mobile-subtype")));
                        Integer num = hVar4.f35495b;
                        if (num != null) {
                            eVar.f1489b = num;
                        }
                        Integer num2 = hVar4.f35500g;
                        if (num2 != null) {
                            r rVar = new r(new q(num2));
                            z zVar = z.f35005a;
                            eVar.f1490c = new o(rVar);
                        }
                        byte[] bArr3 = hVar4.j;
                        byte[] bArr4 = hVar4.f35502i;
                        if (bArr4 != null || bArr3 != null) {
                            if (bArr4 == null) {
                                bArr4 = null;
                            }
                            if (bArr3 == null) {
                                bArr3 = null;
                            }
                            eVar.f1496i = new p(bArr4, bArr3);
                        }
                        String strM = ((Long) eVar.f1488a) == null ? " eventTimeMs" : "";
                        if (((Long) eVar.f1491d) == null) {
                            strM = strM.concat(" eventUptimeMs");
                        }
                        if (((Long) eVar.f1494g) == null) {
                            strM = AbstractC3879d.m(strM, " timezoneOffsetSeconds");
                        }
                        if (!strM.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strM));
                        }
                        arrayList4.add(new s(((Long) eVar.f1488a).longValue(), (Integer) eVar.f1489b, (o) eVar.f1490c, ((Long) eVar.f1491d).longValue(), (byte[]) eVar.f1492e, (String) eVar.f1493f, ((Long) eVar.f1494g).longValue(), (v) eVar.f1495h, (p) eVar.f1496i));
                        it3 = it5;
                        it2 = it4;
                        gVarA = gVar2;
                        str4 = str3;
                    }
                    arrayList3.add(new n5.t(time, time2, nVar, numValueOf, str2, arrayList4));
                    it2 = it2;
                    gVarA = gVarA;
                    str4 = str4;
                }
                gVar = gVarA;
                n5.m mVar = new n5.m(arrayList3);
                URL urlB = c3922c.f34510d;
                if (bArr != null) {
                    try {
                        C3920a c3920aA = C3920a.a(bArr);
                        str = c3920aA.f34503b;
                        if (str == null) {
                            str = null;
                        }
                        String str8 = c3920aA.f34502a;
                        if (str8 != null) {
                            urlB = C3922c.b(str8);
                        }
                    } catch (IllegalArgumentException unused3) {
                        c4210a = new C4210a(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    C3921b c3921b = new C3921b(urlB, mVar, str);
                    com.ss.ttvideoengine.strategy.f fVar = new com.ss.ttvideoengine.strategy.f(c3922c, 8);
                    int i13 = 5;
                    do {
                        pB = fVar.b(c3921b);
                        URL url = (URL) pB.f5103c;
                        if (url != null) {
                            com.facebook.appevents.i.d("CctTransportBackend", "Following redirect to: %s", url);
                            c3921b = new C3921b(url, c3921b.f34505b, c3921b.f34506c);
                        } else {
                            c3921b = null;
                        }
                        if (c3921b == null) {
                            break;
                        } else {
                            i13--;
                        }
                    } while (i13 >= 1);
                    int i14 = pB.f5101a;
                    if (i14 == 200) {
                        c4210a2 = new C4210a(1, pB.f5102b);
                    } else {
                        if (i14 >= 500 || i14 == 404) {
                            c4210a = new C4210a(2, -1L);
                        } else if (i14 == 400) {
                            try {
                                c4210a = new C4210a(4, -1L);
                            } catch (IOException e2) {
                                e = e2;
                                com.facebook.appevents.i.e("CctTransportBackend", "Could not make request to the backend", e);
                                i9 = 2;
                                c4210a2 = new C4210a(2, -1L);
                            }
                        } else {
                            c4210a = new C4210a(3, -1L);
                        }
                        c4210a2 = c4210a;
                    }
                } catch (IOException e10) {
                    e = e10;
                }
            }
            i9 = 2;
            int i15 = c4210a2.f36023a;
            if (i15 == i9) {
                hVar.j(new C4273b(this, iterable, iVar, jMax));
                this.f37835d.a(iVar, i7 + 1, true);
                return;
            }
            hVar.j(new C0470q(26, this, iterable));
            if (i15 == 1) {
                jMax = Math.max(jMax, c4210a2.f36024b);
                if (bArr != null) {
                    hVar.j(new com.ss.ttvideoengine.strategy.f(this, 15));
                }
            } else {
                if (i15 == 4) {
                    HashMap map2 = new HashMap();
                    Iterator it6 = iterable.iterator();
                    while (it6.hasNext()) {
                        String str9 = ((v5.b) it6.next()).f38192c.f35494a;
                        if (map2.containsKey(str9)) {
                            map2.put(str9, Integer.valueOf(((Integer) map2.get(str9)).intValue() + 1));
                        } else {
                            map2.put(str9, 1);
                        }
                    }
                    i10 = 1;
                    hVar.j(new C0470q(27, this, map2));
                }
                i11 = i10;
                iVar2 = iVar;
                i12 = 0;
                c4501f = this;
                gVarA = gVar;
            }
            i10 = 1;
            i11 = i10;
            iVar2 = iVar;
            i12 = 0;
            c4501f = this;
            gVarA = gVar;
        }
    }
}
