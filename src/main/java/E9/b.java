package E9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import r6.C4350b;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f2377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f2380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f2385i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C4350b f2387m;

    public b() {
        if (C4350b.f36973a == null) {
            C4350b.f36973a = new C4350b();
        }
        C4350b c4350b = C4350b.f36973a;
        this.f2379c = 1;
        this.f2380d = null;
        this.f2381e = 0;
        this.f2382f = false;
        this.f2383g = false;
        this.f2385i = new int[16];
        this.j = 0;
        this.k = 0;
        this.f2386l = false;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(1024).order(ByteOrder.LITTLE_ENDIAN);
        this.f2377a = byteBufferOrder;
        this.f2387m = c4350b;
        this.f2378b = byteBufferOrder.capacity();
    }

    public final void a(int i7, int i9) {
        if (this.f2386l || i9 != 0) {
            h(4, 0);
            i(i9);
            k(i7);
        }
    }

    public final void b(int i7, int i9) {
        if (this.f2386l || i9 != 0) {
            h(4, 0);
            i((g() - i9) + 4);
            k(i7);
        }
    }

    public final void c(short s3) {
        h(2, 0);
        ByteBuffer byteBuffer = this.f2377a;
        int i7 = this.f2378b - 2;
        this.f2378b = i7;
        byteBuffer.putShort(i7, s3);
    }

    public final void d(int i7, int i9) {
        if (i9 != 0) {
            if (i9 != g()) {
                throw new AssertionError("FlatBuffers: struct must be serialized inline.");
            }
            k(i7);
        }
    }

    public final int e(String str) {
        char c5;
        char c8;
        int i7;
        int i9;
        int i10;
        int i11;
        char cCharAt;
        this.f2387m.getClass();
        int length = str.length();
        int i12 = 0;
        int i13 = 0;
        while (i13 < length && str.charAt(i13) < 128) {
            i13++;
        }
        int i14 = length;
        while (true) {
            c5 = 55296;
            c8 = 2048;
            if (i13 >= length) {
                break;
            }
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 2048) {
                i14 += (127 - cCharAt2) >>> 31;
                i13++;
            } else {
                int length2 = str.length();
                int i15 = 0;
                while (i13 < length2) {
                    char cCharAt3 = str.charAt(i13);
                    if (cCharAt3 < 2048) {
                        i15 += (127 - cCharAt3) >>> 31;
                    } else {
                        i15 += 2;
                        if (55296 <= cCharAt3 && cCharAt3 <= 57343) {
                            if (Character.codePointAt(str, i13) < 65536) {
                                throw new Ab.i(i13, length2);
                            }
                            i13++;
                        }
                    }
                    i13++;
                }
                i14 += i15;
            }
        }
        if (i14 < length) {
            throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i14) + 4294967296L));
        }
        h(1, 0);
        ByteBuffer byteBuffer = this.f2377a;
        int i16 = this.f2378b - 1;
        this.f2378b = i16;
        byteBuffer.put(i16, (byte) 0);
        if (this.f2382f) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        this.k = i14;
        h(4, i14);
        h(1, i14);
        this.f2382f = true;
        ByteBuffer byteBuffer2 = this.f2377a;
        int i17 = this.f2378b - i14;
        this.f2378b = i17;
        byteBuffer2.position(i17);
        ByteBuffer byteBuffer3 = this.f2377a;
        if (byteBuffer3.hasArray()) {
            int iArrayOffset = byteBuffer3.arrayOffset();
            byte[] bArrArray = byteBuffer3.array();
            int iPosition = byteBuffer3.position() + iArrayOffset;
            int iRemaining = byteBuffer3.remaining();
            int length3 = str.length();
            int i18 = iRemaining + iPosition;
            while (i12 < length3) {
                int i19 = i12 + iPosition;
                if (i19 >= i18 || (cCharAt = str.charAt(i12)) >= 128) {
                    break;
                }
                bArrArray[i19] = (byte) cCharAt;
                i12++;
            }
            if (i12 == length3) {
                i9 = iPosition + length3;
            } else {
                i9 = iPosition + i12;
                while (i12 < length3) {
                    char cCharAt4 = str.charAt(i12);
                    if (cCharAt4 < 128 && i9 < i18) {
                        bArrArray[i9] = (byte) cCharAt4;
                        i9++;
                    } else if (cCharAt4 < c8 && i9 <= i18 - 2) {
                        int i20 = i9 + 1;
                        bArrArray[i9] = (byte) ((cCharAt4 >>> 6) | 960);
                        i9 += 2;
                        bArrArray[i20] = (byte) ((cCharAt4 & '?') | 128);
                    } else {
                        if ((cCharAt4 >= c5 && 57343 >= cCharAt4) || i9 > i18 - 3) {
                            if (i9 > i18 - 4) {
                                if (55296 <= cCharAt4 && cCharAt4 <= 57343 && ((i10 = i12 + 1) == str.length() || !Character.isSurrogatePair(cCharAt4, str.charAt(i10)))) {
                                    throw new Ab.i(i12, length3);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt4 + " at index " + i9);
                            }
                            int i21 = i12 + 1;
                            if (i21 != str.length()) {
                                char cCharAt5 = str.charAt(i21);
                                if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                    int codePoint = Character.toCodePoint(cCharAt4, cCharAt5);
                                    bArrArray[i9] = (byte) ((codePoint >>> 18) | 240);
                                    bArrArray[i9 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i22 = i9 + 3;
                                    bArrArray[i9 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i9 += 4;
                                    bArrArray[i22] = (byte) ((codePoint & 63) | 128);
                                    i12 = i21;
                                } else {
                                    i11 = 1;
                                    i12 = i21;
                                }
                            } else {
                                i11 = 1;
                            }
                            throw new Ab.i(i12 - i11, length3);
                        }
                        bArrArray[i9] = (byte) ((cCharAt4 >>> '\f') | 480);
                        int i23 = i9 + 2;
                        bArrArray[i9 + 1] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                        i9 += 3;
                        bArrArray[i23] = (byte) ((cCharAt4 & '?') | 128);
                    }
                    i12++;
                    c5 = 55296;
                    c8 = 2048;
                }
            }
            byteBuffer3.position(i9 - iArrayOffset);
        } else {
            int length4 = str.length();
            int iPosition2 = byteBuffer3.position();
            int i24 = 0;
            while (i24 < length4) {
                try {
                    char cCharAt6 = str.charAt(i24);
                    if (cCharAt6 >= 128) {
                        break;
                    }
                    byteBuffer3.put(iPosition2 + i24, (byte) cCharAt6);
                    i24++;
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            if (i24 == length4) {
                byteBuffer3.position(iPosition2 + i24);
            } else {
                iPosition2 += i24;
                while (i24 < length4) {
                    char cCharAt7 = str.charAt(i24);
                    if (cCharAt7 >= 128) {
                        if (cCharAt7 < 2048) {
                            int i25 = iPosition2 + 1;
                            try {
                                byteBuffer3.put(iPosition2, (byte) ((cCharAt7 >>> 6) | 192));
                                byteBuffer3.put(i25, (byte) ((cCharAt7 & '?') | 128));
                                iPosition2 = i25;
                                i7 = 1;
                            } catch (IndexOutOfBoundsException unused2) {
                                iPosition2 = i25;
                            }
                        } else {
                            if (cCharAt7 >= 55296 && 57343 >= cCharAt7) {
                                int i26 = i24 + 1;
                                if (i26 != length4) {
                                    try {
                                        char cCharAt8 = str.charAt(i26);
                                        if (Character.isSurrogatePair(cCharAt7, cCharAt8)) {
                                            int codePoint2 = Character.toCodePoint(cCharAt7, cCharAt8);
                                            int i27 = iPosition2 + 1;
                                            try {
                                                byteBuffer3.put(iPosition2, (byte) ((codePoint2 >>> 18) | 240));
                                                int i28 = iPosition2 + 2;
                                                try {
                                                    byteBuffer3.put(i27, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                                    iPosition2 += 3;
                                                    byteBuffer3.put(i28, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                                    byteBuffer3.put(iPosition2, (byte) ((codePoint2 & 63) | 128));
                                                    i24 = i26;
                                                    i7 = 1;
                                                } catch (IndexOutOfBoundsException unused3) {
                                                    i24 = i26;
                                                    iPosition2 = i28;
                                                }
                                            } catch (IndexOutOfBoundsException unused4) {
                                                iPosition2 = i27;
                                                i24 = i26;
                                            }
                                        } else {
                                            i24 = i26;
                                        }
                                    } catch (IndexOutOfBoundsException unused5) {
                                    }
                                }
                                throw new Ab.i(i24, length4);
                            }
                            int i29 = iPosition2 + 1;
                            try {
                                byteBuffer3.put(iPosition2, (byte) ((cCharAt7 >>> '\f') | 224));
                                iPosition2 += 2;
                                byteBuffer3.put(i29, (byte) (((cCharAt7 >>> 6) & 63) | 128));
                                byteBuffer3.put(iPosition2, (byte) ((cCharAt7 & '?') | 128));
                                i7 = 1;
                            } catch (IndexOutOfBoundsException unused6) {
                                iPosition2 = i29;
                            }
                            i24 += i7;
                            iPosition2 += i7;
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(i24) + " at index " + (Math.max(i24, (iPosition2 - byteBuffer3.position()) + 1) + byteBuffer3.position()));
                    }
                    byteBuffer3.put(iPosition2, (byte) cCharAt7);
                    i7 = 1;
                    i24 += i7;
                    iPosition2 += i7;
                }
                byteBuffer3.position(iPosition2);
            }
        }
        if (!this.f2382f) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.f2382f = false;
        i(this.k);
        return g();
    }

    public final int f() {
        int i7;
        if (this.f2380d == null || !this.f2382f) {
            throw new AssertionError("FlatBuffers: endTable called without startTable");
        }
        h(4, 0);
        i(0);
        int iG = g();
        int i9 = this.f2381e - 1;
        while (i9 >= 0 && this.f2380d[i9] == 0) {
            i9--;
        }
        for (int i10 = i9; i10 >= 0; i10--) {
            int i11 = this.f2380d[i10];
            c((short) (i11 != 0 ? iG - i11 : 0));
        }
        c((short) (iG - this.f2384h));
        c((short) ((i9 + 3) * 2));
        int i12 = 0;
        loop2: while (true) {
            if (i12 >= this.j) {
                i7 = 0;
                break;
            }
            int iCapacity = this.f2377a.capacity() - this.f2385i[i12];
            int i13 = this.f2378b;
            short s3 = this.f2377a.getShort(iCapacity);
            if (s3 == this.f2377a.getShort(i13)) {
                for (int i14 = 2; i14 < s3; i14 += 2) {
                    if (this.f2377a.getShort(iCapacity + i14) != this.f2377a.getShort(i13 + i14)) {
                        break;
                    }
                }
                i7 = this.f2385i[i12];
                break loop2;
            }
            i12++;
        }
        if (i7 != 0) {
            int iCapacity2 = this.f2377a.capacity() - iG;
            this.f2378b = iCapacity2;
            this.f2377a.putInt(iCapacity2, i7 - iG);
        } else {
            int i15 = this.j;
            int[] iArr = this.f2385i;
            if (i15 == iArr.length) {
                this.f2385i = Arrays.copyOf(iArr, i15 * 2);
            }
            int[] iArr2 = this.f2385i;
            int i16 = this.j;
            this.j = i16 + 1;
            iArr2[i16] = g();
            ByteBuffer byteBuffer = this.f2377a;
            byteBuffer.putInt(byteBuffer.capacity() - iG, g() - iG);
        }
        this.f2382f = false;
        return iG;
    }

    public final int g() {
        return this.f2377a.capacity() - this.f2378b;
    }

    public final void h(int i7, int i9) {
        int i10;
        if (i7 > this.f2379c) {
            this.f2379c = i7;
        }
        int i11 = ((~((this.f2377a.capacity() - this.f2378b) + i9)) + 1) & (i7 - 1);
        while (this.f2378b < i11 + i7 + i9) {
            int iCapacity = this.f2377a.capacity();
            ByteBuffer byteBuffer = this.f2377a;
            int iCapacity2 = byteBuffer.capacity();
            if (iCapacity2 == 0) {
                i10 = 1024;
            } else {
                i10 = 2147483639;
                if (iCapacity2 == 2147483639) {
                    throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
                }
                if (((-1073741824) & iCapacity2) == 0) {
                    i10 = iCapacity2 << 1;
                }
            }
            byteBuffer.position(0);
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.position(byteBufferOrder.clear().capacity() - iCapacity2);
            byteBufferOrder.put(byteBuffer);
            this.f2377a = byteBufferOrder;
            this.f2378b = (byteBufferOrder.capacity() - iCapacity) + this.f2378b;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBuffer2 = this.f2377a;
            int i13 = this.f2378b - 1;
            this.f2378b = i13;
            byteBuffer2.put(i13, (byte) 0);
        }
    }

    public final void i(int i7) {
        ByteBuffer byteBuffer = this.f2377a;
        int i9 = this.f2378b - 4;
        this.f2378b = i9;
        byteBuffer.putInt(i9, i7);
    }

    public final byte[] j() {
        int i7 = this.f2378b;
        int iCapacity = this.f2377a.capacity() - this.f2378b;
        if (!this.f2383g) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
        byte[] bArr = new byte[iCapacity];
        this.f2377a.position(i7);
        this.f2377a.get(bArr);
        return bArr;
    }

    public final void k(int i7) {
        this.f2380d[i7] = g();
    }

    public final void l(int i7) {
        if (this.f2382f) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        int[] iArr = this.f2380d;
        if (iArr == null || iArr.length < i7) {
            this.f2380d = new int[i7];
        }
        this.f2381e = i7;
        Arrays.fill(this.f2380d, 0, i7, 0);
        this.f2382f = true;
        this.f2384h = g();
    }
}
