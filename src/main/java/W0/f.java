package w0;

import androidx.view.ViewModel;
import r.l;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f38444c = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f38445a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38446b = false;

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
    @Override // androidx.view.ViewModel
    public final void onCleared() {
        super.onCleared();
        l lVar = this.f38445a;
        int i7 = lVar.f36577c;
        for (int i9 = 0; i9 < i7; i9++) {
            c cVar = (c) lVar.f36576b[i9];
            androidx.loader.content.g gVar = cVar.f38438a;
            gVar.cancelLoad();
            gVar.abandon();
            d dVar = cVar.f38440c;
            if (dVar != null) {
                cVar.removeObserver(dVar);
                if (dVar.f38443c) {
                    dVar.f38442b.onLoaderReset(dVar.f38441a);
                }
            }
            gVar.unregisterListener(cVar);
            if (dVar != null) {
                boolean z3 = dVar.f38443c;
            }
            gVar.reset();
        }
        int i10 = lVar.f36577c;
        Object[] objArr = lVar.f36576b;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        lVar.f36577c = 0;
    }
}
