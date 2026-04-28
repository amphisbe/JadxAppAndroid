package com.kwai.network.a;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class sd extends vd<Float> {
    public sd(List<yg<Float>> list) {
        super(list);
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
        Float f10;
        if (ygVar.f23841b == 0 || ygVar.f23842c == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        ah<A> ahVar = this.f23104e;
        return (ahVar == 0 || (f10 = (Float) ahVar.a(ygVar.f23844e, ygVar.f23845f.floatValue(), ygVar.f23841b, ygVar.f23842c, f5, c(), this.f23103d)) == null) ? Float.valueOf(u8.a(((Float) ygVar.f23841b).floatValue(), ((Float) ygVar.f23842c).floatValue(), f5)) : f10;
    }
}
