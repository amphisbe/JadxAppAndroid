package androidx.transition;

import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.transition.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0806j extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f10297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0808l f10301e;

    public C0806j(C0808l c0808l, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f10301e = c0808l;
        this.f10297a = obj;
        this.f10298b = arrayList;
        this.f10299c = obj2;
        this.f10300d = arrayList2;
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public final void d(x xVar) {
        C0808l c0808l = this.f10301e;
        Object obj = this.f10297a;
        if (obj != null) {
            c0808l.A(obj, this.f10298b, null);
        }
        Object obj2 = this.f10299c;
        if (obj2 != null) {
            c0808l.A(obj2, this.f10300d, null);
        }
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public final void e(x xVar) {
        xVar.removeListener(this);
    }
}
