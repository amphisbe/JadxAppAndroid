package d;

import K9.C0525i;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.Z;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f30939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0525i f30940b = new C0525i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z f30941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f30942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f30943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30945g;

    public z(Runnable runnable) {
        this.f30939a = runnable;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            this.f30942d = i7 >= 34 ? w.f30932a.a(new s(this, 0), new s(this, 1), new t(this, 0), new t(this, 1)) : u.f30927a.a(new t(this, 2));
        }
    }

    public final void a() {
        Object objPrevious;
        Z z3 = this.f30941c;
        if (z3 == null) {
            C0525i c0525i = this.f30940b;
            ListIterator<E> listIterator = c0525i.listIterator(c0525i.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((Z) objPrevious).f9983a) {
                        break;
                    }
                }
            }
            z3 = (Z) objPrevious;
        }
        this.f30941c = null;
        if (z3 != null) {
            z3.a();
        }
    }

    public final void b() {
        Object objPrevious;
        Z z3 = this.f30941c;
        if (z3 == null) {
            C0525i c0525i = this.f30940b;
            ListIterator<E> listIterator = c0525i.listIterator(c0525i.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((Z) objPrevious).f9983a) {
                        break;
                    }
                }
            }
            z3 = (Z) objPrevious;
        }
        this.f30941c = null;
        if (z3 != null) {
            z3.b();
            return;
        }
        Runnable runnable = this.f30939a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c(boolean z3) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f30943e;
        OnBackInvokedCallback onBackInvokedCallback = this.f30942d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        u uVar = u.f30927a;
        if (z3 && !this.f30944f) {
            uVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f30944f = true;
        } else {
            if (z3 || !this.f30944f) {
                return;
            }
            uVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f30944f = false;
        }
    }

    public final void d() {
        boolean z3 = this.f30945g;
        boolean z7 = false;
        C0525i c0525i = this.f30940b;
        if (c0525i == null || !c0525i.isEmpty()) {
            Iterator<E> it = c0525i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Z) it.next()).f9983a) {
                    z7 = true;
                    break;
                }
            }
        }
        this.f30945g = z7;
        if (z7 == z3 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        c(z7);
    }
}
