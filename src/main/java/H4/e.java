package H4;

import A0.p;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f3837e = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f3840c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f3838a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f3839b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f3841d = new AtomicBoolean(false);

    public e(Activity activity) {
        this.f3840c = new WeakReference(activity);
    }

    public final void a(View view) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            p pVar = new p(7, view, this);
            if (Y4.a.b(this)) {
                return;
            }
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    pVar.run();
                } else {
                    this.f3839b.post(pVar);
                }
            } catch (Throwable th) {
                Y4.a.a(this, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    public final void b(View view) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            String string = ((EditText) view).getText().toString();
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string2 = u.s0(string).toString();
            if (string2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = string2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.length() == 0) {
                return;
            }
            LinkedHashSet linkedHashSet = this.f3838a;
            if (!linkedHashSet.contains(lowerCase) && lowerCase.length() <= 100) {
                linkedHashSet.add(lowerCase);
                HashMap map = new HashMap();
                ArrayList arrayListB = c.b(view);
                CopyOnWriteArraySet copyOnWriteArraySet = d.f3833d;
                ArrayList arrayListA = null;
                for (d dVar : new HashSet(d.a())) {
                    String strA = b.a(dVar.c(), lowerCase);
                    boolean zB = Y4.a.b(dVar);
                    String str = dVar.f3835b;
                    if ((zB ? null : str).length() > 0) {
                        if (Y4.a.b(dVar)) {
                            str = null;
                        }
                        if (!c.e(strA, str)) {
                        }
                    }
                    if (c.d(arrayListB, dVar.b())) {
                        b.b(map, dVar.c(), strA);
                    } else {
                        if (arrayListA == null) {
                            arrayListA = c.a(view);
                        }
                        if (c.d(arrayListA, dVar.b())) {
                            b.b(map, dVar.c(), strA);
                        }
                    }
                }
                com.bumptech.glide.e.G(map);
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (Y4.a.b(this)) {
            return;
        }
        if (view != null) {
            try {
                a(view);
            } catch (Throwable th) {
                Y4.a.a(this, th);
                return;
            }
        }
        if (view2 != null) {
            a(view2);
        }
    }
}
