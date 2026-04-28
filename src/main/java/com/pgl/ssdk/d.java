package com.pgl.ssdk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f30629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q f30630b;

        public a(long j, q qVar) {
            this.f30629a = j;
            this.f30630b = qVar;
        }

        public q a() {
            return this.f30630b;
        }

        public long b() {
            return this.f30629a;
        }
    }

    public static t a(q qVar) throws IOException, s {
        o<ByteBuffer, Long> oVarA = p.a(qVar);
        if (oVarA == null) {
            throw new s("ZIP End of Central Directory record not found");
        }
        ByteBuffer byteBufferA = oVarA.a();
        long jLongValue = oVarA.b().longValue();
        byteBufferA.order(ByteOrder.LITTLE_ENDIAN);
        long jC = p.c(byteBufferA);
        if (jC > jLongValue) {
            StringBuilder sbR = AbstractC3879d.r(jC, "ZIP Central Directory start offset out of range: ", ". ZIP End of Central Directory offset: ");
            sbR.append(jLongValue);
            throw new s(sbR.toString());
        }
        long jD = p.d(byteBufferA);
        long j = jC + jD;
        if (j <= jLongValue) {
            return new t(jC, jD, p.e(byteBufferA), jLongValue, byteBufferA);
        }
        StringBuilder sbR2 = AbstractC3879d.r(j, "ZIP Central Directory overlaps with End of Central Directory. CD end: ", ", EoCD start: ");
        sbR2.append(jLongValue);
        throw new s(sbR2.toString());
    }

    public static a a(q qVar, t tVar) throws b, IOException {
        long jA = tVar.a();
        long jC = tVar.c() + jA;
        long jE = tVar.e();
        if (jC != jE) {
            StringBuilder sbR = AbstractC3879d.r(jC, "ZIP Central Directory is not immediately followed by End of Central Directory. CD end: ", ", EoCD start: ");
            sbR.append(jE);
            throw new b(sbR.toString());
        }
        if (jA >= 32) {
            ByteBuffer byteBufferA = qVar.a(jA - 24, 24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferA.order(byteOrder);
            if (byteBufferA.getLong(8) == 2334950737559900225L && byteBufferA.getLong(16) == 3617552046287187010L) {
                long j = byteBufferA.getLong(0);
                if (j < byteBufferA.capacity() || j > 2147483639) {
                    throw new b("APK Signing Block size out of range: ".concat(String.valueOf(j)));
                }
                long j9 = (int) (8 + j);
                long j10 = jA - j9;
                if (j10 >= 0) {
                    ByteBuffer byteBufferA2 = qVar.a(j10, 8);
                    byteBufferA2.order(byteOrder);
                    long j11 = byteBufferA2.getLong(0);
                    if (j11 == j) {
                        return new a(j10, qVar.a(j10, j9));
                    }
                    StringBuilder sbR2 = AbstractC3879d.r(j11, "APK Signing Block sizes in header and footer do not match: ", " vs ");
                    sbR2.append(j);
                    throw new b(sbR2.toString());
                }
                throw new b("APK Signing Block offset out of range: ".concat(String.valueOf(j10)));
            }
            throw new b("No APK Signing Block before ZIP Central Directory");
        }
        throw new b("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(jA)));
    }
}
