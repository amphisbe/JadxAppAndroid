package F8;

import K8.h;
import L8.d;
import V6.c;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends P8.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f3012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f3013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f3014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f3015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f3016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public E8.b f3017i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3022p;

    @Override // P8.a, L8.a
    public final void b(h hVar, int i7, int i9) {
        g(hVar, i7, i9);
    }

    @Override // P8.a, L8.a
    public final void c(c cVar, int i7, int i9) {
        this.f3015g = cVar;
        cVar.E(this, this.f3018l);
    }

    @Override // P8.a, L8.a
    public final void g(d dVar, int i7, int i9) {
        ImageView imageView = this.f3014f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f3014f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    public final void j(int i7) {
        this.j = true;
        this.f3012d.setTextColor(i7);
        a aVar = this.f3016h;
        if (aVar != null) {
            ((Paint) aVar.f2369b).setColor(i7);
            this.f3013e.invalidateDrawable(this.f3016h);
        }
        E8.b bVar = this.f3017i;
        if (bVar != null) {
            ((Paint) bVar.f2369b).setColor(i7);
            this.f3014f.invalidateDrawable(this.f3017i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f3013e;
        ImageView imageView2 = this.f3014f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f3014f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        if (this.f3022p == 0) {
            this.f3020n = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f3021o = paddingBottom;
            if (this.f3020n == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iC = this.f3020n;
                if (iC == 0) {
                    iC = Q8.b.c(20.0f);
                }
                this.f3020n = iC;
                int iC2 = this.f3021o;
                if (iC2 == 0) {
                    iC2 = Q8.b.c(20.0f);
                }
                this.f3021o = iC2;
                setPadding(paddingLeft, this.f3020n, paddingRight, iC2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i9) == 1073741824) {
            int size = View.MeasureSpec.getSize(i9);
            int i10 = this.f3022p;
            if (size < i10) {
                int i11 = (size - i10) / 2;
                setPadding(getPaddingLeft(), i11, getPaddingRight(), i11);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f3020n, getPaddingRight(), this.f3021o);
        }
        super.onMeasure(i7, i9);
        if (this.f3022p == 0) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                int measuredHeight = getChildAt(i12).getMeasuredHeight();
                if (this.f3022p < measuredHeight) {
                    this.f3022p = measuredHeight;
                }
            }
        }
    }

    @Override // P8.a, L8.a
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.k) {
                int i7 = iArr[0];
                this.k = true;
                this.f3018l = i7;
                c cVar = this.f3015g;
                if (cVar != null) {
                    cVar.E(this, i7);
                }
                this.k = false;
            }
            if (this.j) {
                return;
            }
            if (iArr.length > 1) {
                j(iArr[1]);
            }
            this.j = false;
        }
    }
}
