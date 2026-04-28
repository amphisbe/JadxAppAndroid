package c6;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f12158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f12159b;

    public i(j jVar, View view) {
        this.f12159b = jVar;
        this.f12158a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        View view2 = this.f12158a;
        if (view2.getVisibility() == 0) {
            this.f12159b.c(view2);
        }
    }
}
