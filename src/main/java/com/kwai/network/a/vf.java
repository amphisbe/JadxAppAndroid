package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.kf;
import com.kwai.network.a.qd;
import com.kwai.network.a.xc;
import com.kwai.network.a.yf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vf implements cd, qd.a, ne {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f23480a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f23481b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f23482c = new Paint(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f23483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f23484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f23485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f23486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f23487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f23488i;
    public final RectF j;
    public final RectF k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f23489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f23490m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final pc f23491n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final yf f23492o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public wd f23493p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public vf f23494q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public vf f23495r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List<vf> f23496s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List<qd<?, ?>> f23497t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ee f23498u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f23499v;

    public class a implements qd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ sd f23500a;

        public a(sd sdVar) {
            this.f23500a = sdVar;
        }

        @Override // com.kwai.network.a.qd.a
        public void a() {
            vf vfVar = vf.this;
            boolean z3 = this.f23500a.f().floatValue() == 1.0f;
            if (z3 != vfVar.f23499v) {
                vfVar.f23499v = z3;
                vfVar.f23491n.invalidateSelf();
            }
        }
    }

    public vf(pc pcVar, yf yfVar) {
        Paint paint = new Paint(1);
        this.f23483d = paint;
        Paint paint2 = new Paint(1);
        this.f23484e = paint2;
        Paint paint3 = new Paint(1);
        this.f23485f = paint3;
        Paint paint4 = new Paint();
        this.f23486g = paint4;
        this.f23487h = new RectF();
        this.f23488i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.f23490m = new Matrix();
        this.f23497t = new ArrayList();
        this.f23499v = true;
        this.f23491n = pcVar;
        this.f23492o = yfVar;
        this.f23489l = yfVar.e() + "#draw";
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        paint.setXfermode(new PorterDuffXfermode(mode));
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode2));
        paint3.setXfermode(yfVar.d() == yf.b.Invert ? new PorterDuffXfermode(mode2) : new PorterDuffXfermode(mode));
        ee eeVarA = yfVar.l().a();
        this.f23498u = eeVarA;
        eeVarA.a((qd.a) this);
        if (yfVar.c() != null && !yfVar.c().isEmpty()) {
            wd wdVar = new wd(yfVar.c());
            this.f23493p = wdVar;
            Iterator<qd<pf, Path>> it = wdVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (qd<Integer, Integer> qdVar : this.f23493p.b()) {
                a(qdVar);
                qdVar.a(this);
            }
        }
        f();
    }

    public final void a(Canvas canvas) {
        kc.a("Layer#clearLayer");
        RectF rectF = this.f23487h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f23486g);
        kc.c("Layer#clearLayer");
    }

    public abstract void b(Canvas canvas, Matrix matrix, int i7);

    public void b(me meVar, int i7, List<me> list, me meVar2) {
    }

    public yf c() {
        return this.f23492o;
    }

    public boolean d() {
        wd wdVar = this.f23493p;
        return (wdVar == null || wdVar.f23637a.isEmpty()) ? false : true;
    }

    public boolean e() {
        return this.f23494q != null;
    }

    public final void f() {
        if (this.f23492o.f23825t.isEmpty()) {
            a(true);
            return;
        }
        sd sdVar = new sd(this.f23492o.f23825t);
        sdVar.f23101b = true;
        sdVar.f23100a.add(new a(sdVar));
        a(sdVar.f().floatValue() == 1.0f);
        this.f23497t.add(sdVar);
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f23492o.f23810c;
    }

    @SuppressLint({"WrongConstant"})
    public final void a(Canvas canvas, RectF rectF, Paint paint, boolean z3) {
        canvas.saveLayer(rectF, paint);
    }

    public void b(@Nullable vf vfVar) {
        this.f23495r = vfVar;
    }

    @Override // com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f23490m.set(matrix);
        this.f23490m.preConcat(this.f23498u.a());
    }

    public void b(float f5) {
        ee eeVar = this.f23498u;
        eeVar.f22009b.a(f5);
        eeVar.f22010c.a(f5);
        eeVar.f22011d.a(f5);
        eeVar.f22012e.a(f5);
        eeVar.f22013f.a(f5);
        qd<?, Float> qdVar = eeVar.f22014g;
        if (qdVar != null) {
            qdVar.a(f5);
        }
        qd<?, Float> qdVar2 = eeVar.f22015h;
        if (qdVar2 != null) {
            qdVar2.a(f5);
        }
        if (this.f23493p != null) {
            for (int i7 = 0; i7 < this.f23493p.f23637a.size(); i7++) {
                this.f23493p.f23637a.get(i7).a(f5);
            }
        }
        float f10 = this.f23492o.f23818m;
        if (f10 != 0.0f) {
            f5 /= f10;
        }
        vf vfVar = this.f23494q;
        if (vfVar != null) {
            vfVar.b(vfVar.f23492o.f23818m * f5);
        }
        for (int i9 = 0; i9 < this.f23497t.size(); i9++) {
            this.f23497t.get(i9).a(f5);
        }
    }

    public void a(qd<?, ?> qdVar) {
        this.f23497t.add(qdVar);
    }

    public void a(@Nullable vf vfVar) {
        this.f23494q = vfVar;
    }

    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        this.f23498u.a(t10, ahVar);
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
    }

    public final void a(Canvas canvas, Matrix matrix, kf.a aVar) {
        Paint paint = aVar.ordinal() != 1 ? this.f23483d : this.f23484e;
        wd wdVar = this.f23493p;
        if (wdVar == null) {
            return;
        }
        int size = wdVar.f23639c.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f23493p.f23639c.get(i7).f22517a == aVar) {
                kc.a("Layer#drawMask");
                kc.a("Layer#saveLayer");
                a(canvas, this.f23487h, paint, false);
                kc.c("Layer#saveLayer");
                a(canvas);
                for (int i9 = 0; i9 < size; i9++) {
                    if (this.f23493p.f23639c.get(i9).f22517a == aVar) {
                        this.f23480a.set(this.f23493p.f23637a.get(i9).f());
                        this.f23480a.transform(matrix);
                        qd<Integer, Integer> qdVar = this.f23493p.f23638b.get(i9);
                        int alpha = this.f23482c.getAlpha();
                        this.f23482c.setAlpha((int) (qdVar.f().intValue() * 2.55f));
                        canvas.drawPath(this.f23480a, this.f23482c);
                        this.f23482c.setAlpha(alpha);
                    }
                }
                kc.a("Layer#restoreLayer");
                canvas.restore();
                kc.c("Layer#restoreLayer");
                kc.c("Layer#drawMask");
                return;
            }
        }
    }

    @Override // com.kwai.network.a.cd
    public void a(Canvas canvas, Matrix matrix, int i7) {
        wd wdVar;
        vf vfVar;
        kc.a(this.f23489l);
        if (!this.f23499v) {
            kc.c(this.f23489l);
            return;
        }
        if (this.f23496s == null) {
            if (this.f23495r == null) {
                this.f23496s = Collections.emptyList();
            } else {
                this.f23496s = new ArrayList();
                for (vf vfVar2 = this.f23495r; vfVar2 != null; vfVar2 = vfVar2.f23495r) {
                    this.f23496s.add(vfVar2);
                }
            }
        }
        kc.a("Layer#parentMatrix");
        this.f23481b.reset();
        this.f23481b.set(matrix);
        int i9 = 1;
        for (int size = this.f23496s.size() - 1; size >= 0; size--) {
            this.f23481b.preConcat(this.f23496s.get(size).f23498u.a());
        }
        kc.c("Layer#parentMatrix");
        int iIntValue = (int) ((((i7 / 255.0f) * this.f23498u.f22013f.f().intValue()) / 100.0f) * 255.0f);
        if (!e() && !d()) {
            this.f23481b.preConcat(this.f23498u.a());
            kc.a("Layer#drawLayer");
            b(canvas, this.f23481b, iIntValue);
            kc.c("Layer#drawLayer");
            a(kc.c(this.f23489l));
            return;
        }
        kc.a("Layer#computeBounds");
        this.f23487h.set(0.0f, 0.0f, 0.0f, 0.0f);
        a(this.f23487h, this.f23481b);
        RectF rectF = this.f23487h;
        Matrix matrix2 = this.f23481b;
        if (e() && this.f23492o.f23826u != yf.b.Invert && (vfVar = this.f23494q) != null) {
            vfVar.a(this.j, matrix2);
            rectF.set(Math.max(rectF.left, this.j.left), Math.max(rectF.top, this.j.top), Math.min(rectF.right, this.j.right), Math.min(rectF.bottom, this.j.bottom));
        }
        this.f23481b.preConcat(this.f23498u.a());
        RectF rectF2 = this.f23487h;
        Matrix matrix3 = this.f23481b;
        this.f23488i.set(0.0f, 0.0f, 0.0f, 0.0f);
        boolean z3 = false;
        if (d() && (wdVar = this.f23493p) != null) {
            int size2 = wdVar.f23639c.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size2) {
                    rectF2.set(Math.max(rectF2.left, this.f23488i.left), Math.max(rectF2.top, this.f23488i.top), Math.min(rectF2.right, this.f23488i.right), Math.min(rectF2.bottom, this.f23488i.bottom));
                    break;
                }
                kf kfVar = this.f23493p.f23639c.get(i10);
                this.f23480a.set(this.f23493p.f23637a.get(i10).f());
                this.f23480a.transform(matrix3);
                int iOrdinal = kfVar.f22517a.ordinal();
                if (iOrdinal == i9 || iOrdinal == 2) {
                    break;
                }
                this.f23480a.computeBounds(this.k, z3);
                RectF rectF3 = this.f23488i;
                if (i10 == 0) {
                    rectF3.set(this.k);
                } else {
                    rectF3.set(Math.min(rectF3.left, this.k.left), Math.min(this.f23488i.top, this.k.top), Math.max(this.f23488i.right, this.k.right), Math.max(this.f23488i.bottom, this.k.bottom));
                }
                i10++;
                i9 = 1;
                z3 = false;
            }
        }
        this.f23487h.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        kc.c("Layer#computeBounds");
        kc.a("Layer#saveLayer");
        a(canvas, this.f23487h, this.f23482c, true);
        kc.c("Layer#saveLayer");
        a(canvas);
        kc.a("Layer#drawLayer");
        b(canvas, this.f23481b, iIntValue);
        kc.c("Layer#drawLayer");
        if (d()) {
            Matrix matrix4 = this.f23481b;
            a(canvas, matrix4, kf.a.MaskModeAdd);
            a(canvas, matrix4, kf.a.MaskModeIntersect);
            a(canvas, matrix4, kf.a.MaskModeSubtract);
        }
        if (e()) {
            kc.a("Layer#drawMatte");
            kc.a("Layer#saveLayer");
            a(canvas, this.f23487h, this.f23485f, false);
            kc.c("Layer#saveLayer");
            a(canvas);
            vf vfVar3 = this.f23494q;
            if (vfVar3 != null) {
                vfVar3.a(canvas, matrix, iIntValue);
            }
            kc.a("Layer#restoreLayer");
            canvas.restore();
            kc.c("Layer#restoreLayer");
            kc.c("Layer#drawMatte");
        }
        kc.a("Layer#restoreLayer");
        canvas.restore();
        kc.c("Layer#restoreLayer");
        a(kc.c(this.f23489l));
    }

    @Nullable
    public static vf a(yf yfVar, pc pcVar, nc ncVar) {
        int iOrdinal = yfVar.f23812e.ordinal();
        if (iOrdinal == 0) {
            return new wf(pcVar, yfVar, ncVar.f22835c.get(yfVar.f23814g), ncVar);
        }
        if (iOrdinal == 1) {
            return new bg(pcVar, yfVar);
        }
        if (iOrdinal == 2) {
            return new xf(pcVar, yfVar);
        }
        if (iOrdinal == 3) {
            return new zf(pcVar, yfVar);
        }
        if (iOrdinal == 4) {
            return new ag(pcVar, yfVar);
        }
        if (iOrdinal != 5) {
            kc.d("Unknown layer type " + yfVar.f23812e);
            return null;
        }
        return new cg(pcVar, yfVar);
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f23491n.invalidateSelf();
    }

    public final void a(float f5) {
        xc xcVar = this.f23491n.f22992b.f22833a;
        String str = this.f23492o.f23810c;
        if (xcVar.f23692a) {
            wg wgVar = xcVar.f23694c.get(str);
            if (wgVar == null) {
                wgVar = new wg();
                xcVar.f23694c.put(str, wgVar);
            }
            float f10 = wgVar.f23644a + f5;
            wgVar.f23644a = f10;
            int i7 = wgVar.f23645b + 1;
            wgVar.f23645b = i7;
            if (i7 == Integer.MAX_VALUE) {
                wgVar.f23644a = f10 / 2.0f;
                wgVar.f23645b = i7 / 2;
            }
            if (str.equals("__container")) {
                Iterator<xc.a> it = xcVar.f23693b.iterator();
                while (it.hasNext()) {
                    it.next().a(f5);
                }
            }
        }
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        if (meVar.c(this.f23492o.f23810c, i7)) {
            if (!"__container".equals(this.f23492o.f23810c)) {
                meVar2 = meVar2.a(this.f23492o.f23810c);
                if (meVar.a(this.f23492o.f23810c, i7)) {
                    list.add(meVar2.a(this));
                }
            }
            if (meVar.d(this.f23492o.f23810c, i7)) {
                b(meVar, meVar.b(this.f23492o.f23810c, i7) + i7, list, meVar2);
            }
        }
    }

    public final void a(boolean z3) {
        if (z3 != this.f23499v) {
            this.f23499v = z3;
            this.f23491n.invalidateSelf();
        }
    }
}
