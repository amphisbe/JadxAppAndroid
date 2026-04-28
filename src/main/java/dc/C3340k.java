package dc;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.AbstractC3930a;

/* JADX INFO: renamed from: dc.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3340k implements Serializable, Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3340k f31224d = new C3340k(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f31225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f31226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient String f31227c;

    public C3340k(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f31225a = data;
    }

    public static int g(C3340k c3340k, C3340k other) {
        c3340k.getClass();
        Intrinsics.checkNotNullParameter(other, "other");
        return c3340k.f(0, other.f31225a);
    }

    public static int k(C3340k c3340k, C3340k other) {
        c3340k.getClass();
        Intrinsics.checkNotNullParameter(other, "other");
        return c3340k.j(-1234567890, other.f31225a);
    }

    public static final C3340k l(byte... data) {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return new C3340k(bArrCopyOf);
    }

    public static /* synthetic */ C3340k p(C3340k c3340k, int i7, int i9, int i10) {
        if ((i10 & 1) != 0) {
            i7 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = -1234567890;
        }
        return c3340k.o(i7, i9);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        int i7 = objectInputStream.readInt();
        Intrinsics.checkNotNullParameter(objectInputStream, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "byteCount < 0: ").toString());
        }
        byte[] bArr = new byte[i7];
        int i9 = 0;
        while (i9 < i7) {
            int i10 = objectInputStream.read(bArr, i9, i7 - i9);
            if (i10 == -1) {
                throw new EOFException();
            }
            i9 += i10;
        }
        C3340k c3340k = new C3340k(bArr);
        Field declaredField = C3340k.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(this, c3340k.f31225a);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f31225a.length);
        objectOutputStream.write(this.f31225a);
    }

    public String a() {
        byte[] bArr = this.f31225a;
        byte[] map = AbstractC3330a.f31208a;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i7 = 0;
        int i9 = 0;
        while (i7 < length) {
            byte b8 = bArr[i7];
            int i10 = i7 + 2;
            byte b10 = bArr[i7 + 1];
            i7 += 3;
            byte b11 = bArr[i10];
            bArr2[i9] = map[(b8 & 255) >> 2];
            bArr2[i9 + 1] = map[((b8 & 3) << 4) | ((b10 & 255) >> 4)];
            int i11 = i9 + 3;
            bArr2[i9 + 2] = map[((b10 & 15) << 2) | ((b11 & 255) >> 6)];
            i9 += 4;
            bArr2[i11] = map[b11 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b12 = bArr[i7];
            bArr2[i9] = map[(b12 & 255) >> 2];
            bArr2[i9 + 1] = map[(b12 & 3) << 4];
            bArr2[i9 + 2] = 61;
            bArr2[i9 + 3] = 61;
        } else if (length2 == 2) {
            int i12 = i7 + 1;
            byte b13 = bArr[i7];
            byte b14 = bArr[i12];
            bArr2[i9] = map[(b13 & 255) >> 2];
            bArr2[i9 + 1] = map[((b13 & 3) << 4) | ((b14 & 255) >> 4)];
            bArr2[i9 + 2] = map[(b14 & 15) << 2];
            bArr2[i9 + 3] = 61;
        }
        Intrinsics.checkNotNullParameter(bArr2, "<this>");
        return new String(bArr2, AbstractC3930a.f34522a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int compareTo(dc.C3340k r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r0 = r9.d()
            int r1 = r10.d()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.i(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.i(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C3340k.compareTo(dc.k):int");
    }

    public C3340k c(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f31225a, 0, d());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new C3340k(bArrDigest);
    }

    public int d() {
        return this.f31225a.length;
    }

    public String e() {
        byte[] bArr = this.f31225a;
        char[] cArr = new char[bArr.length * 2];
        int i7 = 0;
        for (byte b8 : bArr) {
            int i9 = i7 + 1;
            char[] cArr2 = ec.b.f31643a;
            cArr[i7] = cArr2[(b8 >> 4) & 15];
            i7 += 2;
            cArr[i9] = cArr2[b8 & 15];
        }
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3340k) {
            C3340k c3340k = (C3340k) obj;
            int iD = c3340k.d();
            byte[] bArr = this.f31225a;
            if (iD == bArr.length && c3340k.m(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public int f(int i7, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int length = this.f31225a.length - other.length;
        int iMax = Math.max(i7, 0);
        if (iMax <= length) {
            while (!P4.f.h(this.f31225a, iMax, 0, other, other.length)) {
                if (iMax != length) {
                    iMax++;
                }
            }
            return iMax;
        }
        return -1;
    }

    public byte[] h() {
        return this.f31225a;
    }

    public int hashCode() {
        int i7 = this.f31226b;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = Arrays.hashCode(this.f31225a);
        this.f31226b = iHashCode;
        return iHashCode;
    }

    public byte i(int i7) {
        return this.f31225a[i7];
    }

    public int j(int i7, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (i7 == -1234567890) {
            i7 = d();
        }
        for (int iMin = Math.min(i7, this.f31225a.length - other.length); -1 < iMin; iMin--) {
            if (P4.f.h(this.f31225a, iMin, 0, other, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean m(int i7, int i9, int i10, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i7 >= 0) {
            byte[] bArr = this.f31225a;
            if (i7 <= bArr.length - i10 && i9 >= 0 && i9 <= other.length - i10 && P4.f.h(bArr, i7, i9, other, i10)) {
                return true;
            }
        }
        return false;
    }

    public boolean n(int i7, C3340k other, int i9) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.m(0, i7, i9, this.f31225a);
    }

    public C3340k o(int i7, int i9) {
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (i9 == -1234567890) {
            i9 = d();
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f31225a;
        if (i9 > bArr.length) {
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.h(new StringBuilder("endIndex > length("), this.f31225a.length, ')').toString());
        }
        if (i9 - i7 >= 0) {
            return (i7 == 0 && i9 == bArr.length) ? this : new C3340k(Yb.d.M(i7, i9, bArr));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    public C3340k q() {
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f31225a;
            if (i7 >= bArr.length) {
                return this;
            }
            byte b8 = bArr[i7];
            if (b8 >= 65 && b8 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i7] = (byte) (b8 + 32);
                for (int i9 = i7 + 1; i9 < bArrCopyOf.length; i9++) {
                    byte b10 = bArrCopyOf[i9];
                    if (b10 >= 65 && b10 <= 90) {
                        bArrCopyOf[i9] = (byte) (b10 + 32);
                    }
                }
                return new C3340k(bArrCopyOf);
            }
            i7++;
        }
    }

    public final String r() {
        String str = this.f31227c;
        if (str != null) {
            return str;
        }
        byte[] bArrH = h();
        Intrinsics.checkNotNullParameter(bArrH, "<this>");
        String str2 = new String(bArrH, AbstractC3930a.f34522a);
        this.f31227c = str2;
        return str2;
    }

    public void s(C3337h buffer, int i7) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        buffer.R(this.f31225a, 0, i7);
    }

    public String toString() {
        byte b8;
        int i7;
        byte[] bArr = this.f31225a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        loop0: while (true) {
            if (i9 >= length) {
                break;
            }
            byte b10 = bArr[i9];
            if (b10 >= 0) {
                int i12 = i11 + 1;
                if (i11 == 64) {
                    break;
                }
                if ((b10 != 10 && b10 != 13 && ((b10 >= 0 && b10 < 32) || (127 <= b10 && b10 < 160))) || b10 == 65533) {
                    break;
                }
                i10 += b10 < 65536 ? 1 : 2;
                i9++;
                while (true) {
                    i11 = i12;
                    if (i9 < length && (b8 = bArr[i9]) >= 0) {
                        i9++;
                        i12 = i11 + 1;
                        if (i11 == 64) {
                            break loop0;
                        }
                        if ((b8 != 10 && b8 != 13 && ((b8 >= 0 && b8 < 32) || (127 <= b8 && b8 < 160))) || b8 == 65533) {
                            break loop0;
                        }
                        i10 += b8 < 65536 ? 1 : 2;
                    } else {
                        break;
                    }
                }
            } else if ((b10 >> 5) == -2) {
                int i13 = i9 + 1;
                if (length > i13) {
                    byte b11 = bArr[i13];
                    if ((b11 & 192) == 128) {
                        int i14 = (b11 ^ ByteCompanionObject.MIN_VALUE) ^ (b10 << 6);
                        if (i14 >= 128) {
                            i7 = i11 + 1;
                            if (i11 == 64) {
                                break;
                            }
                            if ((i14 != 10 && i14 != 13 && ((i14 >= 0 && i14 < 32) || (127 <= i14 && i14 < 160))) || i14 == 65533) {
                                break;
                            }
                            i10 += i14 < 65536 ? 1 : 2;
                            i9 += 2;
                            i11 = i7;
                        } else if (i11 != 64) {
                            break;
                        }
                    } else if (i11 != 64) {
                        break;
                    }
                } else if (i11 != 64) {
                    break;
                }
            } else if ((b10 >> 4) == -2) {
                int i15 = i9 + 2;
                if (length > i15) {
                    byte b12 = bArr[i9 + 1];
                    if ((b12 & 192) == 128) {
                        byte b13 = bArr[i15];
                        if ((b13 & 192) == 128) {
                            int i16 = ((b13 ^ ByteCompanionObject.MIN_VALUE) ^ (b12 << 6)) ^ (b10 << 12);
                            if (i16 < 2048) {
                                if (i11 != 64) {
                                    break;
                                }
                            } else if (55296 > i16 || i16 >= 57344) {
                                i7 = i11 + 1;
                                if (i11 == 64) {
                                    break;
                                }
                                if ((i16 != 10 && i16 != 13 && ((i16 >= 0 && i16 < 32) || (127 <= i16 && i16 < 160))) || i16 == 65533) {
                                    break;
                                }
                                i10 += i16 < 65536 ? 1 : 2;
                                i9 += 3;
                                i11 = i7;
                            } else if (i11 != 64) {
                                break;
                            }
                        } else if (i11 != 64) {
                            break;
                        }
                    } else if (i11 != 64) {
                        break;
                    }
                } else if (i11 != 64) {
                    break;
                }
            } else if ((b10 >> 3) == -2) {
                int i17 = i9 + 3;
                if (length > i17) {
                    byte b14 = bArr[i9 + 1];
                    if ((b14 & 192) == 128) {
                        byte b15 = bArr[i9 + 2];
                        if ((b15 & 192) == 128) {
                            byte b16 = bArr[i17];
                            if ((b16 & 192) == 128) {
                                int i18 = (((b16 ^ ByteCompanionObject.MIN_VALUE) ^ (b15 << 6)) ^ (b14 << 12)) ^ (b10 << 18);
                                if (i18 > 1114111) {
                                    if (i11 != 64) {
                                        break;
                                    }
                                } else if (55296 > i18 || i18 >= 57344) {
                                    if (i18 >= 65536) {
                                        i7 = i11 + 1;
                                        if (i11 == 64) {
                                            break;
                                        }
                                        if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                                            break;
                                        }
                                        i10 += i18 < 65536 ? 1 : 2;
                                        i9 += 4;
                                        i11 = i7;
                                    } else if (i11 != 64) {
                                        break;
                                    }
                                } else if (i11 != 64) {
                                    break;
                                }
                            } else if (i11 != 64) {
                                break;
                            }
                        } else if (i11 != 64) {
                            break;
                        }
                    } else if (i11 != 64) {
                        break;
                    }
                } else if (i11 != 64) {
                    break;
                }
            } else if (i11 != 64) {
                break;
            }
        }
        i10 = -1;
        if (i10 != -1) {
            String strR = r();
            String strSubstring = strR.substring(0, i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strA0 = mb.u.a0(mb.u.a0(mb.u.a0(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i10 >= strR.length()) {
                return com.mbridge.msdk.video.bt.component.e.f(']', "[text=", strA0);
            }
            return "[size=" + this.f31225a.length + " text=" + strA0 + "…]";
        }
        if (this.f31225a.length <= 64) {
            return "[hex=" + e() + ']';
        }
        StringBuilder sb2 = new StringBuilder("[size=");
        sb2.append(this.f31225a.length);
        sb2.append(" hex=");
        Intrinsics.checkNotNullParameter(this, "<this>");
        byte[] bArr2 = this.f31225a;
        if (64 > bArr2.length) {
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.h(new StringBuilder("endIndex > length("), this.f31225a.length, ')').toString());
        }
        sb2.append((64 == bArr2.length ? this : new C3340k(Yb.d.M(0, 64, bArr2))).e());
        sb2.append("…]");
        return sb2.toString();
    }
}
