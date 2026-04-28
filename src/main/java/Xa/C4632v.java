package xa;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import sa.EnumC4419c;

/* JADX INFO: renamed from: xa.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4632v implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f38863b;

    public /* synthetic */ C4632v(z zVar, int i7) {
        this.f38862a = i7;
        this.f38863b = zVar;
    }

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
    @Override // W9.a
    public final Object invoke() {
        switch (this.f38862a) {
            case 0:
                z this$0 = this.f38863b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Sa.f kindFilter = Sa.f.f7345m;
                Sa.o.f7371a.getClass();
                Sa.l nameFilter = Sa.l.f7364b;
                this$0.getClass();
                Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
                Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
                EnumC4419c enumC4419c = EnumC4419c.f37290d;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (kindFilter.a(Sa.f.f7344l)) {
                    for (Ia.f fVar : this$0.h(kindFilter, nameFilter)) {
                        nameFilter.invoke(fVar);
                        jb.m.b(linkedHashSet, this$0.g(fVar, enumC4419c));
                    }
                }
                boolean zA = kindFilter.a(Sa.f.f7343i);
                List list = kindFilter.f7352a;
                if (zA && !list.contains(Sa.b.f7332a)) {
                    for (Ia.f fVar2 : this$0.i(kindFilter, nameFilter)) {
                        nameFilter.invoke(fVar2);
                        linkedHashSet.addAll(this$0.b(fVar2, enumC4419c));
                    }
                }
                if (kindFilter.a(Sa.f.j) && !list.contains(Sa.b.f7332a)) {
                    for (Ia.f fVar3 : this$0.o(kindFilter)) {
                        nameFilter.invoke(fVar3);
                        linkedHashSet.addAll(this$0.d(fVar3, enumC4419c));
                    }
                }
                return K9.t.c1(linkedHashSet);
            case 1:
                z this$02 = this.f38863b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return this$02.k();
            case 2:
                z this$03 = this.f38863b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                return this$03.i(Sa.f.f7348p, null);
            case 3:
                z this$04 = this.f38863b;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                return this$04.o(Sa.f.f7349q);
            default:
                z this$05 = this.f38863b;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                return this$05.h(Sa.f.f7347o, null);
        }
    }
}
