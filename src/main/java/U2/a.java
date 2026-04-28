package U2;

import T2.f;
import X2.g;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.formal.shortsky.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f7753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f7754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Animatable f7755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7756d;

    public a(ImageView imageView, int i7) {
        this.f7756d = i7;
        g.c(imageView, "Argument must not be null");
        this.f7753a = imageView;
        this.f7754b = new e(imageView);
    }

    @Override // U2.c
    public final void a(Object obj) {
        i(obj);
        if (!(obj instanceof Animatable)) {
            this.f7755c = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f7755c = animatable;
        animatable.start();
    }

    @Override // U2.c
    public final void b(Drawable drawable) {
        i(null);
        this.f7755c = null;
        this.f7753a.setImageDrawable(drawable);
    }

    @Override // U2.c
    public final T2.c c() {
        Object tag = this.f7753a.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof T2.c) {
            return (T2.c) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // U2.c
    public final void d(Drawable drawable) {
        e eVar = this.f7754b;
        ViewTreeObserver viewTreeObserver = eVar.f7760a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(eVar.f7762c);
        }
        eVar.f7762c = null;
        eVar.f7761b.clear();
        Animatable animatable = this.f7755c;
        if (animatable != null) {
            animatable.stop();
        }
        i(null);
        this.f7755c = null;
        this.f7753a.setImageDrawable(drawable);
    }

    @Override // U2.c
    public final void e(T2.c cVar) {
        this.f7753a.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    @Override // U2.c
    public final void f(f fVar) throws Throwable {
        e eVar = this.f7754b;
        ImageView imageView = eVar.f7760a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iA = eVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        ImageView imageView2 = eVar.f7760a;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iA2 = eVar.a(imageView2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            fVar.l(iA, iA2);
            return;
        }
        ArrayList arrayList = eVar.f7761b;
        if (!arrayList.contains(fVar)) {
            arrayList.add(fVar);
        }
        if (eVar.f7762c == null) {
            ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
            d dVar = new d(eVar);
            eVar.f7762c = dVar;
            viewTreeObserver.addOnPreDrawListener(dVar);
        }
    }

    @Override // U2.c
    public final void g(Drawable drawable) {
        i(null);
        this.f7755c = null;
        this.f7753a.setImageDrawable(drawable);
    }

    @Override // U2.c
    public final void h(f fVar) {
        this.f7754b.f7761b.remove(fVar);
    }

    public final void i(Object obj) {
        switch (this.f7756d) {
            case 0:
                this.f7753a.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f7753a.setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // Q2.g
    public final void onDestroy() {
    }

    @Override // Q2.g
    public final void onStart() {
        Animatable animatable = this.f7755c;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // Q2.g
    public final void onStop() {
        Animatable animatable = this.f7755c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final String toString() {
        return "Target for: " + this.f7753a;
    }
}
