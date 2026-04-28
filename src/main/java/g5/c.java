package G5;

import M.AbstractC0561e0;
import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import g0.C3498e;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f3257c;

    public c(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z3) {
        this.f3257c = swipeDismissBehavior;
        this.f3255a = view;
        this.f3256b = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Z6.a aVar;
        SwipeDismissBehavior swipeDismissBehavior = this.f3257c;
        C3498e c3498e = swipeDismissBehavior.f20087a;
        View view = this.f3255a;
        if (c3498e != null && c3498e.f(true)) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            view.postOnAnimation(this);
        } else {
            if (!this.f3256b || (aVar = swipeDismissBehavior.f20088b) == null) {
                return;
            }
            aVar.J(view);
        }
    }
}
