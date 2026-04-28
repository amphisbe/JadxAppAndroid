package g4;

import com.ss.ttvideoengine.Resolution;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32263a;

    static {
        int[] iArr = new int[Resolution.values().length];
        try {
            iArr[Resolution.High.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Resolution.SuperHigh.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Resolution.ExtremelyHigh.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f32263a = iArr;
    }
}
