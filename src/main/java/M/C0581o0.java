package M;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: M.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0581o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f5546a;

    public C0581o0(View view) {
        this.f5546a = new WeakReference(view);
    }

    public final void a(float f5) {
        View view = (View) this.f5546a.get();
        if (view != null) {
            view.animate().alpha(f5);
        }
    }

    public final void b() {
        View view = (View) this.f5546a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j) {
        View view = (View) this.f5546a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void d(InterfaceC0583p0 interfaceC0583p0) {
        View view = (View) this.f5546a.get();
        if (view != null) {
            if (interfaceC0583p0 != null) {
                view.animate().setListener(new C0579n0(view, 0, interfaceC0583p0));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f5) {
        View view = (View) this.f5546a.get();
        if (view != null) {
            view.animate().translationY(f5);
        }
    }
}
