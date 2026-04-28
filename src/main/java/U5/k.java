package U5;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import o0.C4095f;
import o0.C4096g;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j f7815q = new j(14);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f7816l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C4096g f7817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C4095f f7818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final n f7819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7820p;

    public k(Context context, i iVar, e eVar) {
        super(context, iVar);
        this.f7820p = false;
        this.f7816l = eVar;
        this.f7819o = new n();
        C4096g c4096g = new C4096g();
        this.f7817m = c4096g;
        c4096g.f35296b = 1.0f;
        c4096g.f35297c = false;
        c4096g.a(50.0f);
        C4095f c4095f = new C4095f(this);
        this.f7818n = c4095f;
        c4095f.f35292m = c4096g;
        if (this.f7830h != 1.0f) {
            this.f7830h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // U5.m
    public final boolean d(boolean z3, boolean z7, boolean z10) {
        boolean zD = super.d(z3, z7, z10);
        a aVar = this.f7825c;
        ContentResolver contentResolver = this.f7823a.getContentResolver();
        aVar.getClass();
        float f5 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f5 == 0.0f) {
            this.f7820p = true;
        } else {
            this.f7820p = false;
            this.f7817m.a(50.0f / f5);
        }
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            e eVar = this.f7816l;
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.f7826d;
            boolean z3 = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f7827e;
            eVar.a(canvas, bounds, fB, z3, objectAnimator2 != null && objectAnimator2.isRunning());
            Paint paint = this.f7831i;
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            i iVar = this.f7824b;
            int i7 = iVar.f7808c[0];
            n nVar = this.f7819o;
            nVar.f7834c = i7;
            int i9 = iVar.f7812g;
            if (i9 > 0) {
                int i10 = (int) ((android.support.v4.media.session.a.i(nVar.f7833b, 0.0f, 0.01f) * i9) / 0.01f);
                e eVar2 = this.f7816l;
                float f5 = nVar.f7833b;
                int i11 = iVar.f7809d;
                int i12 = this.j;
                eVar2.getClass();
                eVar2.b(canvas, paint, f5, 1.0f, com.facebook.appevents.g.c(i11, i12), i10, i10);
            } else {
                e eVar3 = this.f7816l;
                int i13 = iVar.f7809d;
                int i14 = this.j;
                eVar3.getClass();
                eVar3.b(canvas, paint, 0.0f, 1.0f, com.facebook.appevents.g.c(i13, i14), 0, 0);
            }
            e eVar4 = this.f7816l;
            int i15 = this.j;
            eVar4.getClass();
            eVar4.b(canvas, paint, nVar.f7832a, nVar.f7833b, com.facebook.appevents.g.c(nVar.f7834c, i15), 0, 0);
            e eVar5 = this.f7816l;
            int i16 = iVar.f7808c[0];
            eVar5.getClass();
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f7816l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f7816l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f7818n.c();
        this.f7819o.f7833b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i7) {
        boolean z3 = this.f7820p;
        n nVar = this.f7819o;
        C4095f c4095f = this.f7818n;
        if (z3) {
            c4095f.c();
            nVar.f7833b = i7 / 10000.0f;
            invalidateSelf();
        } else {
            c4095f.f35283b = nVar.f7833b * 10000.0f;
            c4095f.f35284c = true;
            c4095f.a(i7);
        }
        return true;
    }
}
