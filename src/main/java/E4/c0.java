package E4;

import com.bytedance.sdk.shortplay.api.PSSDK;
import com.example.shortsky.model.VideoType;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2237a;

    static {
        int[] iArr = new int[PSSDK.ServiceAvailableResult.values().length];
        try {
            iArr[PSSDK.ServiceAvailableResult.SUPPORT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PSSDK.ServiceAvailableResult.NETWORK_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[VideoType.values().length];
        try {
            iArr2[VideoType.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[VideoType.HOT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[VideoType.NEW.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[VideoType.CATEGORY.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[VideoType.SEARCH.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        f2237a = iArr2;
    }
}
