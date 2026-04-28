package com.pgl.ssdk;

import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {
    public static o<ByteBuffer, Long> a(q qVar) throws IOException {
        if (qVar.a() < 22) {
            return null;
        }
        o<ByteBuffer, Long> oVarA = a(qVar, 0);
        return oVarA != null ? oVarA : a(qVar, ExifInterface.COLOR_SPACE_UNCALIBRATED);
    }

    private static int b(ByteBuffer byteBuffer) {
        a(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            return -1;
        }
        int i7 = iCapacity - 22;
        int iMin = Math.min(i7, ExifInterface.COLOR_SPACE_UNCALIBRATED);
        for (int i9 = 0; i9 <= iMin; i9++) {
            int i10 = i7 - i9;
            if (byteBuffer.getInt(i10) == 101010256 && a(byteBuffer, i10 + 20) == i9) {
                return i10;
            }
        }
        return -1;
    }

    public static long c(ByteBuffer byteBuffer) {
        a(byteBuffer);
        return b(byteBuffer, byteBuffer.position() + 16);
    }

    public static long d(ByteBuffer byteBuffer) {
        a(byteBuffer);
        return b(byteBuffer, byteBuffer.position() + 12);
    }

    public static int e(ByteBuffer byteBuffer) {
        a(byteBuffer);
        return a(byteBuffer, byteBuffer.position() + 10);
    }

    private static o<ByteBuffer, Long> a(q qVar, int i7) throws IOException {
        if (i7 >= 0 && i7 <= 65535) {
            long jA = qVar.a();
            if (jA < 22) {
                return null;
            }
            int iMin = ((int) Math.min(i7, jA - 22)) + 22;
            long j = jA - ((long) iMin);
            ByteBuffer byteBufferA = qVar.a(j, iMin);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferA.order(byteOrder);
            int iB = b(byteBufferA);
            if (iB == -1) {
                return null;
            }
            byteBufferA.position(iB);
            ByteBuffer byteBufferSlice = byteBufferA.slice();
            byteBufferSlice.order(byteOrder);
            return o.a(byteBufferSlice, Long.valueOf(j + ((long) iB)));
        }
        throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(i7)));
    }

    public static long b(ByteBuffer byteBuffer, int i7) {
        return ((long) byteBuffer.getInt(i7)) & 4294967295L;
    }

    public static void a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static int a(ByteBuffer byteBuffer, int i7) {
        return byteBuffer.getShort(i7) & 65535;
    }
}
