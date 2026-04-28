package com.kwai.network.a;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class pc extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f22991a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public nc f22992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vg f22993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<j> f22995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public he f22996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f22997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public jc f22998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public ge f22999i;

    @Nullable
    public ic j;

    @Nullable
    public yc k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public wf f23000l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f23001m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f23002n;

    public class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23003a;

        public a(int i7) {
            this.f23003a = i7;
        }

        @Override // com.kwai.network.a.pc.j
        public void a(nc ncVar) {
            pc.this.a(this.f23003a);
        }
    }

    public class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f23005a;

        public b(float f5) {
            this.f23005a = f5;
        }

        @Override // com.kwai.network.a.pc.j
        public void a(nc ncVar) {
            pc.this.c(this.f23005a);
        }
    }

    public class c implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ me f23007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f23008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ah f23009c;

        public c(me meVar, Object obj, ah ahVar) {
            this.f23007a = meVar;
            this.f23008b = obj;
            this.f23009c = ahVar;
        }

        @Override // com.kwai.network.a.pc.j
        public void a(nc ncVar) {
            pc.this.a(this.f23007a, this.f23008b, this.f23009c);
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            pc pcVar = pc.this;
            wf wfVar = pcVar.f23000l;
            if (wfVar != null) {
                wfVar.b(pcVar.f22993c.a());
            }
        }
    }

    public class e implements j {
        public e() {
        }

        @Override // com.kwai.network.a.pc.j
        public void a(nc ncVar) {
            pc.this.c();
        }
    }

    public class f implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23013a;

        public f(int i7) {
            this.f23013a = i7;
        }

        @Override // com.kwai.network.a.pc.j
        public void a(nc ncVar) {
            pc.this.c(this.f23013a);
        }
    }

    public class g implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f23015a;

        public g(float f5) {
            this.f23015a = f5;
        }

        @Override // com.kwai.network.a.pc.j
        public void a(nc ncVar) {
            pc.this.b(this.f23015a);
        }
    }

    public class h implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23017a;

        public h(int i7) {
            this.f23017a = i7;
        }

        @Override // com.kwai.network.a.pc.j
        public void a(nc ncVar) {
            pc.this.b(this.f23017a);
        }
    }

    public class i implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f23019a;

        public i(float f5) {
            this.f23019a = f5;
        }

        @Override // com.kwai.network.a.pc.j
        public void a(nc ncVar) {
            pc.this.a(this.f23019a);
        }
    }

    public interface j {
        void a(nc ncVar);
    }

    public pc() {
        vg vgVar = new vg();
        this.f22993c = vgVar;
        this.f22994d = 1.0f;
        new HashSet();
        this.f22995e = new ArrayList<>();
        this.f23001m = 255;
        vgVar.addUpdateListener(new d());
    }

    public void a(int i7) {
        if (this.f22992b == null) {
            this.f22995e.add(new a(i7));
        } else {
            this.f22993c.a(i7);
        }
    }

    public nc b() {
        return this.f22992b;
    }

    public void c() {
        if (this.f23000l == null) {
            this.f22995e.add(new e());
            return;
        }
        vg vgVar = this.f22993c;
        vgVar.k = true;
        boolean zD = vgVar.d();
        Iterator<Animator.AnimatorListener> it = vgVar.f23403b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(vgVar, zD);
        }
        vgVar.a((int) (vgVar.d() ? vgVar.b() : vgVar.c()));
        vgVar.f23504e = System.nanoTime();
        vgVar.f23506g = 0;
        if (vgVar.k) {
            Choreographer.getInstance().removeFrameCallback(vgVar);
            Choreographer.getInstance().postFrameCallback(vgVar);
        }
    }

    public final void d() {
        if (this.f22992b == null) {
            return;
        }
        float f5 = this.f22994d;
        setBounds(0, 0, (int) (r0.f22841i.width() * f5), (int) (this.f22992b.f22841i.height() * f5));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        float f5;
        kc.a("Drawable#draw");
        if (this.f23000l == null) {
            return;
        }
        float f10 = this.f22994d;
        float fMin = Math.min(canvas.getWidth() / this.f22992b.f22841i.width(), canvas.getHeight() / this.f22992b.f22841i.height());
        if (f10 > fMin) {
            f5 = this.f22994d / fMin;
        } else {
            fMin = f10;
            f5 = 1.0f;
        }
        if (f5 > 1.0f) {
            canvas.save();
            float fWidth = this.f22992b.f22841i.width() / 2.0f;
            float fHeight = this.f22992b.f22841i.height() / 2.0f;
            float f11 = fWidth * fMin;
            float f12 = fHeight * fMin;
            float f13 = this.f22994d;
            canvas.translate((fWidth * f13) - f11, (f13 * fHeight) - f12);
            canvas.scale(f5, f5, f11, f12);
        }
        this.f22991a.reset();
        this.f22991a.preScale(fMin, fMin);
        this.f23000l.a(canvas, this.f22991a, this.f23001m);
        kc.c("Drawable#draw");
        if (f5 > 1.0f) {
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f23001m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f22992b == null) {
            return -1;
        }
        return (int) (r0.f22841i.height() * this.f22994d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f22992b == null) {
            return -1;
        }
        return (int) (r0.f22841i.width() * this.f22994d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f22993c.k;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j9) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f23001m = i7;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        Log.w("LOTTIE", "Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        c();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f22995e.clear();
        vg vgVar = this.f22993c;
        vgVar.e();
        vgVar.a(vgVar.d());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public <T> void a(me meVar, T t10, ah<T> ahVar) {
        if (this.f23000l == null) {
            this.f22995e.add(new c(meVar, t10, ahVar));
            return;
        }
        ne neVar = meVar.f22717b;
        boolean zIsEmpty = true;
        if (neVar != null) {
            neVar.a(t10, ahVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f23000l.a(meVar, 0, arrayList, new me(new String[0]));
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                ((me) arrayList.get(i7)).f22717b.a(t10, ahVar);
            }
            zIsEmpty = true ^ arrayList.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t10 == tc.f23321w) {
                c(this.f22993c.a());
            }
        }
    }

    public void b(int i7) {
        if (this.f22992b == null) {
            this.f22995e.add(new h(i7));
        } else {
            vg vgVar = this.f22993c;
            vgVar.a((int) vgVar.f23507h, i7);
        }
    }

    public void b(float f5) {
        nc ncVar = this.f22992b;
        if (ncVar == null) {
            this.f22995e.add(new g(f5));
        } else {
            c((int) u8.a(ncVar.j, ncVar.k, f5));
        }
    }

    public void c(int i7) {
        if (this.f22992b == null) {
            this.f22995e.add(new f(i7));
        } else {
            vg vgVar = this.f22993c;
            vgVar.a(i7, (int) vgVar.f23508i);
        }
    }

    public void c(float f5) {
        nc ncVar = this.f22992b;
        if (ncVar == null) {
            this.f22995e.add(new b(f5));
        } else {
            a((int) u8.a(ncVar.j, ncVar.k, f5));
        }
    }

    public void a() {
        he heVar = this.f22996f;
        if (heVar != null) {
            heVar.a();
        }
        vg vgVar = this.f22993c;
        if (vgVar.k) {
            vgVar.cancel();
        }
        this.f22992b = null;
        this.f23000l = null;
        this.f22996f = null;
        vg vgVar2 = this.f22993c;
        vgVar2.j = null;
        vgVar2.f23507h = -2.14748365E9f;
        vgVar2.f23508i = 2.14748365E9f;
        invalidateSelf();
    }

    public void a(float f5) {
        nc ncVar = this.f22992b;
        if (ncVar == null) {
            this.f22995e.add(new i(f5));
        } else {
            b((int) u8.a(ncVar.j, ncVar.k, f5));
        }
    }
}
