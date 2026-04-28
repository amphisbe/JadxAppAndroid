package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class yd extends vd<PointF> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PointF f23803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f23804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public xd f23805i;
    public PathMeasure j;

    public yd(List<? extends yg<PointF>> list) {
        super(list);
        this.f23803g = new PointF();
        this.f23804h = new float[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.kwai.network.a.qd
    public Object a(yg ygVar, float f5) {
        PointF pointF;
        xd xdVar = (xd) ygVar;
        Path path = xdVar.k;
        if (path == null) {
            return (PointF) ygVar.f23841b;
        }
        ah<A> ahVar = this.f23104e;
        if (ahVar != 0 && (pointF = (PointF) ahVar.a(xdVar.f23844e, xdVar.f23845f.floatValue(), xdVar.f23841b, xdVar.f23842c, c(), f5, this.f23103d)) != null) {
            return pointF;
        }
        if (this.f23805i != xdVar) {
            this.j = new PathMeasure(path, false);
            this.f23805i = xdVar;
        }
        PathMeasure pathMeasure = this.j;
        pathMeasure.getPosTan(pathMeasure.getLength() * f5, this.f23804h, null);
        PointF pointF2 = this.f23803g;
        float[] fArr = this.f23804h;
        pointF2.set(fArr[0], fArr[1]);
        return this.f23803g;
    }
}
