package k1;

import A0.A;
import A0.t;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f33702h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f33703i = {0, 119, -120, -1};
    public static final byte[] j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f33704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f33705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Canvas f33706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f33707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f33708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f33709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f33710g;

    public i(int i7, int i9) {
        Paint paint = new Paint();
        this.f33704a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f33705b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f33706c = new Canvas();
        this.f33707d = new c(719, 575, 0, 719, 0, 575);
        this.f33708e = new b(0, new int[]{0, -1, -16777216, -8421505}, b(), c());
        this.f33709f = new h(i7, i9);
    }

    public static byte[] a(int i7, int i9, t tVar) {
        byte[] bArr = new byte[i7];
        for (int i10 = 0; i10 < i7; i10++) {
            bArr[i10] = (byte) tVar.h(i9);
        }
        return bArr;
    }

    public static int[] b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i7 = 1; i7 < 16; i7++) {
            if (i7 < 8) {
                iArr[i7] = d(255, (i7 & 1) != 0 ? 255 : 0, (i7 & 2) != 0 ? 255 : 0, (i7 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i7] = d(255, (i7 & 1) != 0 ? 127 : 0, (i7 & 2) != 0 ? 127 : 0, (i7 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i7 = 0; i7 < 256; i7++) {
            if (i7 < 8) {
                iArr[i7] = d(63, (i7 & 1) != 0 ? 255 : 0, (i7 & 2) != 0 ? 255 : 0, (i7 & 4) == 0 ? 0 : 255);
            } else {
                int i9 = i7 & 136;
                if (i9 == 0) {
                    iArr[i7] = d(255, ((i7 & 1) != 0 ? 85 : 0) + ((i7 & 16) != 0 ? 170 : 0), ((i7 & 2) != 0 ? 85 : 0) + ((i7 & 32) != 0 ? 170 : 0), ((i7 & 4) == 0 ? 0 : 85) + ((i7 & 64) == 0 ? 0 : 170));
                } else if (i9 == 8) {
                    iArr[i7] = d(127, ((i7 & 1) != 0 ? 85 : 0) + ((i7 & 16) != 0 ? 170 : 0), ((i7 & 2) != 0 ? 85 : 0) + ((i7 & 32) != 0 ? 170 : 0), ((i7 & 4) == 0 ? 0 : 85) + ((i7 & 64) == 0 ? 0 : 170));
                } else if (i9 == 128) {
                    iArr[i7] = d(255, ((i7 & 1) != 0 ? 43 : 0) + 127 + ((i7 & 16) != 0 ? 85 : 0), ((i7 & 2) != 0 ? 43 : 0) + 127 + ((i7 & 32) != 0 ? 85 : 0), ((i7 & 4) == 0 ? 0 : 43) + 127 + ((i7 & 64) == 0 ? 0 : 85));
                } else if (i9 == 136) {
                    iArr[i7] = d(255, ((i7 & 1) != 0 ? 43 : 0) + ((i7 & 16) != 0 ? 85 : 0), ((i7 & 2) != 0 ? 43 : 0) + ((i7 & 32) != 0 ? 85 : 0), ((i7 & 4) == 0 ? 0 : 43) + ((i7 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int d(int i7, int i9, int i10, int i11) {
        return (i7 << 24) | (i9 << 16) | (i10 << 8) | i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0224 A[LOOP:3: B:89:0x0172->B:118:0x0224, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x021f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(byte[] r23, int[] r24, int r25, int r26, int r27, android.graphics.Paint r28, android.graphics.Canvas r29) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.i.e(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static b f(t tVar, int i7) {
        int iH;
        int i9;
        int iH2;
        int iH3;
        int iH4;
        int i10 = 8;
        int iH5 = tVar.h(8);
        tVar.q(8);
        int i11 = 2;
        int i12 = i7 - 2;
        int i13 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] iArrB = b();
        int[] iArrC = c();
        while (i12 > 0) {
            int iH6 = tVar.h(i10);
            int iH7 = tVar.h(i10);
            int[] iArr2 = (iH7 & 128) != 0 ? iArr : (iH7 & 64) != 0 ? iArrB : iArrC;
            if ((iH7 & 1) != 0) {
                iH3 = tVar.h(i10);
                iH4 = tVar.h(i10);
                iH = tVar.h(i10);
                iH2 = tVar.h(i10);
                i9 = i12 - 6;
            } else {
                int iH8 = tVar.h(6) << i11;
                int iH9 = tVar.h(4) << 4;
                iH = tVar.h(4) << 4;
                i9 = i12 - 4;
                iH2 = tVar.h(i11) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH4 = i13;
                iH = iH4;
                iH2 = 255;
            }
            double d9 = iH3;
            double d10 = iH4 - 128;
            double d11 = iH - 128;
            iArr2[iH6] = d((byte) (255 - (iH2 & 255)), A.j((int) ((1.402d * d10) + d9), 0, 255), A.j((int) ((d9 - (0.34414d * d11)) - (d10 * 0.71414d)), 0, 255), A.j((int) ((d11 * 1.772d) + d9), 0, 255));
            i12 = i9;
            i13 = 0;
            iH5 = iH5;
            iArrC = iArrC;
            i10 = 8;
            i11 = 2;
        }
        return new b(iH5, iArr, iArrB, iArrC);
    }

    public static d g(t tVar) {
        byte[] bArr;
        int iH = tVar.h(16);
        tVar.q(4);
        int iH2 = tVar.h(2);
        boolean zG = tVar.g();
        tVar.q(1);
        byte[] bArr2 = A.f12f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = tVar.h(16);
                int iH4 = tVar.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    tVar.j(iH3, bArr2);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    tVar.j(iH4, bArr);
                }
            }
            return new d(iH, zG, bArr2, bArr);
        }
        tVar.q(tVar.h(8) * 16);
        bArr = bArr2;
        return new d(iH, zG, bArr2, bArr);
    }
}
