package Aa;

import Pb.InterfaceC0602j;
import Pb.InterfaceC0603k;
import Pb.X;
import java.io.IOException;
import ob.C4155k;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements W9.l, InterfaceC0603k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f265c;

    public /* synthetic */ a(int i7, Object obj, Object obj2) {
        this.f263a = i7;
        this.f264b = obj;
        this.f265c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007b  */
    @Override // W9.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 926
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Aa.a.invoke(java.lang.Object):java.lang.Object");
    }

    @Override // Pb.InterfaceC0603k
    public void onFailure(InterfaceC0602j interfaceC0602j, IOException iOException) {
        if (((Tb.j) interfaceC0602j).f7660o) {
            return;
        }
        ((C4155k) this.f265c).resumeWith(I4.d.e(iOException));
    }

    @Override // Pb.InterfaceC0603k
    public void onResponse(InterfaceC0602j interfaceC0602j, X x3) {
        ((C4155k) this.f265c).resumeWith(x3);
    }
}
