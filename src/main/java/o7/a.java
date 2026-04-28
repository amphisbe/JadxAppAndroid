package o7;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f35524c = "0123456789-$:/.+ABCD".toCharArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f35525d = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    public static boolean E0(char[] cArr, char c5) {
        for (char c8 : cArr) {
            if (c8 == c5) {
                return true;
            }
        }
        return false;
    }
}
