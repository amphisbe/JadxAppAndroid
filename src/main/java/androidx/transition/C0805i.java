package androidx.transition;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.transition.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0805i implements InterfaceC0817v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f10295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10296b;

    public C0805i(View view, ArrayList arrayList) {
        this.f10295a = view;
        this.f10296b = arrayList;
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void a() {
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void c() {
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void d(x xVar) {
        xVar.removeListener(this);
        xVar.addListener(this);
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void e(x xVar) {
        xVar.removeListener(this);
        this.f10295a.setVisibility(8);
        ArrayList arrayList = this.f10296b;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((View) arrayList.get(i7)).setVisibility(0);
        }
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void f(x xVar) {
    }
}
