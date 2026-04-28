package U5;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import java.util.ArrayList;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f7836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f7837m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public L1.o f7838n;

    @Override // U5.m
    public final boolean d(boolean z3, boolean z7, boolean z10) {
        ObjectAnimator objectAnimator;
        L1.o oVar;
        boolean zD = super.d(z3, z7, z10);
        if (this.f7825c != null && Settings.Global.getFloat(this.f7823a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (oVar = this.f7838n) != null) {
            return oVar.setVisible(z3, z7);
        }
        if (!isRunning() && (objectAnimator = this.f7837m.f7799c) != null) {
            objectAnimator.cancel();
        }
        if (z3 && z10) {
            this.f7837m.n();
        }
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        L1.o oVar;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            boolean z3 = this.f7825c != null && Settings.Global.getFloat(this.f7823a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f;
            i iVar = this.f7824b;
            if (z3 && (oVar = this.f7838n) != null) {
                oVar.setBounds(getBounds());
                F.a.g(this.f7838n, iVar.f7808c[0]);
                this.f7838n.draw(canvas);
                return;
            }
            canvas.save();
            e eVar = this.f7836l;
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.f7826d;
            boolean z7 = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f7827e;
            eVar.a(canvas, bounds, fB, z7, objectAnimator2 != null && objectAnimator2.isRunning());
            int i7 = iVar.f7812g;
            int i9 = this.j;
            Paint paint = this.f7831i;
            if (i7 == 0) {
                e eVar2 = this.f7836l;
                int i10 = iVar.f7809d;
                eVar2.getClass();
                eVar2.b(canvas, paint, 0.0f, 1.0f, com.facebook.appevents.g.c(i10, i9), 0, 0);
            } else {
                n nVar = (n) ((ArrayList) this.f7837m.f3897b).get(0);
                n nVar2 = (n) AbstractC3879d.j(1, (ArrayList) this.f7837m.f3897b);
                e eVar3 = this.f7836l;
                float f5 = nVar2.f7833b;
                float f10 = nVar.f7832a + 1.0f;
                int i11 = iVar.f7809d;
                eVar3.getClass();
                eVar3.b(canvas, paint, f5, f10, com.facebook.appevents.g.c(i11, 0), i7, i7);
                i9 = 0;
            }
            for (int i12 = 0; i12 < ((ArrayList) this.f7837m.f3897b).size(); i12++) {
                n nVar3 = (n) ((ArrayList) this.f7837m.f3897b).get(i12);
                e eVar4 = this.f7836l;
                int i13 = this.j;
                eVar4.getClass();
                eVar4.b(canvas, paint, nVar3.f7832a, nVar3.f7833b, com.facebook.appevents.g.c(nVar3.f7834c, i13), 0, 0);
                if (i12 > 0 && i7 > 0) {
                    n nVar4 = (n) ((ArrayList) this.f7837m.f3897b).get(i12 - 1);
                    e eVar5 = this.f7836l;
                    float f11 = nVar4.f7833b;
                    float f12 = nVar3.f7832a;
                    int i14 = iVar.f7809d;
                    eVar5.getClass();
                    eVar5.b(canvas, paint, f11, f12, com.facebook.appevents.g.c(i14, i9), i7, i7);
                }
            }
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f7836l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f7836l.d();
    }
}
