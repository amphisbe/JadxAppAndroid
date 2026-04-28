package J4;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K4.c f4344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f4345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f4346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View.OnClickListener f4347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4348e;

    public a(K4.c mapping, View rootView, View hostView) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.f4344a = mapping;
        this.f4345b = new WeakReference(hostView);
        this.f4346c = new WeakReference(rootView);
        this.f4347d = K4.g.e(hostView);
        this.f4348e = true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            View.OnClickListener onClickListener = this.f4347d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            View view2 = (View) this.f4346c.get();
            View view3 = (View) this.f4345b.get();
            if (view2 == null || view3 == null) {
                return;
            }
            c.c(this.f4344a, view2, view3);
            return;
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return;
        }
        Y4.a.a(this, th);
    }
}
