package o7;

import java.util.EnumMap;
import k7.C3783b;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35535b;

    public /* synthetic */ f(int i7) {
        this.f35535b = i7;
    }

    @Override // com.bumptech.glide.e, h7.d
    public final C3783b i(String str, int i7, EnumMap enumMap) {
        switch (this.f35535b) {
            case 0:
                if (i7 == 8) {
                    return super.i(str, i7, enumMap);
                }
                throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
            case 1:
                if (i7 == 7) {
                    return super.i(str, i7, enumMap);
                }
                throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
            default:
                if (i7 == 16) {
                    return super.i(str, i7, enumMap);
                }
                throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
        }
    }

    @Override // com.bumptech.glide.e
    public final boolean[] l(String str) {
        switch (this.f35535b) {
            case 0:
                int length = str.length();
                if (length == 12) {
                    try {
                        str = str + i.F0(str);
                    } catch (h7.b e2) {
                        throw new IllegalArgumentException(e2);
                    }
                } else {
                    if (length != 13) {
                        throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
                    }
                    try {
                        if (!i.E0(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (h7.b unused) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                int i7 = e.f35533h[Character.digit(str.charAt(0), 10)];
                boolean[] zArr = new boolean[95];
                int iB = com.bumptech.glide.e.b(zArr, 0, i.f35542c, true);
                for (int i9 = 1; i9 <= 6; i9++) {
                    int iDigit = Character.digit(str.charAt(i9), 10);
                    if (((i7 >> (6 - i9)) & 1) == 1) {
                        iDigit += 10;
                    }
                    iB += com.bumptech.glide.e.b(zArr, iB, i.f35546g[iDigit], false);
                }
                int iB2 = com.bumptech.glide.e.b(zArr, iB, i.f35543d, false) + iB;
                for (int i10 = 7; i10 <= 12; i10++) {
                    iB2 += com.bumptech.glide.e.b(zArr, iB2, i.f35545f[Character.digit(str.charAt(i10), 10)], true);
                }
                com.bumptech.glide.e.b(zArr, iB2, i.f35542c, true);
                return zArr;
            case 1:
                int length2 = str.length();
                if (length2 == 7) {
                    try {
                        str = str + i.F0(str);
                    } catch (h7.b e10) {
                        throw new IllegalArgumentException(e10);
                    }
                } else {
                    if (length2 != 8) {
                        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length2)));
                    }
                    try {
                        if (!i.E0(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (h7.b unused2) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                boolean[] zArr2 = new boolean[67];
                int iB3 = com.bumptech.glide.e.b(zArr2, 0, i.f35542c, true);
                for (int i11 = 0; i11 <= 3; i11++) {
                    iB3 += com.bumptech.glide.e.b(zArr2, iB3, i.f35545f[Character.digit(str.charAt(i11), 10)], false);
                }
                int iB4 = com.bumptech.glide.e.b(zArr2, iB3, i.f35543d, false) + iB3;
                for (int i12 = 4; i12 <= 7; i12++) {
                    iB4 += com.bumptech.glide.e.b(zArr2, iB4, i.f35545f[Character.digit(str.charAt(i12), 10)], true);
                }
                com.bumptech.glide.e.b(zArr2, iB4, i.f35542c, true);
                return zArr2;
            default:
                int length3 = str.length();
                if (length3 == 7) {
                    try {
                        str = str + i.F0(e.G0(str));
                    } catch (h7.b e11) {
                        throw new IllegalArgumentException(e11);
                    }
                } else {
                    if (length3 != 8) {
                        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length3)));
                    }
                    try {
                        if (!i.E0(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (h7.b unused3) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                int iDigit2 = Character.digit(str.charAt(0), 10);
                if (iDigit2 != 0 && iDigit2 != 1) {
                    throw new IllegalArgumentException("Number system must be 0 or 1");
                }
                int i13 = e.f35534i[iDigit2][Character.digit(str.charAt(7), 10)];
                boolean[] zArr3 = new boolean[51];
                int iB5 = com.bumptech.glide.e.b(zArr3, 0, i.f35542c, true);
                for (int i14 = 1; i14 <= 6; i14++) {
                    int iDigit3 = Character.digit(str.charAt(i14), 10);
                    if (((i13 >> (6 - i14)) & 1) == 1) {
                        iDigit3 += 10;
                    }
                    iB5 += com.bumptech.glide.e.b(zArr3, iB5, i.f35546g[iDigit3], false);
                }
                com.bumptech.glide.e.b(zArr3, iB5, i.f35544e, false);
                return zArr3;
        }
    }

    @Override // com.bumptech.glide.e
    public final int p() {
        return 9;
    }
}
