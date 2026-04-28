package androidx.fragment.app;

import android.view.View;
import androidx.transition.C0808l;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B0 f10177a = new B0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D0 f10178b;

    static {
        D0 d02 = null;
        try {
            Intrinsics.checkNotNull(C0808l.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            d02 = (D0) C0808l.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f10178b = d02;
    }

    public static final void a(int i7, ArrayList views) {
        Intrinsics.checkNotNullParameter(views, "views");
        Iterator it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i7);
        }
    }
}
