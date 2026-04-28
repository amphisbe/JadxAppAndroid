package u1;

import R5.l;
import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: u1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4483b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f37725f = new l(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f37726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f37727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f37728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC4485d[] f37729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f37730e = new float[3];

    public C4483b(int[] iArr, InterfaceC4485d[] interfaceC4485dArr) {
        C4482a c4482a;
        this.f37729d = interfaceC4485dArr;
        int[] iArr2 = new int[32768];
        this.f37727b = iArr2;
        int i7 = 0;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = iArr[i9];
            int iB = b(Color.blue(i10), 8, 5) | (b(Color.red(i10), 8, 5) << 10) | (b(Color.green(i10), 8, 5) << 5);
            iArr[i9] = iB;
            iArr2[iB] = iArr2[iB] + 1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 32768; i12++) {
            if (iArr2[i12] > 0) {
                int iRgb = Color.rgb(b((i12 >> 10) & 31, 5, 8), b((i12 >> 5) & 31, 5, 8), b(i12 & 31, 5, 8));
                ThreadLocal threadLocal = E.a.f2028a;
                int iRed = Color.red(iRgb);
                int iGreen = Color.green(iRgb);
                int iBlue = Color.blue(iRgb);
                float[] fArr = this.f37730e;
                E.a.a(iRed, iGreen, iBlue, fArr);
                InterfaceC4485d[] interfaceC4485dArr2 = this.f37729d;
                if (interfaceC4485dArr2 != null && interfaceC4485dArr2.length > 0) {
                    int length = interfaceC4485dArr2.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length) {
                            break;
                        }
                        if (!interfaceC4485dArr2[i13].a(iRgb, fArr)) {
                            iArr2[i12] = 0;
                            break;
                        }
                        i13++;
                    }
                }
            }
            if (iArr2[i12] > 0) {
                i11++;
            }
        }
        int[] iArr3 = new int[i11];
        this.f37726a = iArr3;
        int i14 = 0;
        for (int i15 = 0; i15 < 32768; i15++) {
            if (iArr2[i15] > 0) {
                iArr3[i14] = i15;
                i14++;
            }
        }
        if (i11 <= 16) {
            this.f37728c = new ArrayList();
            while (i7 < i11) {
                int i16 = iArr3[i7];
                this.f37728c.add(new C4486e(Color.rgb(b((i16 >> 10) & 31, 5, 8), b((i16 >> 5) & 31, 5, 8), b(i16 & 31, 5, 8)), iArr2[i16]));
                i7++;
            }
            return;
        }
        PriorityQueue<C4482a> priorityQueue = new PriorityQueue(16, f37725f);
        priorityQueue.offer(new C4482a(this, 0, this.f37726a.length - 1));
        for (int i17 = 16; priorityQueue.size() < i17 && (c4482a = (C4482a) priorityQueue.poll()) != null; i17 = 16) {
            int i18 = c4482a.f37717b;
            int iMin = c4482a.f37716a;
            if ((i18 + 1) - iMin <= 1) {
                break;
            }
            if ((i18 + 1) - iMin <= 1) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int i19 = c4482a.f37720e - c4482a.f37719d;
            int i20 = c4482a.f37722g - c4482a.f37721f;
            int i21 = c4482a.f37724i - c4482a.f37723h;
            int i22 = (i19 < i20 || i19 < i21) ? (i20 < i19 || i20 < i21) ? -1 : -2 : -3;
            C4483b c4483b = c4482a.j;
            int[] iArr4 = c4483b.f37726a;
            a(iArr4, i22, iMin, i18);
            Arrays.sort(iArr4, iMin, c4482a.f37717b + 1);
            a(iArr4, i22, iMin, c4482a.f37717b);
            int i23 = c4482a.f37718c / 2;
            int i24 = 0;
            int i25 = iMin;
            while (true) {
                int i26 = c4482a.f37717b;
                if (i25 <= i26) {
                    i24 += c4483b.f37727b[iArr4[i25]];
                    if (i24 >= i23) {
                        iMin = Math.min(i26 - 1, i25);
                        break;
                    }
                    i25++;
                }
            }
            C4482a c4482a2 = new C4482a(c4483b, iMin + 1, c4482a.f37717b);
            c4482a.f37717b = iMin;
            c4482a.a();
            priorityQueue.offer(c4482a2);
            priorityQueue.offer(c4482a);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (C4482a c4482a3 : priorityQueue) {
            C4483b c4483b2 = c4482a3.j;
            int[] iArr5 = c4483b2.f37726a;
            int i27 = i7;
            int i28 = i27;
            int i29 = i28;
            int i30 = i29;
            for (int i31 = c4482a3.f37716a; i31 <= c4482a3.f37717b; i31++) {
                int i32 = iArr5[i31];
                int i33 = c4483b2.f37727b[i32];
                i28 += i33;
                i27 = (((i32 >> 10) & 31) * i33) + i27;
                i29 = (((i32 >> 5) & 31) * i33) + i29;
                i30 += i33 * (i32 & 31);
            }
            float f5 = i28;
            C4486e c4486e = new C4486e(Color.rgb(b(Math.round(i27 / f5), 5, 8), b(Math.round(i29 / f5), 5, 8), b(Math.round(i30 / f5), 5, 8)), i28);
            float[] fArrB = c4486e.b();
            InterfaceC4485d[] interfaceC4485dArr3 = this.f37729d;
            if (interfaceC4485dArr3 == null || interfaceC4485dArr3.length <= 0) {
                arrayList.add(c4486e);
            } else {
                for (InterfaceC4485d interfaceC4485d : interfaceC4485dArr3) {
                    if (!interfaceC4485d.a(c4486e.f37734d, fArrB)) {
                        break;
                    }
                }
                arrayList.add(c4486e);
            }
            i7 = 0;
        }
        this.f37728c = arrayList;
    }

    public static void a(int[] iArr, int i7, int i9, int i10) {
        if (i7 == -2) {
            while (i9 <= i10) {
                int i11 = iArr[i9];
                iArr[i9] = (i11 & 31) | (((i11 >> 5) & 31) << 10) | (((i11 >> 10) & 31) << 5);
                i9++;
            }
            return;
        }
        if (i7 != -1) {
            return;
        }
        while (i9 <= i10) {
            int i12 = iArr[i9];
            iArr[i9] = ((i12 >> 10) & 31) | ((i12 & 31) << 10) | (((i12 >> 5) & 31) << 5);
            i9++;
        }
    }

    public static int b(int i7, int i9, int i10) {
        return (i10 > i9 ? i7 << (i10 - i9) : i7 >> (i9 - i10)) & ((1 << i10) - 1);
    }
}
