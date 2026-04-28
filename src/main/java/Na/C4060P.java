package na;

import Za.AbstractC0685y;
import ia.C3689f;
import ka.C3802Q;
import ka.InterfaceC3803S;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.P, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4060P extends C4061Q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final J9.n f35087l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4060P(InterfaceC3827v containingDeclaration, C4061Q c4061q, int i7, InterfaceC3861h annotations, Ia.f name, AbstractC0685y outType, boolean z3, boolean z7, boolean z10, AbstractC0685y abstractC0685y, InterfaceC3803S source, W9.a destructuringVariables) {
        super(containingDeclaration, c4061q, i7, annotations, name, outType, z3, z7, z10, abstractC0685y, source);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outType, "outType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destructuringVariables, "destructuringVariables");
        this.f35087l = C8.a.l(destructuringVariables);
    }

    @Override // na.C4061Q
    public final C4061Q F0(C3689f newOwner, Ia.f newName, int i7) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newName, "newName");
        InterfaceC3861h annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        AbstractC0685y type = getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        boolean zG0 = G0();
        C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        Ka.g gVar = new Ka.g(this, 27);
        return new C4060P(newOwner, null, i7, annotations, newName, type, zG0, this.f35090h, this.f35091i, this.j, NO_SOURCE, gVar);
    }
}
