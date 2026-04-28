package o7;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f35526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f35527c = {'T', 'N', '*', 'E'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f35528d = {'/', ':', '+', '.'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char f35529e;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f35526b = cArr;
        f35529e = cArr[0];
    }

    @Override // com.bumptech.glide.e
    public final boolean[] l(String str) {
        int i7;
        int length = str.length();
        char c5 = f35529e;
        if (length < 2) {
            str = c5 + str + c5;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f35526b;
            boolean zE0 = a.E0(cArr, upperCase);
            boolean zE02 = a.E0(cArr, upperCase2);
            char[] cArr2 = f35527c;
            boolean zE03 = a.E0(cArr2, upperCase);
            boolean zE04 = a.E0(cArr2, upperCase2);
            if (zE0) {
                if (!zE02) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!zE03) {
                if (zE02 || zE04) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
                str = c5 + str + c5;
            } else if (!zE04) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
        }
        int i9 = 20;
        for (int i10 = 1; i10 < str.length() - 1; i10++) {
            if (Character.isDigit(str.charAt(i10)) || str.charAt(i10) == '-' || str.charAt(i10) == '$') {
                i9 += 9;
            } else {
                if (!a.E0(f35528d, str.charAt(i10))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i10) + '\'');
                }
                i9 += 10;
            }
        }
        boolean[] zArr = new boolean[(str.length() - 1) + i9];
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i12));
            if (i12 == 0 || i12 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i13 = 0;
            while (true) {
                char[] cArr3 = a.f35524c;
                if (i13 >= cArr3.length) {
                    i7 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i13]) {
                    i7 = a.f35525d[i13];
                    break;
                }
                i13++;
            }
            int i14 = 0;
            int i15 = 0;
            boolean z3 = true;
            while (i14 < 7) {
                zArr[i11] = z3;
                i11++;
                if (((i7 >> (6 - i14)) & 1) == 0 || i15 == 1) {
                    z3 = !z3;
                    i14++;
                    i15 = 0;
                } else {
                    i15++;
                }
            }
            if (i12 < str.length() - 1) {
                zArr[i11] = false;
                i11++;
            }
        }
        return zArr;
    }
}
