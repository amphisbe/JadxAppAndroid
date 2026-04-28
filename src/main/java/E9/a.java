package E9;

import com.ss.ttm.player.MediaPlayer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f2375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2376b;

    public /* synthetic */ a(byte[] bArr, int i7) {
        this.f2375a = bArr;
        this.f2376b = i7;
    }

    public int a(int i7) {
        byte[] bArr = this.f2375a;
        return (bArr[i7] & 255) | (bArr[i7 + 3] << 24) | ((bArr[i7 + 2] & 255) << 16) | ((bArr[i7 + 1] & 255) << 8);
    }

    public long b(int i7) {
        byte[] bArr = this.f2375a;
        int i9 = i7 + 6;
        return (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i9]) & 255) << 48) | (((long) bArr[i7 + 7]) << 56);
    }

    public String c(int i7, int i9) {
        byte[] bArr = this.f2375a;
        if ((i7 | i9 | ((bArr.length - i7) - i9)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i9)));
        }
        int i10 = i7 + i9;
        char[] cArr = new char[i9];
        int i11 = 0;
        while (i7 < i10) {
            byte b8 = bArr[i7];
            if (b8 < 0) {
                break;
            }
            i7++;
            cArr[i11] = (char) b8;
            i11++;
        }
        while (i7 < i10) {
            int i12 = i7 + 1;
            byte b10 = bArr[i7];
            if (b10 >= 0) {
                int i13 = i11 + 1;
                cArr[i11] = (char) b10;
                while (i12 < i10) {
                    byte b11 = bArr[i12];
                    if (b11 < 0) {
                        break;
                    }
                    i12++;
                    cArr[i13] = (char) b11;
                    i13++;
                }
                i11 = i13;
                i7 = i12;
            } else if (b10 < -32) {
                if (i12 >= i10) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                i7 += 2;
                byte b12 = bArr[i12];
                int i14 = i11 + 1;
                if (b10 < -62) {
                    throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
                }
                if (k.d(b12)) {
                    throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
                }
                cArr[i11] = (char) ((b12 & 63) | ((b10 & 31) << 6));
                i11 = i14;
            } else {
                if (b10 >= -16) {
                    if (i12 >= i10 - 2) {
                        throw new IllegalArgumentException("Invalid UTF-8");
                    }
                    byte b13 = bArr[i12];
                    int i15 = i7 + 3;
                    byte b14 = bArr[i7 + 2];
                    i7 += 4;
                    byte b15 = bArr[i15];
                    int i16 = i11 + 1;
                    if (!k.d(b13)) {
                        if ((((b13 + 112) + (b10 << 28)) >> 30) == 0 && !k.d(b14) && !k.d(b15)) {
                            int i17 = ((b13 & 63) << 12) | ((b10 & 7) << 18) | ((b14 & 63) << 6) | (b15 & 63);
                            cArr[i11] = (char) ((i17 >>> 10) + 55232);
                            cArr[i16] = (char) ((i17 & MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD) + 56320);
                            i11 += 2;
                        }
                    }
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                if (i12 >= i10 - 1) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                int i18 = i7 + 2;
                byte b16 = bArr[i12];
                i7 += 3;
                byte b17 = bArr[i18];
                int i19 = i11 + 1;
                if (k.d(b16) || ((b10 == -32 && b16 < -96) || ((b10 == -19 && b16 >= -96) || k.d(b17)))) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                cArr[i11] = (char) (((b16 & 63) << 6) | ((b10 & 15) << 12) | (b17 & 63));
                i11 = i19;
            }
        }
        return new String(cArr, 0, i11);
    }

    public void d(byte b8) {
        int i7 = this.f2376b;
        f(i7 + 1);
        this.f2375a[i7] = b8;
        this.f2376b++;
    }

    public void e(int i7, byte[] bArr) {
        int i9 = this.f2376b;
        f(i7 + i9);
        System.arraycopy(bArr, 0, this.f2375a, i9, i7);
        this.f2376b += i7;
    }

    public void f(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Capacity may not be negative (likely a previous int overflow)");
        }
        byte[] bArr = this.f2375a;
        if (bArr.length >= i7) {
            return;
        }
        int length = bArr.length;
        int i9 = length + (length >> 1);
        if (i9 >= i7) {
            i7 = i9;
        }
        this.f2375a = Arrays.copyOf(bArr, i7);
    }

    public a() {
        this.f2375a = new byte[512];
        this.f2376b = 0;
    }
}
