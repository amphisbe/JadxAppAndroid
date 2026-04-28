package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: renamed from: n.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3990t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f34818b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C3990t f34819c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P0 f34820a;

    public static synchronized C3990t a() {
        try {
            if (f34819c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34819c;
    }

    public static synchronized PorterDuffColorFilter c(int i7, PorterDuff.Mode mode) {
        return P0.e(i7, mode);
    }

    public static synchronized void d() {
        if (f34819c == null) {
            C3990t c3990t = new C3990t();
            f34819c = c3990t;
            c3990t.f34820a = P0.b();
            P0 p02 = f34819c.f34820a;
            Ba.d dVar = new Ba.d();
            synchronized (p02) {
                p02.f34633e = dVar;
            }
        }
    }

    public static void e(Drawable drawable, I.e eVar, int[] iArr) {
        PorterDuff.Mode mode = P0.f34626f;
        int[] state = drawable.getState();
        int[] iArr2 = AbstractC3985q0.f34798a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z3 = eVar.f3870b;
        if (!z3 && !eVar.f3869a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z3 ? (ColorStateList) eVar.f3871c : null;
        PorterDuff.Mode mode2 = eVar.f3869a ? (PorterDuff.Mode) eVar.f3872d : P0.f34626f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = P0.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(Context context, int i7) {
        return this.f34820a.c(context, i7);
    }
}
