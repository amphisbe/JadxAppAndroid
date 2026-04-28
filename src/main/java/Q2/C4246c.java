package q2;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4246c implements InterfaceC4250g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36169a;

    public C4246c(Context context) {
        this.f36169a = context;
    }

    @Override // q2.InterfaceC4250g
    public final Object a(f2.h hVar) {
        DisplayMetrics displayMetrics = this.f36169a.getResources().getDisplayMetrics();
        C4244a c4244a = new C4244a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new C4249f(c4244a, c4244a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4246c) {
            if (Intrinsics.areEqual(this.f36169a, ((C4246c) obj).f36169a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36169a.hashCode();
    }
}
