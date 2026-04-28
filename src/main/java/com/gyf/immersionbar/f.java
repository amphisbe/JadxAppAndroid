package com.gyf.immersionbar;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20718c;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GestureBean{isGesture=");
        sb2.append(this.f20716a);
        sb2.append(", checkNavigation=");
        sb2.append(this.f20717b);
        sb2.append(", type=");
        int i7 = this.f20718c;
        sb2.append(i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? "null" : "UNKNOWN" : "DOUBLE" : "GESTURES_THREE_STAGE" : "GESTURES" : "CLASSIC");
        sb2.append('}');
        return sb2.toString();
    }
}
