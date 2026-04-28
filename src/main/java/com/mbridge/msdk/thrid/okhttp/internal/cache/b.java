package com.mbridge.msdk.thrid.okhttp.internal.cache;

import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.thrid.okhttp.internal.http.d;
import com.mbridge.msdk.thrid.okhttp.internal.http.e;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f28248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f28249b;

    public b(w wVar, y yVar) {
        this.f28248a = wVar;
        this.f28249b = yVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.h().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.mbridge.msdk.thrid.okhttp.y r3, com.mbridge.msdk.thrid.okhttp.w r4) {
        /*
            int r0 = r3.k()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.b(r0)
            if (r0 != 0) goto L5a
            com.mbridge.msdk.thrid.okhttp.c r0 = r3.h()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L5a
            com.mbridge.msdk.thrid.okhttp.c r0 = r3.h()
            boolean r0 = r0.c()
            if (r0 != 0) goto L5a
            com.mbridge.msdk.thrid.okhttp.c r0 = r3.h()
            boolean r0 = r0.b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            com.mbridge.msdk.thrid.okhttp.c r3 = r3.h()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            com.mbridge.msdk.thrid.okhttp.c r3 = r4.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.cache.b.a(com.mbridge.msdk.thrid.okhttp.y, com.mbridge.msdk.thrid.okhttp.w):boolean");
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f28250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final w f28251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final y f28252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f28253d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f28254e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Date f28255f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f28256g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Date f28257h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f28258i;
        private long j;
        private String k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f28259l;

        public a(long j, w wVar, y yVar) {
            this.f28259l = -1;
            this.f28250a = j;
            this.f28251b = wVar;
            this.f28252c = yVar;
            if (yVar != null) {
                this.f28258i = yVar.s();
                this.j = yVar.q();
                p pVarM = yVar.m();
                int iB = pVarM.b();
                for (int i7 = 0; i7 < iB; i7++) {
                    String strA = pVarM.a(i7);
                    String strB = pVarM.b(i7);
                    if ("Date".equalsIgnoreCase(strA)) {
                        this.f28253d = d.a(strB);
                        this.f28254e = strB;
                    } else if ("Expires".equalsIgnoreCase(strA)) {
                        this.f28257h = d.a(strB);
                    } else if ("Last-Modified".equalsIgnoreCase(strA)) {
                        this.f28255f = d.a(strB);
                        this.f28256g = strB;
                    } else if (Command.HTTP_HEADER_ETAG.equalsIgnoreCase(strA)) {
                        this.k = strB;
                    } else if ("Age".equalsIgnoreCase(strA)) {
                        this.f28259l = e.a(strB, -1);
                    }
                }
            }
        }

        private long a() {
            Date date = this.f28253d;
            long jMax = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            int i7 = this.f28259l;
            if (i7 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i7));
            }
            long j = this.j;
            return jMax + (j - this.f28258i) + (this.f28250a - j);
        }

        private long b() {
            if (this.f28252c.h().d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.d());
            }
            if (this.f28257h != null) {
                Date date = this.f28253d;
                long time = this.f28257h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f28255f == null || this.f28252c.r().g().k() != null) {
                return 0L;
            }
            Date date2 = this.f28253d;
            long time2 = (date2 != null ? date2.getTime() : this.f28258i) - this.f28255f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        private b d() {
            String str;
            if (this.f28252c == null) {
                return new b(this.f28251b, null);
            }
            if ((!this.f28251b.d() || this.f28252c.l() != null) && b.a(this.f28252c, this.f28251b)) {
                com.mbridge.msdk.thrid.okhttp.c cVarB = this.f28251b.b();
                if (cVarB.h() || a(this.f28251b)) {
                    return new b(this.f28251b, null);
                }
                com.mbridge.msdk.thrid.okhttp.c cVarH = this.f28252c.h();
                long jA = a();
                long jB = b();
                if (cVarB.d() != -1) {
                    jB = Math.min(jB, TimeUnit.SECONDS.toMillis(cVarB.d()));
                }
                long millis = 0;
                long millis2 = cVarB.f() != -1 ? TimeUnit.SECONDS.toMillis(cVarB.f()) : 0L;
                if (!cVarH.g() && cVarB.e() != -1) {
                    millis = TimeUnit.SECONDS.toMillis(cVarB.e());
                }
                if (!cVarH.h()) {
                    long j = millis2 + jA;
                    if (j < millis + jB) {
                        y.a aVarO = this.f28252c.o();
                        if (j >= jB) {
                            aVarO.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (jA > SignalManager.TWENTY_FOUR_HOURS_MILLIS && e()) {
                            aVarO.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new b(null, aVarO.a());
                    }
                }
                String str2 = this.k;
                if (str2 != null) {
                    str = "If-None-Match";
                } else {
                    if (this.f28255f != null) {
                        str2 = this.f28256g;
                    } else {
                        if (this.f28253d == null) {
                            return new b(this.f28251b, null);
                        }
                        str2 = this.f28254e;
                    }
                    str = "If-Modified-Since";
                }
                p.a aVarA = this.f28251b.c().a();
                com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(aVarA, str, str2);
                return new b(this.f28251b.f().a(aVarA.a()).a(), this.f28252c);
            }
            return new b(this.f28251b, null);
        }

        private boolean e() {
            return this.f28252c.h().d() == -1 && this.f28257h == null;
        }

        public b c() {
            b bVarD = d();
            return (bVarD.f28248a == null || !this.f28251b.b().j()) ? bVarD : new b(null, null);
        }

        private static boolean a(w wVar) {
            return (wVar.a("If-Modified-Since") == null && wVar.a("If-None-Match") == null) ? false : true;
        }
    }
}
