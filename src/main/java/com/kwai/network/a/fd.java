package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class fd implements cd, qd.a, id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f22071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vf f22072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r.i f22073c = new r.i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r.i f22074d = new r.i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f22075e = new Matrix();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f22076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f22077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f22078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<jd> f22079i;
    public final jf j;
    public final qd<gf, gf> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final qd<Integer, Integer> f22080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final qd<PointF, PointF> f22081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final qd<PointF, PointF> f22082n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public qd<ColorFilter, ColorFilter> f22083o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final pc f22084p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f22085q;

    public fd(pc pcVar, vf vfVar, hf hfVar) {
        Path path = new Path();
        this.f22076f = path;
        this.f22077g = new Paint(1);
        this.f22078h = new RectF();
        this.f22079i = new ArrayList();
        this.f22072b = vfVar;
        this.f22071a = hfVar.e();
        this.f22084p = pcVar;
        this.j = hfVar.d();
        path.setFillType(hfVar.b());
        this.f22085q = (int) (pcVar.b().a() / 32.0f);
        qd<gf, gf> qdVarA = hfVar.c().a();
        this.k = qdVarA;
        qdVarA.a(this);
        vfVar.a(qdVarA);
        qd<Integer, Integer> qdVarA2 = hfVar.f().a();
        this.f22080l = qdVarA2;
        qdVarA2.a(this);
        vfVar.a(qdVarA2);
        qd<PointF, PointF> qdVarA3 = hfVar.g().a();
        this.f22081m = qdVarA3;
        qdVarA3.a(this);
        vfVar.a(qdVarA3);
        qd<PointF, PointF> qdVarA4 = hfVar.a().a();
        this.f22082n = qdVarA4;
        qdVarA4.a(this);
        vfVar.a(qdVarA4);
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f22084p.invalidateSelf();
    }

    public final int c() {
        int iRound = Math.round(this.f22081m.f23103d * this.f22085q);
        int iRound2 = Math.round(this.f22082n.f23103d * this.f22085q);
        int iRound3 = Math.round(this.k.f23103d * this.f22085q);
        int i7 = iRound != 0 ? iRound * TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER : 17;
        if (iRound2 != 0) {
            i7 = i7 * 31 * iRound2;
        }
        return iRound3 != 0 ? i7 * 31 * iRound3 : i7;
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f22071a;
    }

    @Override // com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f22076f.reset();
        for (int i7 = 0; i7 < this.f22079i.size(); i7++) {
            this.f22076f.addPath(this.f22079i.get(i7).b(), matrix);
        }
        this.f22076f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        u8.a(meVar, i7, list, meVar2, this);
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
        for (int i7 = 0; i7 < list2.size(); i7++) {
            ad adVar = list2.get(i7);
            if (adVar instanceof jd) {
                this.f22079i.add((jd) adVar);
            }
        }
    }

    @Override // com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        if (t10 == tc.f23322x) {
            if (ahVar == null) {
                this.f22083o = null;
                return;
            }
            fe feVar = new fe(ahVar);
            this.f22083o = feVar;
            feVar.f23100a.add(this);
            vf vfVar = this.f22072b;
            vfVar.f23497t.add(this.f22083o);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.kwai.network.a.cd
    public void a(Canvas canvas, Matrix matrix, int i7) {
        Shader radialGradient;
        kc.a("GradientFillContent#draw");
        this.f22076f.reset();
        for (int i9 = 0; i9 < this.f22079i.size(); i9++) {
            this.f22076f.addPath(this.f22079i.get(i9).b(), matrix);
        }
        this.f22076f.computeBounds(this.f22078h, false);
        if (this.j == jf.Linear) {
            long jC = c();
            radialGradient = (LinearGradient) this.f22073c.c(null, jC);
            if (radialGradient == null) {
                PointF pointFF = this.f22081m.f();
                PointF pointFF2 = this.f22082n.f();
                gf gfVarF = this.k.f();
                LinearGradient linearGradient = new LinearGradient(pointFF.x, pointFF.y, pointFF2.x, pointFF2.y, gfVarF.f22175b, gfVarF.f22174a, Shader.TileMode.CLAMP);
                this.f22073c.e(jC, linearGradient);
                radialGradient = linearGradient;
            }
        } else {
            long jC2 = c();
            radialGradient = (RadialGradient) this.f22074d.c(null, jC2);
            if (radialGradient == null) {
                PointF pointFF3 = this.f22081m.f();
                PointF pointFF4 = this.f22082n.f();
                gf gfVarF2 = this.k.f();
                int[] iArr = gfVarF2.f22175b;
                float[] fArr = gfVarF2.f22174a;
                radialGradient = new RadialGradient(pointFF3.x, pointFF3.y, (float) Math.hypot(pointFF4.x - r10, pointFF4.y - r11), iArr, fArr, Shader.TileMode.CLAMP);
                this.f22074d.e(jC2, radialGradient);
            }
        }
        this.f22075e.set(matrix);
        radialGradient.setLocalMatrix(this.f22075e);
        this.f22077g.setShader(radialGradient);
        qd<ColorFilter, ColorFilter> qdVar = this.f22083o;
        if (qdVar != null) {
            this.f22077g.setColorFilter(qdVar.f());
        }
        this.f22077g.setAlpha(Math.max(0, Math.min(255, (int) ((((i7 / 255.0f) * this.f22080l.f().intValue()) / 100.0f) * 255.0f))));
        canvas.drawPath(this.f22076f, this.f22077g);
        kc.c("GradientFillContent#draw");
    }
}
