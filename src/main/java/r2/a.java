package r2;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements DefaultLifecycleObserver, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f36874b;

    public a(ImageView imageView) {
        this.f36874b = imageView;
    }

    public final void a() {
        Object drawable = this.f36874b.getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.f36873a) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    @Override // r2.b
    public final void b(Drawable drawable) {
        f(drawable);
    }

    @Override // r2.b
    public final void c(Drawable drawable) {
        f(drawable);
    }

    @Override // r2.b
    public final void e(Drawable drawable) {
        f(drawable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            if (Intrinsics.areEqual(this.f36874b, ((a) obj).f36874b)) {
                return true;
            }
        }
        return false;
    }

    public final void f(Drawable drawable) {
        ImageView imageView = this.f36874b;
        Object drawable2 = imageView.getDrawable();
        Animatable animatable = drawable2 instanceof Animatable ? (Animatable) drawable2 : null;
        if (animatable != null) {
            animatable.stop();
        }
        imageView.setImageDrawable(drawable);
        a();
    }

    public final int hashCode() {
        return this.f36874b.hashCode();
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        this.f36873a = true;
        a();
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        this.f36873a = false;
        a();
    }
}
