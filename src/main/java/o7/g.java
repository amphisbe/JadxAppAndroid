package o7;

import java.util.EnumMap;
import k7.C3783b;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35536c = {1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f35537d = {3, 1, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[][] f35538e = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35539b;

    public /* synthetic */ g(int i7) {
        this.f35539b = i7;
    }

    public static void J(boolean[] zArr, int i7, int[] iArr) {
        int length = iArr.length;
        int i9 = 0;
        while (i9 < length) {
            int i10 = i7 + 1;
            zArr[i7] = iArr[i9] != 0;
            i9++;
            i7 = i10;
        }
    }

    public static int K(int i7, String str) {
        int iIndexOf = 0;
        int i9 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i9;
            i9++;
            if (i9 > i7) {
                i9 = 1;
            }
        }
        return iIndexOf % 47;
    }

    public static int L(int i7, String str) {
        int length = str.length();
        int i9 = 1;
        if (i7 >= length) {
            return 1;
        }
        char cCharAt = str.charAt(i7);
        if (cCharAt == 241) {
            return 4;
        }
        if (cCharAt >= '0' && cCharAt <= '9') {
            int i10 = i7 + 1;
            i9 = 2;
            if (i10 >= length) {
                return 2;
            }
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                return 3;
            }
        }
        return i9;
    }

    public static void M(int i7, int[] iArr) {
        for (int i9 = 0; i9 < 9; i9++) {
            int i10 = 1;
            if (((1 << (8 - i9)) & i7) != 0) {
                i10 = 2;
            }
            iArr[i9] = i10;
        }
    }

    public static void N(int i7, int[] iArr) {
        for (int i9 = 0; i9 < 9; i9++) {
            int i10 = 1;
            if (((1 << (8 - i9)) & i7) == 0) {
                i10 = 0;
            }
            iArr[i9] = i10;
        }
    }

    @Override // com.bumptech.glide.e, h7.d
    public final C3783b i(String str, int i7, EnumMap enumMap) {
        switch (this.f35539b) {
            case 0:
                if (i7 == 9) {
                    return super.i(str, i7, enumMap);
                }
                throw new IllegalArgumentException("Can only encode ITF, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
            case 1:
                if (i7 == 5) {
                    return super.i(str, i7, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
            case 2:
                if (i7 == 3) {
                    return super.i(str, i7, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
            default:
                if (i7 == 4) {
                    return super.i(str, i7, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0184  */
    @Override // com.bumptech.glide.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean[] l(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.g.l(java.lang.String):boolean[]");
    }
}
