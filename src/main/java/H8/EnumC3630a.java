package h8;

import com.ss.texturerender.effect.AbsEffect;

/* JADX INFO: renamed from: h8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC3630a {
    UNKNOWN(10000, "Unknown."),
    INVALID_REQUEST(10001, "Invalid Ad request."),
    NO_FILL(10002, "Ad request successful, but no ad returned due to lack of ad inventory."),
    NETWORK_ERROR(10003, "A network error occurred."),
    INTERNAL_ERROR(10004, "There was an internal error."),
    REQUEST_TIMES_ERROR(10005, "don't request multiple times, please create a new loader"),
    FEATURE_INIT_ERROR(10006, "Please initialize SDK."),
    FEATURE_DISABLE(10007, "Function not available."),
    /* JADX INFO: Fake field, exist only in values array */
    OPERATION_ERROR(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X, "Operation error"),
    BID_FLOOR_ERROR(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_Y, "BidFloor error");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f32820b;

    EnumC3630a(int i7, String str) {
        this.f32819a = i7;
        this.f32820b = str;
    }
}
