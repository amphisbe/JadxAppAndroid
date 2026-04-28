package U5;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends Drawable implements Animatable {
    public static final g k = new g("growFraction", 2, Float.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f7824b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f7826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f7827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f7828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7830h;
    public int j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f7831i = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f7825c = new a();

    public m(Context context, i iVar) {
        this.f7823a = context;
        this.f7824b = iVar;
        setAlpha(255);
    }

    public final float b() {
        i iVar = this.f7824b;
        if (iVar.f7810e == 0 && iVar.f7811f == 0) {
            return 1.0f;
        }
        return this.f7830h;
    }

    public final boolean c(boolean z3, boolean z7, boolean z10) {
        a aVar = this.f7825c;
        ContentResolver contentResolver = this.f7823a.getContentResolver();
        aVar.getClass();
        return d(z3, z7, z10 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    public boolean d(boolean z3, boolean z7, boolean z10) {
        int i7 = 1;
        int i9 = 0;
        ObjectAnimator objectAnimator = this.f7826d;
        g gVar = k;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, gVar, 0.0f, 1.0f);
            this.f7826d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f7826d.setInterpolator(D5.a.f1466b);
            ObjectAnimator objectAnimator2 = this.f7826d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f7826d = objectAnimator2;
            objectAnimator2.addListener(new l(this, i9));
        }
        if (this.f7827e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, gVar, 1.0f, 0.0f);
            this.f7827e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f7827e.setInterpolator(D5.a.f1466b);
            ObjectAnimator objectAnimator3 = this.f7827e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f7827e = objectAnimator3;
            objectAnimator3.addListener(new l(this, i7));
        }
        if (!isVisible() && !z3) {
            return false;
        }
        ObjectAnimator objectAnimator4 = z3 ? this.f7826d : this.f7827e;
        ObjectAnimator objectAnimator5 = z3 ? this.f7827e : this.f7826d;
        if (!z10) {
            if (objectAnimator5.isRunning()) {
                boolean z11 = this.f7829g;
                this.f7829g = true;
                new ValueAnimator[]{objectAnimator5}[0].cancel();
                this.f7829g = z11;
            }
            if (objectAnimator4.isRunning()) {
                objectAnimator4.end();
            } else {
                boolean z12 = this.f7829g;
                this.f7829g = true;
                new ValueAnimator[]{objectAnimator4}[0].end();
                this.f7829g = z12;
            }
            return super.setVisible(z3, false);
        }
        if (objectAnimator4.isRunning()) {
            return false;
        }
        boolean z13 = !z3 || super.setVisible(z3, false);
        i iVar = this.f7824b;
        if (!z3 ? iVar.f7811f != 0 : iVar.f7810e != 0) {
            boolean z14 = this.f7829g;
            this.f7829g = true;
            new ValueAnimator[]{objectAnimator4}[0].end();
            this.f7829g = z14;
            return z13;
        }
        if (z7 || !objectAnimator4.isPaused()) {
            objectAnimator4.start();
        } else {
            objectAnimator4.resume();
        }
        return z13;
    }

    public final void e(c cVar) {
        ArrayList arrayList = this.f7828f;
        if (arrayList == null || !arrayList.contains(cVar)) {
            return;
        }
        this.f7828f.remove(cVar);
        if (this.f7828f.isEmpty()) {
            this.f7828f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.f7826d;
        return (objectAnimator2 != null && objectAnimator2.isRunning()) || ((objectAnimator = this.f7827e) != null && objectAnimator.isRunning());
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.j = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f7831i.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z7) {
        return c(z3, z7, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        d(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        d(false, true, false);
    }
}
