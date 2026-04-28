package Pa;

import W9.l;
import jb.m;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f6394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f6395c;

    public d(l lVar, Ref.ObjectRef objectRef) {
        this.f6394b = objectRef;
        this.f6395c = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, ka.d] */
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
    @Override // jb.m
    public final void c(Object obj) {
        ?? current = (InterfaceC3809d) obj;
        Intrinsics.checkNotNullParameter(current, "current");
        Ref.ObjectRef objectRef = this.f6394b;
        if (objectRef.element == 0 && ((Boolean) this.f6395c.invoke(current)).booleanValue()) {
            objectRef.element = current;
        }
    }

    @Override // jb.m
    public final boolean d(Object obj) {
        InterfaceC3809d current = (InterfaceC3809d) obj;
        Intrinsics.checkNotNullParameter(current, "current");
        return this.f6394b.element == 0;
    }

    @Override // jb.m
    public final Object k() {
        return (InterfaceC3809d) this.f6394b.element;
    }
}
