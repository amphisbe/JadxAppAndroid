package Xa;

import Za.AbstractC0663b;
import java.util.List;
import ka.C3804T;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4064b;
import wa.C4568a;
import xa.C4617g;
import xa.C4619i;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends AbstractC0663b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8510c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.i f8511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC4064b f8512e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(C4619i c4619i) {
        super(((C4568a) c4619i.j.f190b).f38600a);
        this.f8512e = c4619i;
        Ya.l lVar = ((C4568a) c4619i.j.f190b).f38600a;
        C4617g c4617g = new C4617g(c4619i, 2);
        lVar.getClass();
        this.f8511d = new Ya.i(lVar, c4617g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f5  */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.Collection] */
    @Override // Za.AbstractC0671j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Collection b() {
        /*
            Method dump skipped, instruction units count: 1028
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Xa.i.b():java.util.Collection");
    }

    @Override // Za.AbstractC0663b, Za.P
    public final InterfaceC3814i d() {
        switch (this.f8510c) {
            case 0:
                return (k) this.f8512e;
            default:
                return (C4619i) this.f8512e;
        }
    }

    @Override // Za.P
    public final boolean f() {
        switch (this.f8510c) {
        }
        return true;
    }

    @Override // Za.P
    public final List getParameters() {
        switch (this.f8510c) {
        }
        return (List) this.f8511d.invoke();
    }

    @Override // Za.AbstractC0671j
    public final C3804T i() {
        switch (this.f8510c) {
            case 0:
                return C3804T.f33986c;
            default:
                return ((C4568a) ((C4619i) this.f8512e).j.f190b).f38610m;
        }
    }

    @Override // Za.AbstractC0663b
    /* JADX INFO: renamed from: o */
    public final InterfaceC3811f d() {
        switch (this.f8510c) {
            case 0:
                return (k) this.f8512e;
            default:
                return (C4619i) this.f8512e;
        }
    }

    public final String toString() {
        switch (this.f8510c) {
            case 0:
                String str = ((k) this.f8512e).getName().f4115a;
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                return str;
            default:
                String strB = ((C4619i) this.f8512e).getName().b();
                Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
                return strB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar) {
        super(((Va.j) kVar.f8518l.f1488a).f7995a);
        this.f8512e = kVar;
        Ya.o oVar = ((Va.j) kVar.f8518l.f1488a).f7995a;
        d dVar = new d(kVar, 6);
        Ya.l lVar = (Ya.l) oVar;
        lVar.getClass();
        this.f8511d = new Ya.i(lVar, dVar);
    }
}
