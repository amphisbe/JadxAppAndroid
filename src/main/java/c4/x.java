package c4;

import android.text.Editable;
import b4.Z0;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Editable f12132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f12133b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Editable editable, y yVar, N9.d dVar) {
        super(2, dVar);
        this.f12132a = editable;
        this.f12133b = yVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new x(this.f12132a, this.f12133b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        x xVar = (x) create((InterfaceC4131A) obj, (N9.d) obj2);
        J9.A a3 = J9.A.f4453a;
        xVar.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        String strValueOf = String.valueOf(this.f12132a);
        int length = strValueOf.length();
        y yVar = this.f12133b;
        if (length == 0 || mb.u.q0(strValueOf) == null || strValueOf.length() < 5) {
            int i7 = y.f12134B;
            ((Z0) yVar.getBinding()).f11087t.setEnabled(false);
            ((Z0) yVar.getBinding()).f11087t.setAlpha(0.5f);
        } else {
            int i9 = y.f12134B;
            ((Z0) yVar.getBinding()).f11087t.setEnabled(true);
            ((Z0) yVar.getBinding()).f11087t.setAlpha(1.0f);
        }
        return J9.A.f4453a;
    }
}
