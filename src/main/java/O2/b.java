package O2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable implements e, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L1.e f6064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6067d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6069f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f6072i;
    public Rect j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6068e = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6070g = -1;

    public b(L1.e eVar) {
        X2.g.c(eVar, "Argument must not be null");
        this.f6064a = eVar;
    }

    public final void a() {
        X2.g.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f6067d);
        g gVar = (g) this.f6064a.f5245b;
        if (gVar.f6083a.f126l.f106c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f6065b) {
            return;
        }
        this.f6065b = true;
        if (gVar.j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        ArrayList arrayList = gVar.f6085c;
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !gVar.f6088f) {
            gVar.f6088f = true;
            gVar.j = false;
            gVar.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f6067d) {
            return;
        }
        if (this.f6071h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.j == null) {
                this.j = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.j);
            this.f6071h = false;
        }
        g gVar = (g) this.f6064a.f5245b;
        d dVar = gVar.f6091i;
        Bitmap bitmap = dVar != null ? dVar.f6080g : gVar.f6092l;
        if (this.j == null) {
            this.j = new Rect();
        }
        Rect rect = this.j;
        if (this.f6072i == null) {
            this.f6072i = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f6072i);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f6064a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((g) this.f6064a.f5245b).f6096p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((g) this.f6064a.f5245b).f6095o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f6065b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f6071h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        if (this.f6072i == null) {
            this.f6072i = new Paint(2);
        }
        this.f6072i.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f6072i == null) {
            this.f6072i = new Paint(2);
        }
        this.f6072i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z7) {
        X2.g.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f6067d);
        this.f6068e = z3;
        if (!z3) {
            this.f6065b = false;
            g gVar = (g) this.f6064a.f5245b;
            ArrayList arrayList = gVar.f6085c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                gVar.f6088f = false;
            }
        } else if (this.f6066c) {
            a();
        }
        return super.setVisible(z3, z7);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f6066c = true;
        this.f6069f = 0;
        if (this.f6068e) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f6066c = false;
        this.f6065b = false;
        g gVar = (g) this.f6064a.f5245b;
        ArrayList arrayList = gVar.f6085c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            gVar.f6088f = false;
        }
    }
}
