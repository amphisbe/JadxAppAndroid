package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.formal.shortsky.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static P0 f34627g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f34629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f34630b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f34631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ba.d f34633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f34626f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O0 f34628h = new O0(6);

    public static synchronized P0 b() {
        try {
            if (f34627g == null) {
                f34627g = new P0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34627g;
    }

    public static synchronized PorterDuffColorFilter e(int i7, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        O0 o02 = f34628h;
        o02.getClass();
        int i9 = (31 + i7) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) o02.get(Integer.valueOf(mode.hashCode() + i9));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i7, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i7) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.f34631c == null) {
            this.f34631c = new TypedValue();
        }
        TypedValue typedValue = this.f34631c;
        context.getResources().getValue(i7, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            r.i iVar = (r.i) this.f34630b.get(context);
            drawableNewDrawable = null;
            if (iVar != null && (weakReference = (WeakReference) iVar.c(null, j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    iVar.f(j);
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableW = null;
        if (this.f34633e != null) {
            if (i7 == R.drawable.abc_cab_background_top_material) {
                layerDrawableW = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131165251)});
            } else if (i7 == R.drawable.abc_ratingbar_material) {
                layerDrawableW = Ba.d.w(this, context, R.dimen.abc_star_big);
            } else if (i7 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableW = Ba.d.w(this, context, R.dimen.abc_star_medium);
            } else if (i7 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableW = Ba.d.w(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableW != null) {
            layerDrawableW.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawableW.getConstantState();
                    if (constantState2 != null) {
                        r.i iVar2 = (r.i) this.f34630b.get(context);
                        if (iVar2 == null) {
                            iVar2 = new r.i();
                            this.f34630b.put(context, iVar2);
                        }
                        iVar2.e(j, new WeakReference(constantState2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return layerDrawableW;
    }

    public final synchronized Drawable c(Context context, int i7) {
        return d(context, i7, false);
    }

    public final synchronized Drawable d(Context context, int i7, boolean z3) {
        Drawable drawableA;
        try {
            if (!this.f34632d) {
                this.f34632d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof L1.o) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.f34632d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i7);
            if (drawableA == null) {
                drawableA = C.h.getDrawable(context, i7);
            }
            if (drawableA != null) {
                drawableA = g(context, i7, z3, drawableA);
            }
            if (drawableA != null) {
                AbstractC3985q0.a(drawableA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i7) {
        ColorStateList colorStateList;
        r.l lVar;
        WeakHashMap weakHashMap = this.f34629a;
        ColorStateList colorStateListZ = null;
        colorStateList = (weakHashMap == null || (lVar = (r.l) weakHashMap.get(context)) == null) ? null : (ColorStateList) lVar.b(i7, null);
        if (colorStateList == null) {
            Ba.d dVar = this.f34633e;
            if (dVar != null) {
                colorStateListZ = dVar.z(context, i7);
            }
            if (colorStateListZ != null) {
                if (this.f34629a == null) {
                    this.f34629a = new WeakHashMap();
                }
                r.l lVar2 = (r.l) this.f34629a.get(context);
                if (lVar2 == null) {
                    lVar2 = new r.l();
                    this.f34629a.put(context, lVar2);
                }
                lVar2.a(i7, colorStateListZ);
            }
            colorStateList = colorStateListZ;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable g(android.content.Context r10, int r11, boolean r12, android.graphics.drawable.Drawable r13) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.P0.g(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
