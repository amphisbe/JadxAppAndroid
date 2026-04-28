package K;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f4586e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f4590d;

    static {
        for (int i7 = 0; i7 < 1792; i7++) {
            f4586e[i7] = Character.getDirectionality(i7);
        }
    }

    public a(CharSequence charSequence) {
        this.f4587a = charSequence;
        this.f4588b = charSequence.length();
    }

    public final byte a() {
        int i7 = this.f4589c - 1;
        CharSequence charSequence = this.f4587a;
        char cCharAt = charSequence.charAt(i7);
        this.f4590d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f4589c);
            this.f4589c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f4589c--;
        char c5 = this.f4590d;
        return c5 < 1792 ? f4586e[c5] : Character.getDirectionality(c5);
    }
}
