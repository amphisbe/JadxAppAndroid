package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.thrid.okio.s;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c[] f28378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Map<com.mbridge.msdk.thrid.okio.f, Integer> f28379b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c> f28380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.mbridge.msdk.thrid.okio.e f28381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f28382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f28383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        c[] f28384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f28385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f28386g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f28387h;

        public a(int i7, s sVar) {
            this(i7, i7, sVar);
        }

        private void a() {
            int i7 = this.f28383d;
            int i9 = this.f28387h;
            if (i7 < i9) {
                if (i7 == 0) {
                    b();
                } else {
                    b(i9 - i7);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f28384e, (Object) null);
            this.f28385f = this.f28384e.length - 1;
            this.f28386g = 0;
            this.f28387h = 0;
        }

        private boolean d(int i7) {
            return i7 >= 0 && i7 <= d.f28378a.length - 1;
        }

        private void e(int i7) throws IOException {
            if (d(i7)) {
                this.f28380a.add(d.f28378a[i7]);
                return;
            }
            int iA = a(i7 - d.f28378a.length);
            if (iA >= 0) {
                c[] cVarArr = this.f28384e;
                if (iA < cVarArr.length) {
                    this.f28380a.add(cVarArr[iA]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i7 + 1));
        }

        private void g(int i7) throws IOException {
            this.f28380a.add(new c(c(i7), e()));
        }

        private void h() throws IOException {
            this.f28380a.add(new c(d.a(e()), e()));
        }

        public List<c> c() {
            ArrayList arrayList = new ArrayList(this.f28380a);
            this.f28380a.clear();
            return arrayList;
        }

        public void f() throws IOException {
            while (!this.f28381b.f()) {
                byte b8 = this.f28381b.readByte();
                int i7 = b8 & 255;
                if (i7 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b8 & ByteCompanionObject.MIN_VALUE) == 128) {
                    e(a(i7, 127) - 1);
                } else if (i7 == 64) {
                    g();
                } else if ((b8 & 64) == 64) {
                    f(a(i7, 63) - 1);
                } else if ((b8 & 32) == 32) {
                    int iA = a(i7, 31);
                    this.f28383d = iA;
                    if (iA < 0 || iA > this.f28382c) {
                        throw new IOException("Invalid dynamic table size update " + this.f28383d);
                    }
                    a();
                } else if (i7 == 16 || i7 == 0) {
                    h();
                } else {
                    g(a(i7, 15) - 1);
                }
            }
        }

        public a(int i7, int i9, s sVar) {
            this.f28380a = new ArrayList();
            this.f28384e = new c[8];
            this.f28385f = 7;
            this.f28386g = 0;
            this.f28387h = 0;
            this.f28382c = i7;
            this.f28383d = i9;
            this.f28381b = com.mbridge.msdk.thrid.okio.l.a(sVar);
        }

        private int d() throws IOException {
            return this.f28381b.readByte() & 255;
        }

        private com.mbridge.msdk.thrid.okio.f c(int i7) throws IOException {
            if (d(i7)) {
                return d.f28378a[i7].f28375a;
            }
            int iA = a(i7 - d.f28378a.length);
            if (iA >= 0) {
                c[] cVarArr = this.f28384e;
                if (iA < cVarArr.length) {
                    return cVarArr[iA].f28375a;
                }
            }
            throw new IOException("Header index too large " + (i7 + 1));
        }

        private int a(int i7) {
            return this.f28385f + 1 + i7;
        }

        private void g() throws IOException {
            a(-1, new c(d.a(e()), e()));
        }

        private void a(int i7, c cVar) {
            this.f28380a.add(cVar);
            int i9 = cVar.f28377c;
            if (i7 != -1) {
                i9 -= this.f28384e[a(i7)].f28377c;
            }
            int i10 = this.f28383d;
            if (i9 > i10) {
                b();
                return;
            }
            int iB = b((this.f28387h + i9) - i10);
            if (i7 == -1) {
                int i11 = this.f28386g + 1;
                c[] cVarArr = this.f28384e;
                if (i11 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f28385f = this.f28384e.length - 1;
                    this.f28384e = cVarArr2;
                }
                int i12 = this.f28385f;
                this.f28385f = i12 - 1;
                this.f28384e[i12] = cVar;
                this.f28386g++;
            } else {
                this.f28384e[a(i7) + iB + i7] = cVar;
            }
            this.f28387h += i9;
        }

        private int b(int i7) {
            int i9;
            int i10 = 0;
            if (i7 > 0) {
                int length = this.f28384e.length;
                while (true) {
                    length--;
                    i9 = this.f28385f;
                    if (length < i9 || i7 <= 0) {
                        break;
                    }
                    int i11 = this.f28384e[length].f28377c;
                    i7 -= i11;
                    this.f28387h -= i11;
                    this.f28386g--;
                    i10++;
                }
                c[] cVarArr = this.f28384e;
                int i12 = i9 + 1;
                System.arraycopy(cVarArr, i12, cVarArr, i12 + i10, this.f28386g);
                this.f28385f += i10;
            }
            return i10;
        }

        public com.mbridge.msdk.thrid.okio.f e() throws IOException {
            int iD = d();
            boolean z3 = (iD & 128) == 128;
            int iA = a(iD, 127);
            if (z3) {
                return com.mbridge.msdk.thrid.okio.f.a(k.b().a(this.f28381b.c(iA)));
            }
            return this.f28381b.b(iA);
        }

        private void f(int i7) throws IOException {
            a(-1, new c(c(i7), e()));
        }

        public int a(int i7, int i9) throws IOException {
            int i10 = i7 & i9;
            if (i10 < i9) {
                return i10;
            }
            int i11 = 0;
            while (true) {
                int iD = d();
                if ((iD & 128) == 0) {
                    return i9 + (iD << i11);
                }
                i9 += (iD & 127) << i11;
                i11 += 7;
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.mbridge.msdk.thrid.okio.c f28388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f28389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f28390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f28391d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f28392e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f28393f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        c[] f28394g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f28395h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f28396i;
        int j;

        public b(com.mbridge.msdk.thrid.okio.c cVar) {
            this(4096, true, cVar);
        }

        private int a(int i7) {
            int i9;
            int i10 = 0;
            if (i7 > 0) {
                int length = this.f28394g.length;
                while (true) {
                    length--;
                    i9 = this.f28395h;
                    if (length < i9 || i7 <= 0) {
                        break;
                    }
                    int i11 = this.f28394g[length].f28377c;
                    i7 -= i11;
                    this.j -= i11;
                    this.f28396i--;
                    i10++;
                }
                c[] cVarArr = this.f28394g;
                int i12 = i9 + 1;
                System.arraycopy(cVarArr, i12, cVarArr, i12 + i10, this.f28396i);
                c[] cVarArr2 = this.f28394g;
                int i13 = this.f28395h + 1;
                Arrays.fill(cVarArr2, i13, i13 + i10, (Object) null);
                this.f28395h += i10;
            }
            return i10;
        }

        private void b() {
            Arrays.fill(this.f28394g, (Object) null);
            this.f28395h = this.f28394g.length - 1;
            this.f28396i = 0;
            this.j = 0;
        }

        public b(int i7, boolean z3, com.mbridge.msdk.thrid.okio.c cVar) {
            this.f28390c = Integer.MAX_VALUE;
            this.f28394g = new c[8];
            this.f28395h = 7;
            this.f28396i = 0;
            this.j = 0;
            this.f28392e = i7;
            this.f28393f = i7;
            this.f28389b = z3;
            this.f28388a = cVar;
        }

        public void b(int i7) {
            this.f28392e = i7;
            int iMin = Math.min(i7, 16384);
            int i9 = this.f28393f;
            if (i9 == iMin) {
                return;
            }
            if (iMin < i9) {
                this.f28390c = Math.min(this.f28390c, iMin);
            }
            this.f28391d = true;
            this.f28393f = iMin;
            a();
        }

        private void a(c cVar) {
            int i7 = cVar.f28377c;
            int i9 = this.f28393f;
            if (i7 > i9) {
                b();
                return;
            }
            a((this.j + i7) - i9);
            int i10 = this.f28396i + 1;
            c[] cVarArr = this.f28394g;
            if (i10 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f28395h = this.f28394g.length - 1;
                this.f28394g = cVarArr2;
            }
            int i11 = this.f28395h;
            this.f28395h = i11 - 1;
            this.f28394g[i11] = cVar;
            this.f28396i++;
            this.j += i7;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(java.util.List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> r14) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.d.b.a(java.util.List):void");
        }

        public void a(int i7, int i9, int i10) {
            if (i7 < i9) {
                this.f28388a.writeByte(i7 | i10);
                return;
            }
            this.f28388a.writeByte(i10 | i9);
            int i11 = i7 - i9;
            while (i11 >= 128) {
                this.f28388a.writeByte(128 | (i11 & 127));
                i11 >>>= 7;
            }
            this.f28388a.writeByte(i11);
        }

        public void a(com.mbridge.msdk.thrid.okio.f fVar) throws IOException {
            if (this.f28389b && k.b().a(fVar) < fVar.e()) {
                com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
                k.b().a(fVar, cVar);
                com.mbridge.msdk.thrid.okio.f fVarO = cVar.o();
                a(fVarO.e(), 127, 128);
                this.f28388a.a(fVarO);
                return;
            }
            a(fVar.e(), 127, 0);
            this.f28388a.a(fVar);
        }

        private void a() {
            int i7 = this.f28393f;
            int i9 = this.j;
            if (i7 < i9) {
                if (i7 == 0) {
                    b();
                } else {
                    a(i9 - i7);
                }
            }
        }
    }

    static {
        c cVar = new c(c.f28374i, "");
        com.mbridge.msdk.thrid.okio.f fVar = c.f28371f;
        c cVar2 = new c(fVar, "GET");
        c cVar3 = new c(fVar, "POST");
        com.mbridge.msdk.thrid.okio.f fVar2 = c.f28372g;
        c cVar4 = new c(fVar2, "/");
        c cVar5 = new c(fVar2, "/index.html");
        com.mbridge.msdk.thrid.okio.f fVar3 = c.f28373h;
        c cVar6 = new c(fVar3, "http");
        c cVar7 = new c(fVar3, "https");
        com.mbridge.msdk.thrid.okio.f fVar4 = c.f28370e;
        f28378a = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, new c(fVar4, "200"), new c(fVar4, "204"), new c(fVar4, "206"), new c(fVar4, "304"), new c(fVar4, "400"), new c(fVar4, "404"), new c(fVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c(DownloadModel.ETAG, ""), new c("expect", ""), new c("expires", ""), new c(IPortraitService.FROM, ""), new c(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c(ToolBar.REFRESH, ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f28379b = a();
    }

    private static Map<com.mbridge.msdk.thrid.okio.f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f28378a.length);
        int i7 = 0;
        while (true) {
            c[] cVarArr = f28378a;
            if (i7 >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i7].f28375a)) {
                linkedHashMap.put(cVarArr[i7].f28375a, Integer.valueOf(i7));
            }
            i7++;
        }
    }

    public static com.mbridge.msdk.thrid.okio.f a(com.mbridge.msdk.thrid.okio.f fVar) throws IOException {
        int iE = fVar.e();
        for (int i7 = 0; i7 < iE; i7++) {
            byte bA = fVar.a(i7);
            if (bA >= 65 && bA <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.h());
            }
        }
        return fVar;
    }
}
