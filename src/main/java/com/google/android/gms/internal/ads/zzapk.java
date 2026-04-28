package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class zzapk {
    public static long zza(ByteBuffer byteBuffer) {
        zzg(byteBuffer);
        return zze(byteBuffer, byteBuffer.position() + 16);
    }

    public static long zzb(ByteBuffer byteBuffer) {
        zzg(byteBuffer);
        return zze(byteBuffer, byteBuffer.position() + 12);
    }

    public static Pair zzc(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair pairZzf = zzf(randomAccessFile, 0);
        return pairZzf != null ? pairZzf : zzf(randomAccessFile, ExifInterface.COLOR_SPACE_UNCALIBRATED);
    }

    public static void zzd(ByteBuffer byteBuffer, long j) {
        zzg(byteBuffer);
        int iPosition = byteBuffer.position() + 16;
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException(Z1.a.f(j, "uint32 value of out range: "));
        }
        byteBuffer.putInt(byteBuffer.position() + iPosition, (int) j);
    }

    private static long zze(ByteBuffer byteBuffer, int i7) {
        return ((long) byteBuffer.getInt(i7)) & 4294967295L;
    }

    private static Pair zzf(RandomAccessFile randomAccessFile, int i7) throws IOException {
        int i9;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i7, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        zzg(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity < 22) {
            i9 = -1;
        } else {
            int i10 = iCapacity - 22;
            int iMin = Math.min(i10, ExifInterface.COLOR_SPACE_UNCALIBRATED);
            for (int i11 = 0; i11 < iMin; i11++) {
                i9 = i10 - i11;
                if (byteBufferAllocate.getInt(i9) == 101010256 && ((char) byteBufferAllocate.getShort(i9 + 20)) == i11) {
                    break;
                }
            }
            i9 = -1;
        }
        if (i9 == -1) {
            return null;
        }
        byteBufferAllocate.position(i9);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i9)));
    }

    private static void zzg(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }
}
