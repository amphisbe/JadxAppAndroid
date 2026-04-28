package j2;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f33380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33382c;

    public d(Drawable drawable, boolean z3, int i7) {
        this.f33380a = drawable;
        this.f33381b = z3;
        this.f33382c = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f33380a, dVar.f33380a) && this.f33381b == dVar.f33381b && this.f33382c == dVar.f33382c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC4428f.d(this.f33382c) + com.mbridge.msdk.video.bt.component.e.b(this.f33380a.hashCode() * 31, 31, this.f33381b);
    }
}
