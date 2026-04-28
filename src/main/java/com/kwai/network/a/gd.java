package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes3.dex */
public class gd extends zc {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f22159o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final r.i f22160p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final r.i f22161q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RectF f22162r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final jf f22163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f22164t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final qd<gf, gf> f22165u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final qd<PointF, PointF> f22166v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final qd<PointF, PointF> f22167w;

    public gd(pc pcVar, vf vfVar, Cif cif) {
        super(pcVar, vfVar, cif.a().a(), cif.f().a(), cif.h(), cif.j(), cif.l(), cif.g(), cif.b());
        this.f22160p = new r.i();
        this.f22161q = new r.i();
        this.f22162r = new RectF();
        this.f22159o = cif.i();
        this.f22163s = cif.e();
        this.f22164t = (int) (pcVar.b().a() / 32.0f);
        qd<gf, gf> qdVarA = cif.d().a();
        this.f22165u = qdVarA;
        qdVarA.a(this);
        vfVar.a(qdVarA);
        qd<PointF, PointF> qdVarA2 = cif.k().a();
        this.f22166v = qdVarA2;
        qdVarA2.a(this);
        vfVar.a(qdVarA2);
        qd<PointF, PointF> qdVarA3 = cif.c().a();
        this.f22167w = qdVarA3;
        qdVarA3.a(this);
        vfVar.a(qdVarA3);
    }

    @Override // com.kwai.network.a.zc, com.kwai.network.a.cd
    public void a(Canvas canvas, Matrix matrix, int i7) {
        a(this.f22162r, matrix);
        if (this.f22163s == jf.Linear) {
            Paint paint = this.f23919i;
            long jC = c();
            LinearGradient linearGradient = (LinearGradient) this.f22160p.c(null, jC);
            if (linearGradient == null) {
                PointF pointFF = this.f22166v.f();
                PointF pointFF2 = this.f22167w.f();
                gf gfVarF = this.f22165u.f();
                int[] iArr = gfVarF.f22175b;
                float[] fArr = gfVarF.f22174a;
                RectF rectF = this.f22162r;
                int iWidth = (int) ((rectF.width() / 2.0f) + rectF.left + pointFF.x);
                RectF rectF2 = this.f22162r;
                int iHeight = (int) ((rectF2.height() / 2.0f) + rectF2.top + pointFF.y);
                RectF rectF3 = this.f22162r;
                int iWidth2 = (int) ((rectF3.width() / 2.0f) + rectF3.left + pointFF2.x);
                RectF rectF4 = this.f22162r;
                LinearGradient linearGradient2 = new LinearGradient(iWidth, iHeight, iWidth2, (int) ((rectF4.height() / 2.0f) + rectF4.top + pointFF2.y), iArr, fArr, Shader.TileMode.CLAMP);
                this.f22160p.e(jC, linearGradient2);
                linearGradient = linearGradient2;
            }
            paint.setShader(linearGradient);
        } else {
            Paint paint2 = this.f23919i;
            long jC2 = c();
            RadialGradient radialGradient = (RadialGradient) this.f22161q.c(null, jC2);
            if (radialGradient == null) {
                PointF pointFF3 = this.f22166v.f();
                PointF pointFF4 = this.f22167w.f();
                gf gfVarF2 = this.f22165u.f();
                int[] iArr2 = gfVarF2.f22175b;
                float[] fArr2 = gfVarF2.f22174a;
                RectF rectF5 = this.f22162r;
                int iWidth3 = (int) ((rectF5.width() / 2.0f) + rectF5.left + pointFF3.x);
                RectF rectF6 = this.f22162r;
                int iHeight2 = (int) ((rectF6.height() / 2.0f) + rectF6.top + pointFF3.y);
                RectF rectF7 = this.f22162r;
                int iWidth4 = (int) ((rectF7.width() / 2.0f) + rectF7.left + pointFF4.x);
                RectF rectF8 = this.f22162r;
                RadialGradient radialGradient2 = new RadialGradient(iWidth3, iHeight2, (float) Math.hypot(iWidth4 - iWidth3, ((int) (((rectF8.height() / 2.0f) + rectF8.top) + pointFF4.y)) - iHeight2), iArr2, fArr2, Shader.TileMode.CLAMP);
                this.f22161q.e(jC2, radialGradient2);
                radialGradient = radialGradient2;
            }
            paint2.setShader(radialGradient);
        }
        super.a(canvas, matrix, i7);
    }

    public final int c() {
        int iRound = Math.round(this.f22166v.f23103d * this.f22164t);
        int iRound2 = Math.round(this.f22167w.f23103d * this.f22164t);
        int iRound3 = Math.round(this.f22165u.f23103d * this.f22164t);
        int i7 = iRound != 0 ? iRound * TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER : 17;
        if (iRound2 != 0) {
            i7 = i7 * 31 * iRound2;
        }
        return iRound3 != 0 ? i7 * 31 * iRound3 : i7;
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f22159o;
    }
}
