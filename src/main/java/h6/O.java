package h6;

import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32676c;

    public O(Object obj, Object obj2, Object obj3) {
        this.f32674a = obj;
        this.f32675b = obj2;
        this.f32676c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f32674a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f32675b);
        String strValueOf3 = String.valueOf(obj);
        String strValueOf4 = String.valueOf(this.f32676c);
        return new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.j(AbstractC4653o.b(strValueOf4.length() + strValueOf3.length() + strValueOf2.length() + strValueOf.length() + 39, "Multiple entries with same key: ", strValueOf, "=", strValueOf2), " and ", strValueOf3, "=", strValueOf4));
    }
}
