package com.mbridge.msdk.foundation.tools;

import android.graphics.Bitmap;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes3.dex */
public class z {
    public static Bitmap a(Bitmap bitmap, int i7, boolean z3) {
        int[] iArr;
        int i9 = i7;
        Bitmap bitmapCopy = z3 ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i9 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i10 = width * height;
        int[] iArr2 = new int[i10];
        bitmapCopy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i11 = width - 1;
        int i12 = height - 1;
        int i13 = i9 + i9;
        int i14 = i13 + 1;
        int[] iArr3 = new int[i10];
        int[] iArr4 = new int[i10];
        int[] iArr5 = new int[i10];
        int[] iArr6 = new int[Math.max(width, height)];
        int i15 = (i13 + 2) >> 1;
        int i16 = i15 * i15;
        int i17 = i16 * 256;
        int[] iArr7 = new int[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            iArr7[i18] = i18 / i16;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i14, 3);
        int i19 = i9 + 1;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        while (i20 < height) {
            Bitmap bitmap2 = bitmapCopy;
            int i23 = height;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            int i30 = 0;
            int i31 = 0;
            int i32 = -i9;
            int i33 = 0;
            while (i32 <= i9) {
                int i34 = i12;
                int[] iArr9 = iArr6;
                int i35 = iArr2[Math.min(i11, Math.max(i32, 0)) + i21];
                int[] iArr10 = iArr8[i32 + i9];
                iArr10[0] = (i35 & 16711680) >> 16;
                iArr10[1] = (i35 & 65280) >> 8;
                iArr10[2] = i35 & 255;
                int iAbs = i19 - Math.abs(i32);
                int i36 = iArr10[0];
                i25 = (i36 * iAbs) + i25;
                int i37 = iArr10[1];
                i24 = (i37 * iAbs) + i24;
                int i38 = iArr10[2];
                i33 += iAbs * i38;
                if (i32 > 0) {
                    i29 += i36;
                    i30 += i37;
                    i31 += i38;
                } else {
                    i28 += i36;
                    i27 += i37;
                    i26 += i38;
                }
                i32++;
                i12 = i34;
                iArr6 = iArr9;
            }
            int i39 = i12;
            int[] iArr11 = iArr6;
            int i40 = i9;
            int i41 = i33;
            int i42 = 0;
            while (i42 < width) {
                iArr3[i21] = iArr7[i25];
                iArr4[i21] = iArr7[i24];
                iArr5[i21] = iArr7[i41];
                int i43 = i25 - i28;
                int i44 = i24 - i27;
                int i45 = i41 - i26;
                int[] iArr12 = iArr8[((i40 - i9) + i14) % i14];
                int i46 = i28 - iArr12[0];
                int i47 = i27 - iArr12[1];
                int i48 = i26 - iArr12[2];
                if (i20 == 0) {
                    iArr = iArr7;
                    iArr11[i42] = Math.min(i42 + i9 + 1, i11);
                } else {
                    iArr = iArr7;
                }
                int i49 = iArr2[i22 + iArr11[i42]];
                int i50 = (i49 & 16711680) >> 16;
                iArr12[0] = i50;
                int i51 = (i49 & 65280) >> 8;
                iArr12[1] = i51;
                int i52 = i49 & 255;
                iArr12[2] = i52;
                int i53 = i29 + i50;
                int i54 = i30 + i51;
                int i55 = i31 + i52;
                i25 = i43 + i53;
                i24 = i44 + i54;
                i41 = i45 + i55;
                i40 = (i40 + 1) % i14;
                int[] iArr13 = iArr8[i40 % i14];
                int i56 = iArr13[0];
                i28 = i46 + i56;
                int i57 = iArr13[1];
                i27 = i47 + i57;
                int i58 = iArr13[2];
                i26 = i48 + i58;
                i29 = i53 - i56;
                i30 = i54 - i57;
                i31 = i55 - i58;
                i21++;
                i42++;
                iArr7 = iArr;
            }
            i22 += width;
            i20++;
            bitmapCopy = bitmap2;
            height = i23;
            i12 = i39;
            iArr6 = iArr11;
        }
        int[] iArr14 = iArr7;
        Bitmap bitmap3 = bitmapCopy;
        int i59 = i12;
        int[] iArr15 = iArr6;
        int i60 = height;
        int i61 = 0;
        while (i61 < width) {
            int i62 = -i9;
            int i63 = i14;
            int[] iArr16 = iArr2;
            int i64 = 0;
            int i65 = 0;
            int i66 = 0;
            int i67 = 0;
            int i68 = 0;
            int i69 = 0;
            int i70 = 0;
            int i71 = i62;
            int i72 = i62 * width;
            int i73 = 0;
            int i74 = 0;
            while (i71 <= i9) {
                int i75 = width;
                int iMax = Math.max(0, i72) + i61;
                int[] iArr17 = iArr8[i71 + i9];
                iArr17[0] = iArr3[iMax];
                iArr17[1] = iArr4[iMax];
                iArr17[2] = iArr5[iMax];
                int iAbs2 = i19 - Math.abs(i71);
                i64 = (iArr3[iMax] * iAbs2) + i64;
                i74 = (iArr4[iMax] * iAbs2) + i74;
                i73 = (iArr5[iMax] * iAbs2) + i73;
                if (i71 > 0) {
                    i68 += iArr17[0];
                    i69 += iArr17[1];
                    i70 += iArr17[2];
                } else {
                    i67 += iArr17[0];
                    i66 += iArr17[1];
                    i65 += iArr17[2];
                }
                int i76 = i59;
                if (i71 < i76) {
                    i72 += i75;
                }
                i71++;
                i59 = i76;
                width = i75;
            }
            int i77 = width;
            int i78 = i59;
            int i79 = i9;
            int i80 = i61;
            int i81 = i60;
            int i82 = 0;
            while (i82 < i81) {
                iArr16[i80] = (iArr16[i80] & (-16777216)) | (iArr14[i64] << 16) | (iArr14[i74] << 8) | iArr14[i73];
                int i83 = i64 - i67;
                int i84 = i74 - i66;
                int i85 = i73 - i65;
                int[] iArr18 = iArr8[((i79 - i9) + i63) % i63];
                int i86 = i67 - iArr18[0];
                int i87 = i66 - iArr18[1];
                int i88 = i65 - iArr18[2];
                if (i61 == 0) {
                    iArr15[i82] = Math.min(i82 + i19, i78) * i77;
                }
                int i89 = iArr15[i82] + i61;
                int i90 = iArr3[i89];
                iArr18[0] = i90;
                int i91 = iArr4[i89];
                iArr18[1] = i91;
                int i92 = iArr5[i89];
                iArr18[2] = i92;
                int i93 = i68 + i90;
                int i94 = i69 + i91;
                int i95 = i70 + i92;
                i64 = i83 + i93;
                i74 = i84 + i94;
                i73 = i85 + i95;
                i79 = (i79 + 1) % i63;
                int[] iArr19 = iArr8[i79];
                int i96 = iArr19[0];
                i67 = i86 + i96;
                int i97 = iArr19[1];
                i66 = i87 + i97;
                int i98 = iArr19[2];
                i65 = i88 + i98;
                i68 = i93 - i96;
                i69 = i94 - i97;
                i70 = i95 - i98;
                i80 += i77;
                i82++;
                i9 = i7;
            }
            i61++;
            i9 = i7;
            i59 = i78;
            i60 = i81;
            i14 = i63;
            iArr2 = iArr16;
            width = i77;
        }
        int i99 = width;
        bitmap3.setPixels(iArr2, 0, i99, 0, 0, i99, i60);
        return bitmap3;
    }

    public static Bitmap a(Bitmap bitmap, int i7) {
        if (i7 <= 0) {
            i7 = 10;
        }
        return a(Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / i7, bitmap.getHeight() / i7, false), 8, true);
    }
}
