package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0762g0 implements InterfaceC0760f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0766i0 f10023b;

    public C0762g0(AbstractC0766i0 abstractC0766i0, int i7) {
        this.f10023b = abstractC0766i0;
        this.f10022a = i7;
    }

    @Override // androidx.fragment.app.InterfaceC0760f0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC0766i0 abstractC0766i0 = this.f10023b;
        Fragment fragment = abstractC0766i0.f10070z;
        int i7 = this.f10022a;
        if (fragment == null || i7 >= 0 || !fragment.getChildFragmentManager().S(-1, 0)) {
            return abstractC0766i0.T(arrayList, arrayList2, i7, 1);
        }
        return false;
    }
}
