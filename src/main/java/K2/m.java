package K2;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class m implements B2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f4643a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f4644b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static ImageHeaderParser$ImageType d(l lVar) {
        try {
            int iC = lVar.c();
            if (iC == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iH = (iC << 8) | lVar.h();
            if (iH == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iH2 = (iH << 8) | lVar.h();
            if (iH2 == -1991225785) {
                lVar.skip(21L);
                try {
                    return lVar.h() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (k unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iH2 != 1380533830) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            lVar.skip(4L);
            if (((lVar.c() << 16) | lVar.c()) != 1464156752) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iC2 = (lVar.c() << 16) | lVar.c();
            if ((iC2 & (-256)) != 1448097792) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i7 = iC2 & 255;
            if (i7 == 88) {
                lVar.skip(4L);
                return (lVar.h() & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (i7 != 76) {
                return ImageHeaderParser$ImageType.WEBP;
            }
            lVar.skip(4L);
            return (lVar.h() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
        } catch (k unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int e(R1.q qVar) throws IOException {
        short sH;
        int iC;
        long j;
        long jSkip;
        do {
            short sH2 = qVar.h();
            if (sH2 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sH2));
                }
                return -1;
            }
            sH = qVar.h();
            if (sH == 218) {
                return -1;
            }
            if (sH == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iC = qVar.c() - 2;
            if (sH == 225) {
                return iC;
            }
            j = iC;
            jSkip = qVar.skip(j);
        } while (jSkip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder sbS = AbstractC3879d.s("Unable to skip enough data, type: ", sH, ", wanted to skip: ", iC, ", but actually skipped: ");
            sbS.append(jSkip);
            Log.d("DfltImageHeaderParser", sbS.toString());
        }
        return -1;
    }

    public static int f(R1.q qVar, byte[] bArr, int i7) throws k {
        ByteOrder byteOrder;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i7 && (i11 = ((InputStream) qVar.f6940b).read(bArr, i10, i7 - i10)) != -1) {
            i10 += i11;
        }
        if (i10 == 0 && i11 == -1) {
            throw new k();
        }
        if (i10 != i7) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i7 + ", actually read: " + i10);
            }
            return -1;
        }
        short s3 = 1;
        byte[] bArr2 = f4643a;
        boolean z3 = bArr != null && i7 > bArr2.length;
        if (z3) {
            int i12 = 0;
            while (true) {
                if (i12 >= bArr2.length) {
                    break;
                }
                if (bArr[i12] != bArr2[i12]) {
                    z3 = false;
                    break;
                }
                i12++;
            }
        }
        if (!z3) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        j jVar = new j(bArr, i7);
        short sA = jVar.a(6);
        if (sA != 18761) {
            if (sA != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sA));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        ByteBuffer byteBuffer = jVar.f4642a;
        byteBuffer.order(byteOrder);
        int i13 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
        short sA2 = jVar.a(i13 + 6);
        while (i9 < sA2) {
            int i14 = (i9 * 12) + i13 + 8;
            short sA3 = jVar.a(i14);
            if (sA3 == 274) {
                short sA4 = jVar.a(i14 + 2);
                if (sA4 >= s3 && sA4 <= 12) {
                    int i15 = i14 + 4;
                    int i16 = byteBuffer.remaining() - i15 >= 4 ? byteBuffer.getInt(i15) : -1;
                    if (i16 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            StringBuilder sbS = AbstractC3879d.s("Got tagIndex=", i9, " tagType=", sA3, " formatCode=");
                            sbS.append((int) sA4);
                            sbS.append(" componentCount=");
                            sbS.append(i16);
                            Log.d("DfltImageHeaderParser", sbS.toString());
                        }
                        int i17 = i16 + f4644b[sA4];
                        if (i17 <= 4) {
                            int i18 = i14 + 8;
                            if (i18 < 0 || i18 > byteBuffer.remaining()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i18 + " tagType=" + ((int) sA3));
                                }
                            } else {
                                if (i17 >= 0 && i17 + i18 <= byteBuffer.remaining()) {
                                    return jVar.a(i18);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sA3));
                                }
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sA4));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sA4));
                }
            }
            i9++;
            s3 = 1;
        }
        return -1;
    }

    @Override // B2.d
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        X2.g.c(byteBuffer, "Argument must not be null");
        return d(new i(byteBuffer, 0));
    }

    @Override // B2.d
    public final ImageHeaderParser$ImageType b(InputStream inputStream) {
        return d(new R1.q(inputStream, 21));
    }

    @Override // B2.d
    public final int c(InputStream inputStream, E2.f fVar) throws IOException {
        R1.q qVar = new R1.q(inputStream, 21);
        X2.g.c(fVar, "Argument must not be null");
        try {
            int iC = qVar.c();
            if (!((iC & 65496) == 65496 || iC == 19789 || iC == 18761)) {
                if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                    return -1;
                }
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iC);
                return -1;
            }
            int iE = e(qVar);
            if (iE == -1) {
                if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                    return -1;
                }
                Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                return -1;
            }
            byte[] bArr = (byte[]) fVar.c(byte[].class, iE);
            try {
                int iF = f(qVar, bArr, iE);
                fVar.g(bArr);
                return iF;
            } catch (Throwable th) {
                fVar.g(bArr);
                throw th;
            }
        } catch (k unused) {
            return -1;
        }
    }
}
