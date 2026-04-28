package p9;

import com.bytedance.applog.log.LogUtils;

/* JADX INFO: renamed from: p9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC4224a {
    GET("GET"),
    HEAD("HEAD"),
    POST("POST"),
    PUT("PUT"),
    PATCH("PATCH"),
    DELETE("DELETE"),
    OPTIONS("OPTIONS"),
    TRACE(LogUtils.EVENT_TYPE_TRACE);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36089a;

    EnumC4224a(String str) {
        this.f36089a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f36089a;
    }
}
