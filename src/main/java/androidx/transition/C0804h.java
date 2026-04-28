package androidx.transition;

import android.graphics.Rect;

/* JADX INFO: renamed from: androidx.transition.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0804h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rect f10294b;

    public /* synthetic */ C0804h(int i7, Rect rect) {
        this.f10293a = i7;
        this.f10294b = rect;
    }

    @Override // androidx.transition.r
    public final Rect a() {
        switch (this.f10293a) {
            case 0:
                return this.f10294b;
            default:
                Rect rect = this.f10294b;
                if (rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
