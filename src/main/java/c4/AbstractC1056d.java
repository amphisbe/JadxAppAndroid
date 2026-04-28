package c4;

import com.example.shortsky.model.AdType;

/* JADX INFO: renamed from: c4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC1056d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12080a;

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
        f12080a = iArr;
    }
}
