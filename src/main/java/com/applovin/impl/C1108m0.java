package com.applovin.impl;

import com.applovin.impl.i4;
import com.applovin.impl.q3;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.vungle.ads.internal.ui.AdActivity;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1108m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List f14674e = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f14676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q3 f14677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f14678d;

    /* JADX INFO: renamed from: com.applovin.impl.m0$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f14679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f14680b;

        public long a() {
            return this.f14679a;
        }

        public long b() {
            return this.f14680b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j) {
            this.f14679a = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(long j) {
            this.f14680b = j;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m0$c */
    public class c implements L.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.applovin.impl.sdk.network.a f14682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f14683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f14684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f14685e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final b f14686f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final e f14687g;

        @Override // L.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(q3.d dVar) {
            int i7;
            long jE = dVar.e();
            Object objA = null;
            try {
                try {
                    int iC = dVar.c();
                    try {
                        if (iC <= 0) {
                            C1108m0.this.a(this.f14683c, this.f14681a, iC, jE, (Throwable) null);
                            this.f14687g.a(this.f14681a, iC, null, null);
                            return;
                        }
                        if (iC < 200 || iC >= 400) {
                            this.f14687g.a(this.f14681a, iC, null, null);
                            return;
                        }
                        b bVar = this.f14686f;
                        if (bVar != null) {
                            bVar.a(jE);
                        }
                        C1108m0.this.a(this.f14683c, this.f14681a, iC, jE);
                        byte[] bArrD = dVar.d();
                        if (a7.f(com.applovin.impl.sdk.k.o()) && (!this.f14685e || i4.b(bArrD) != i4.a.V2)) {
                            C1108m0.this.f14675a.u().a(bArrD != null ? new String(dVar.d(), Charset.forName("UTF-8")) : "", this.f14681a, this.f14682b.b() != null ? this.f14682b.b().toString() : "");
                        }
                        if (bArrD == null) {
                            this.f14687g.a(this.f14681a, this.f14684d, iC);
                            return;
                        }
                        String str = new String(dVar.d(), Charset.forName("UTF-8"));
                        b bVar2 = this.f14686f;
                        if (bVar2 != null) {
                            bVar2.b(bArrD.length);
                            if (this.f14682b.r()) {
                                C1108m0.this.f14678d = new d(this.f14682b.f(), bArrD.length, jE);
                            }
                        }
                        if (this.f14685e) {
                            String strB = i4.b(bArrD, C1108m0.this.f14675a.i0(), C1108m0.this.f14675a);
                            if (strB == null) {
                                HashMap map = new HashMap(2);
                                map.put(AdActivity.REQUEST_KEY_EXTRA, StringUtils.getHostAndPath(this.f14681a));
                                map.put("response", str);
                                C1108m0.this.f14675a.G().trackEvent("rdf", map);
                            }
                            str = strB;
                        }
                        try {
                            this.f14687g.a(this.f14681a, C1108m0.this.a(str, this.f14684d), iC);
                        } catch (Throwable th) {
                            String str2 = "Unable to parse response from " + StringUtils.getHostAndPath(this.f14681a) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                            com.applovin.impl.sdk.o unused = C1108m0.this.f14676b;
                            if (com.applovin.impl.sdk.o.a()) {
                                C1108m0.this.f14676b.a("ConnectionManager", str2, th);
                            }
                            C1108m0.this.f14675a.E().a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.f14681a)));
                            this.f14687g.a(this.f14681a, AppLovinErrorCodes.INVALID_RESPONSE, str2, null);
                        }
                    } catch (MalformedURLException e2) {
                        e = e2;
                        i7 = iC;
                        if (this.f14684d != null) {
                            C1108m0.this.a(this.f14683c, this.f14681a, i7, jE, e);
                            this.f14687g.a(this.f14681a, -901, e.getMessage(), null);
                        } else {
                            C1108m0.this.a(this.f14683c, this.f14681a, i7, jE);
                            this.f14687g.a(this.f14681a, this.f14684d, -901);
                        }
                    }
                } catch (Throwable th2) {
                    int iB = dVar.b();
                    try {
                        byte[] bArrF = dVar.f();
                        String str3 = new String(bArrF);
                        if (bArrF != null) {
                            if (this.f14685e) {
                                str3 = i4.b(bArrF, C1108m0.this.f14675a.i0(), C1108m0.this.f14675a);
                            }
                            objA = C1108m0.this.a(str3, this.f14684d);
                        }
                    } catch (Throwable unused2) {
                    }
                    C1108m0.this.a(this.f14683c, this.f14681a, iB, jE, th2);
                    this.f14687g.a(this.f14681a, iB, th2.getMessage(), objA);
                }
            } catch (MalformedURLException e10) {
                e = e10;
                i7 = 0;
            }
        }

        private c(String str, com.applovin.impl.sdk.network.a aVar, String str2, Object obj, boolean z3, b bVar, e eVar) {
            this.f14681a = str;
            this.f14682b = aVar;
            this.f14683c = str2;
            this.f14684d = obj;
            this.f14685e = z3;
            this.f14686f = bVar;
            this.f14687g = eVar;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m0$d */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f14689a = System.currentTimeMillis();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f14690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f14691c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f14692d;

        public d(String str, long j, long j9) {
            this.f14690b = str;
            this.f14691c = j;
            this.f14692d = j9;
        }

        public boolean a(Object obj) {
            return obj instanceof d;
        }

        public long b() {
            return this.f14691c;
        }

        public long c() {
            return this.f14689a;
        }

        public String d() {
            return this.f14690b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.a(this) || c() != dVar.c() || b() != dVar.b() || a() != dVar.a()) {
                return false;
            }
            String strD = d();
            String strD2 = dVar.d();
            return strD != null ? strD.equals(strD2) : strD2 == null;
        }

        public int hashCode() {
            long jC = c();
            long jB = b();
            int i7 = ((((int) (jC ^ (jC >>> 32))) + 59) * 59) + ((int) (jB ^ (jB >>> 32)));
            long jA = a();
            String strD = d();
            return (((i7 * 59) + ((int) ((jA >>> 32) ^ jA))) * 59) + (strD == null ? 43 : strD.hashCode());
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + c() + ", urlHostAndPathString=" + d() + ", responseSizeBytes=" + b() + ", connectionTimeMillis=" + a() + ")";
        }

        public long a() {
            return this.f14692d;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m0$e */
    public interface e {
        void a(String str, int i7, String str2, Object obj);

        void a(String str, Object obj, int i7);
    }

    public C1108m0(com.applovin.impl.sdk.k kVar) {
        this.f14675a = kVar;
        this.f14676b = kVar.O();
        q3 q3Var = new q3(kVar);
        this.f14677c = q3Var;
        q3Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0214 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:37:0x00fa, B:39:0x010a, B:43:0x0131, B:42:0x012d, B:46:0x0144, B:49:0x0169, B:51:0x0185, B:57:0x01a7, B:73:0x01fa, B:76:0x0209, B:78:0x0214, B:59:0x01ab, B:62:0x01b3, B:68:0x01cb, B:70:0x01d1, B:71:0x01e6, B:53:0x0194, B:79:0x0217, B:81:0x021d, B:82:0x0231, B:64:0x01c4), top: B:94:0x00fa, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.applovin.impl.sdk.network.a r24, com.applovin.impl.C1108m0.b r25, com.applovin.impl.C1108m0.e r26) {
        /*
            Method dump skipped, instruction units count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C1108m0.a(com.applovin.impl.sdk.network.a, com.applovin.impl.m0$b, com.applovin.impl.m0$e):void");
    }

    public d a() {
        return this.f14678d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof c8) {
                return d8.a(str, this.f14675a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f14676b.b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i7, long j) {
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar = this.f14676b;
            StringBuilder sbO = N.o(i7, "Successful ", str, " returned ", " in ");
            sbO.append(j / 1000.0f);
            sbO.append(" s over ");
            sbO.append(AbstractC1110n0.g(this.f14675a));
            sbO.append(" to ");
            sbO.append(a(str2));
            oVar.d("ConnectionManager", sbO.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i7, long j, Throwable th) {
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar = this.f14676b;
            StringBuilder sbO = N.o(i7, "Failed ", str, " returned ", " in ");
            sbO.append(j / 1000.0f);
            sbO.append(" s over ");
            sbO.append(AbstractC1110n0.g(this.f14675a));
            sbO.append(" to ");
            sbO.append(a(str2));
            oVar.a("ConnectionManager", sbO.toString(), th);
        }
    }

    private String a(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }
}
