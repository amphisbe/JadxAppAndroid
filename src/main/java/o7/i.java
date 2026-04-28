package o7;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35542c = {1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f35543d = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f35544e = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[][] f35545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f35546g;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f35545f = iArr;
        int[][] iArr2 = new int[20][];
        f35546g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i7 = 10; i7 < 20; i7++) {
            int[] iArr3 = f35545f[i7 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i9 = 0; i9 < iArr3.length; i9++) {
                iArr4[i9] = iArr3[(iArr3.length - i9) - 1];
            }
            f35546g[i7] = iArr4;
        }
    }

    public static boolean E0(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        int i7 = length - 1;
        return F0(str.subSequence(0, i7)) == Character.digit(str.charAt(i7), 10);
    }

    public static int F0(CharSequence charSequence) throws h7.b {
        int length = charSequence.length();
        int i7 = 0;
        for (int i9 = length - 1; i9 >= 0; i9 -= 2) {
            int iCharAt = charSequence.charAt(i9) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                h7.b bVar = h7.b.f32808c;
                if (h7.c.f32809a) {
                    throw new h7.b();
                }
                throw h7.b.f32808c;
            }
            i7 += iCharAt;
        }
        int i10 = i7 * 3;
        for (int i11 = length - 2; i11 >= 0; i11 -= 2) {
            int iCharAt2 = charSequence.charAt(i11) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                h7.b bVar2 = h7.b.f32808c;
                if (h7.c.f32809a) {
                    throw new h7.b();
                }
                throw h7.b.f32808c;
            }
            i10 += iCharAt2;
        }
        return (1000 - i10) % 10;
    }
}
