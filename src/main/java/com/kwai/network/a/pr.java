package com.kwai.network.a;

import com.kwai.network.a.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class pr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mr f23049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0.c f23050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v5 f23051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0.b.a f23052d;

    public pr(mr mrVar, c0.c cVar, v5 v5Var, c0.b.a aVar) {
        this.f23049a = mrVar;
        this.f23050b = cVar;
        this.f23051c = v5Var;
        this.f23052d = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        c0.b<T> bVar = this.f23049a.f22761b;
        if (bVar != 0) {
            bVar.a(this.f23050b, this.f23051c.f23467a, this.f23052d);
        }
    }
}
