package com.kwai.network.a;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends vd<bh> {
    public ae(List<yg<bh>> list) {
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
        T t10;
        bh bhVar;
        T t11 = ygVar.f23841b;
        if (t11 == 0 || (t10 = ygVar.f23842c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        bh bhVar2 = (bh) t11;
        bh bhVar3 = (bh) t10;
        ah<A> ahVar = this.f23104e;
        return (ahVar == 0 || (bhVar = (bh) ahVar.a(ygVar.f23844e, ygVar.f23845f.floatValue(), bhVar2, bhVar3, f5, c(), this.f23103d)) == null) ? new bh(u8.a(bhVar2.f21833a, bhVar3.f21833a, f5), u8.a(bhVar2.f21834b, bhVar3.f21834b, f5)) : bhVar;
    }
}
