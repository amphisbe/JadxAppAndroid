package L0;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Random f5133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f5135c;

    public V() {
        this(new Random());
    }

    public final V a(int i7) {
        Random random;
        int[] iArr;
        int[] iArr2 = new int[i7];
        int[] iArr3 = new int[i7];
        int i9 = 0;
        while (true) {
            random = this.f5133a;
            iArr = this.f5134b;
            if (i9 >= i7) {
                break;
            }
            iArr2[i9] = random.nextInt(iArr.length + 1);
            int i10 = i9 + 1;
            int iNextInt = random.nextInt(i10);
            iArr3[i9] = iArr3[iNextInt];
            iArr3[iNextInt] = i9;
            i9 = i10;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[iArr.length + i7];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < iArr.length + i7; i13++) {
            if (i11 >= i7 || i12 != iArr2[i11]) {
                int i14 = i12 + 1;
                int i15 = iArr[i12];
                iArr4[i13] = i15;
                if (i15 >= 0) {
                    iArr4[i13] = i15 + i7;
                }
                i12 = i14;
            } else {
                iArr4[i13] = iArr3[i11];
                i11++;
            }
        }
        return new V(iArr4, new Random(random.nextLong()));
    }

    public V(int[] iArr, Random random) {
        this.f5134b = iArr;
        this.f5133a = random;
        this.f5135c = new int[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            this.f5135c[iArr[i7]] = i7;
        }
    }

    public V(Random random) {
        this(new int[0], random);
    }
}
