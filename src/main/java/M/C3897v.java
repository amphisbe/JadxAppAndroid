package m;

import android.widget.PopupWindow;

/* JADX INFO: renamed from: m.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3897v implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3899x f34431a;

    public C3897v(C3899x c3899x) {
        this.f34431a = c3899x;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f34431a.c();
    }
}
