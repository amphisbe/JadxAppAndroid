package D3;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1420b;

    public g(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f1419a = view;
        this.f1420b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f1419a, gVar.f1419a) && Intrinsics.areEqual(this.f1420b, gVar.f1420b);
    }

    public final int hashCode() {
        int iHashCode = this.f1419a.hashCode() * 31;
        Object obj = this.f1420b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "StatusInfo(view=" + this.f1419a + ", tag=" + this.f1420b + ')';
    }
}
