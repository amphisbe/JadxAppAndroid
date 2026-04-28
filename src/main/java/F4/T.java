package f4;

import com.example.shortsky.model.PlayingAdModel;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31853a;

    static {
        int[] iArr = new int[PlayingAdModel.Type.values().length];
        try {
            iArr[PlayingAdModel.Type.NUM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PlayingAdModel.Type.TIME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f31853a = iArr;
    }
}
