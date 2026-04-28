package B2;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final N6.e f472e = new N6.e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f476d;

    public g(String str, Object obj, f fVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f475c = str;
        this.f473a = obj;
        this.f474b = fVar;
    }

    public static g a(Object obj, String str) {
        return new g(str, obj, f472e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f475c.equals(((g) obj).f475c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f475c.hashCode();
    }

    public final String toString() {
        return com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("Option{key='"), this.f475c, "'}");
    }
}
