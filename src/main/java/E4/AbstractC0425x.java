package E4;

import com.example.shortsky.model.AdType;

/* JADX INFO: renamed from: E4.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0425x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2330a;

    static {
        int[] iArr = new int[AdType.values().length];
        try {
            iArr[AdType.DOUBLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AdType.INFO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f2330a = iArr;
    }
}
