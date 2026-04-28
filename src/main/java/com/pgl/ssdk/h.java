package com.pgl.ssdk;

import com.pgl.ssdk.d;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f30653a = "0123456789abcdef".toCharArray();

    public static i a(q qVar, t tVar, int i7) throws j, IOException {
        try {
            d.a aVarA = d.a(qVar, tVar);
            long jB = aVarA.b();
            q qVarA = aVarA.a();
            ByteBuffer byteBufferA = qVarA.a(0L, (int) qVarA.a());
            byteBufferA.order(ByteOrder.LITTLE_ENDIAN);
            return new i(a(byteBufferA, i7), jB, tVar.a(), tVar.e(), tVar.d());
        } catch (b e2) {
            throw new j(e2.getMessage(), e2);
        }
    }

    private static ByteBuffer b(ByteBuffer byteBuffer, int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("size: ".concat(String.valueOf(i7)));
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i9 = i7 + iPosition;
        if (i9 < iPosition || i9 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i9);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i9);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static byte[] c(ByteBuffer byteBuffer) throws a {
        int i7 = byteBuffer.getInt();
        if (i7 < 0) {
            throw new a("Negative length");
        }
        if (i7 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i7];
            byteBuffer.get(bArr);
            return bArr;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Underflow while reading length-prefixed value. Length: ", ", available: ");
        sbQ.append(byteBuffer.remaining());
        throw new a(sbQ.toString());
    }

    public static ByteBuffer b(ByteBuffer byteBuffer) throws a {
        if (byteBuffer.remaining() >= 4) {
            int i7 = byteBuffer.getInt();
            if (i7 >= 0) {
                if (i7 <= byteBuffer.remaining()) {
                    return b(byteBuffer, i7);
                }
                StringBuilder sbQ = AbstractC3879d.q(i7, "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: ");
                sbQ.append(byteBuffer.remaining());
                throw new a(sbQ.toString());
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new a("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    public static ByteBuffer a(ByteBuffer byteBuffer, int i7) throws j {
        a(byteBuffer);
        ByteBuffer byteBufferA = a(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i9 = 0;
        while (byteBufferA.hasRemaining()) {
            i9++;
            if (byteBufferA.remaining() >= 8) {
                long j = byteBufferA.getLong();
                if (j >= 4 && j <= 2147483647L) {
                    int i10 = (int) j;
                    int iPosition = byteBufferA.position() + i10;
                    if (i10 <= byteBufferA.remaining()) {
                        if (byteBufferA.getInt() == i7) {
                            return b(byteBufferA, i10 - 4);
                        }
                        byteBufferA.position(iPosition);
                    } else {
                        StringBuilder sbS = AbstractC3879d.s("APK Signing Block entry #", i9, " size out of range: ", i10, ", available: ");
                        sbS.append(byteBufferA.remaining());
                        throw new j(sbS.toString());
                    }
                } else {
                    throw new j("APK Signing Block entry #" + i9 + " size out of range: " + j);
                }
            } else {
                throw new j("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i9)));
            }
        }
        throw new j("No APK Signature Scheme block in APK Signing Block with ID: ".concat(String.valueOf(i7)));
    }

    public static void a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    private static ByteBuffer a(ByteBuffer byteBuffer, int i7, int i9) {
        if (i7 < 0) {
            throw new IllegalArgumentException("start: ".concat(String.valueOf(i7)));
        }
        if (i9 >= i7) {
            int iCapacity = byteBuffer.capacity();
            if (i9 <= byteBuffer.capacity()) {
                int iLimit = byteBuffer.limit();
                int iPosition = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i9);
                    byteBuffer.position(i7);
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                    byteBuffer.position(0);
                    byteBuffer.limit(iLimit);
                    byteBuffer.position(iPosition);
                }
            }
            throw new IllegalArgumentException(Z1.a.e(i9, iCapacity, "end > capacity: ", " > "));
        }
        throw new IllegalArgumentException(Z1.a.e(i9, i7, "end < start: ", " < "));
    }
}
