package Gb;

import Fb.AbstractC0478b;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends Yb.d implements Fb.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0478b f3462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f3463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f3464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z5.e f3465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Fb.h f3467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f3468h;

    public v(AbstractC0478b json, A mode, y lexer, Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f3462b = json;
        this.f3463c = mode;
        this.f3464d = lexer;
        this.f3465e = json.f3082b;
        this.f3466f = -1;
        Fb.h hVar = json.f3081a;
        this.f3467g = hVar;
        this.f3468h = hVar.f3106f ? null : new j(descriptor);
    }

    @Override // Yb.d, Db.c
    public final boolean B() {
        j jVar = this.f3468h;
        return !(jVar != null ? jVar.f3429b : false) && this.f3464d.B();
    }

    @Override // Yb.d, Db.c
    public final byte D() {
        y yVar = this.f3464d;
        long jM = yVar.m();
        byte b8 = (byte) jM;
        if (jM == b8) {
            return b8;
        }
        y.s(yVar, "Failed to parse byte for input '" + jM + '\'', 0, null, 6);
        throw null;
    }

    @Override // Db.c, Db.a
    public final Z5.e a() {
        return this.f3465e;
    }

    @Override // Yb.d, Db.c
    public final Db.a b(Cb.g sd) {
        Intrinsics.checkNotNullParameter(sd, "descriptor");
        AbstractC0478b abstractC0478b = this.f3462b;
        A aN = l.n(sd, abstractC0478b);
        y yVar = this.f3464d;
        B8.d dVar = (B8.d) yVar.f3481e;
        Intrinsics.checkNotNullParameter(sd, "sd");
        int i7 = dVar.f576b + 1;
        dVar.f576b = i7;
        Object[] objArr = (Object[]) dVar.f577c;
        if (i7 == objArr.length) {
            int i9 = i7 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i9);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            dVar.f577c = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf((int[]) dVar.f578d, i9);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            dVar.f578d = iArrCopyOf;
        }
        ((Object[]) dVar.f577c)[i7] = sd;
        yVar.l(aN.f3407a);
        if (yVar.x() != 4) {
            int iOrdinal = aN.ordinal();
            return (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) ? new v(abstractC0478b, aN, yVar, sd) : (this.f3463c == aN && abstractC0478b.f3081a.f3106f) ? this : new v(abstractC0478b, aN, yVar, sd);
        }
        y.s(yVar, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // Yb.d, Db.a
    public final void c(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.f3462b.f3081a.f3102b && descriptor.d() == 0) {
            while (j(descriptor) != -1) {
            }
        }
        A a3 = this.f3463c;
        y yVar = this.f3464d;
        yVar.l(a3.f3408b);
        B8.d dVar = (B8.d) yVar.f3481e;
        int i7 = dVar.f576b;
        int[] iArr = (int[]) dVar.f578d;
        if (iArr[i7] == -2) {
            iArr[i7] = -1;
            dVar.f576b = i7 - 1;
        }
        int i9 = dVar.f576b;
        if (i9 != -1) {
            dVar.f576b = i9 - 1;
        }
    }

    @Override // Fb.i
    public final AbstractC0478b d() {
        return this.f3462b;
    }

    @Override // Yb.d, Db.c
    public final int e(Cb.g enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return l.l(enumDescriptor, this.f3462b, y(), " at path " + ((B8.d) this.f3464d.f3481e).i());
    }

    @Override // Yb.d, Db.c
    public final Object g(Ab.c deserializer) {
        y yVar = this.f3464d;
        AbstractC0478b abstractC0478b = this.f3462b;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        try {
            if ((deserializer instanceof Ab.g) && !abstractC0478b.f3081a.f3109i) {
                if (yVar.i(l.h(((Ab.g) deserializer).getDescriptor(), abstractC0478b), this.f3467g.f3103c) != null) {
                    ((Ab.g) deserializer).a(this);
                }
                return l.i(this, deserializer);
            }
            return deserializer.deserialize(this);
        } catch (Ab.d e2) {
            throw new Ab.d(e2.f328a, e2.getMessage() + " at path: " + ((B8.d) yVar.f3481e).i(), e2);
        }
    }

    @Override // Fb.i
    public final Fb.j h() {
        return new Aa.e(this.f3462b.f3081a, this.f3464d).e();
    }

    @Override // Yb.d, Db.c
    public final int i() {
        y yVar = this.f3464d;
        long jM = yVar.m();
        int i7 = (int) jM;
        if (jM == i7) {
            return i7;
        }
        y.s(yVar, "Failed to parse int for input '" + jM + '\'', 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0109, code lost:
    
        if (r11 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x010b, code lost:
    
        r1 = r11.f3428a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x010f, code lost:
    
        if (r9 >= 64) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0111, code lost:
    
        r1.f2554c |= 1 << r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x011b, code lost:
    
        r3 = (r9 >>> 6) - 1;
        r1 = r1.f2555d;
        r1[r3] = (1 << (r9 & 63)) | r1[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x012b, code lost:
    
        r11 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    @Override // Db.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int j(Cb.g r22) {
        /*
            Method dump skipped, instruction units count: 657
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Gb.v.j(Cb.g):int");
    }

    @Override // Yb.d, Db.c
    public final long k() {
        return this.f3464d.m();
    }

    @Override // Yb.d, Db.a
    public final Object m(Cb.g descriptor, int i7, Ab.c deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        boolean z3 = this.f3463c == A.MAP && (i7 & 1) == 0;
        B8.d dVar = (B8.d) this.f3464d.f3481e;
        if (z3) {
            int[] iArr = (int[]) dVar.f578d;
            int i9 = dVar.f576b;
            if (iArr[i9] == -2) {
                ((Object[]) dVar.f577c)[i9] = m.f3432a;
            }
        }
        Object objM = super.m(descriptor, i7, deserializer, obj);
        if (z3) {
            int[] iArr2 = (int[]) dVar.f578d;
            int i10 = dVar.f576b;
            if (iArr2[i10] != -2) {
                int i11 = i10 + 1;
                dVar.f576b = i11;
                Object[] objArr = (Object[]) dVar.f577c;
                if (i11 == objArr.length) {
                    int i12 = i11 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i12);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                    dVar.f577c = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf((int[]) dVar.f578d, i12);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                    dVar.f578d = iArrCopyOf;
                }
            }
            Object[] objArr2 = (Object[]) dVar.f577c;
            int i13 = dVar.f576b;
            objArr2[i13] = objM;
            ((int[]) dVar.f578d)[i13] = -2;
        }
        return objM;
    }

    @Override // Yb.d, Db.c
    public final short p() {
        y yVar = this.f3464d;
        long jM = yVar.m();
        short s3 = (short) jM;
        if (jM == s3) {
            return s3;
        }
        y.s(yVar, "Failed to parse short for input '" + jM + '\'', 0, null, 6);
        throw null;
    }

    @Override // Yb.d, Db.c
    public final float q() {
        y yVar = this.f3464d;
        String strO = yVar.o();
        try {
            float f5 = Float.parseFloat(strO);
            if (this.f3462b.f3081a.k || !(Float.isInfinite(f5) || Float.isNaN(f5))) {
                return f5;
            }
            l.o(yVar, Float.valueOf(f5));
            throw null;
        } catch (IllegalArgumentException unused) {
            y.s(yVar, com.mbridge.msdk.video.bt.component.e.f('\'', "Failed to parse type 'float' for input '", strO), 0, null, 6);
            throw null;
        }
    }

    @Override // Yb.d, Db.c
    public final double r() {
        y yVar = this.f3464d;
        String strO = yVar.o();
        try {
            double d9 = Double.parseDouble(strO);
            if (this.f3462b.f3081a.k || !(Double.isInfinite(d9) || Double.isNaN(d9))) {
                return d9;
            }
            l.o(yVar, Double.valueOf(d9));
            throw null;
        } catch (IllegalArgumentException unused) {
            y.s(yVar, com.mbridge.msdk.video.bt.component.e.f('\'', "Failed to parse type 'double' for input '", strO), 0, null, 6);
            throw null;
        }
    }

    @Override // Yb.d, Db.c
    public final boolean t() {
        boolean z3;
        Fb.h hVar = this.f3467g;
        y yVar = this.f3464d;
        if (!hVar.f3103c) {
            return yVar.f(yVar.z());
        }
        int iZ = yVar.z();
        String str = (String) yVar.f3479c;
        if (iZ == str.length()) {
            y.s(yVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iZ) == '\"') {
            iZ++;
            z3 = true;
        } else {
            z3 = false;
        }
        boolean zF = yVar.f(iZ);
        if (!z3) {
            return zF;
        }
        if (yVar.f3480d == str.length()) {
            y.s(yVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(yVar.f3480d) == '\"') {
            yVar.f3480d++;
            return zF;
        }
        y.s(yVar, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // Yb.d, Db.c
    public final char u() {
        y yVar = this.f3464d;
        String strO = yVar.o();
        if (strO.length() == 1) {
            return strO.charAt(0);
        }
        y.s(yVar, com.mbridge.msdk.video.bt.component.e.f('\'', "Expected single char, but got '", strO), 0, null, 6);
        throw null;
    }

    @Override // Yb.d, Db.c
    public final Db.c w(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (x.a(descriptor)) {
            return new g(this.f3464d, this.f3462b);
        }
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // Yb.d, Db.c
    public final String y() {
        boolean z3 = this.f3467g.f3103c;
        y yVar = this.f3464d;
        return z3 ? yVar.p() : yVar.n();
    }
}
