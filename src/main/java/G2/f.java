package g2;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f32173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32174b;

    public f(Drawable drawable, boolean z3) {
        this.f32173a = drawable;
        this.f32174b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Intrinsics.areEqual(this.f32173a, fVar.f32173a) && this.f32174b == fVar.f32174b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f32174b) + (this.f32173a.hashCode() * 31);
    }
}
