package com.kwai.network.a;

import android.graphics.PointF;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class zd extends vd<PointF> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PointF f23925g;

    public zd(List<yg<PointF>> list) {
        super(list);
        this.f23925g = new PointF();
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
        T t10;
        PointF pointF;
        T t11 = ygVar.f23841b;
        if (t11 == 0 || (t10 = ygVar.f23842c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) t11;
        PointF pointF3 = (PointF) t10;
        ah<A> ahVar = this.f23104e;
        if (ahVar != 0 && (pointF = (PointF) ahVar.a(ygVar.f23844e, ygVar.f23845f.floatValue(), pointF2, pointF3, f5, c(), this.f23103d)) != null) {
            return pointF;
        }
        PointF pointF4 = this.f23925g;
        float f10 = pointF2.x;
        float fE = AbstractC3879d.e(pointF3.x, f10, f5, f10);
        float f11 = pointF2.y;
        pointF4.set(fE, AbstractC3879d.e(pointF3.y, f11, f5, f11));
        return this.f23925g;
    }
}
