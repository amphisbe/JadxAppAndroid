package h0;

import C1.p;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.LiveData;
import com.formal.shortsky.R;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: renamed from: h0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3574m extends AbstractC3562a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f32515m = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f32520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f32521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3575n[] f32522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f32523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Choreographer f32525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ChoreographerFrameCallbackC3570i f32526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f32527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LifecycleOwner f32528i;
    public C3572k j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f32514l = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rb.c f32516n = new Rb.c(26);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Z5.e f32517o = new Z5.e(26);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ReferenceQueue f32518p = new ReferenceQueue();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final R5.m f32519q = new R5.m(1);

    public AbstractC3574m(View view, int i7, Object obj) {
        if (obj != null) {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
        this.f32520a = new p(this, 23);
        this.f32521b = false;
        this.f32522c = new C3575n[i7];
        this.f32523d = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f32515m) {
            this.f32525f = Choreographer.getInstance();
            this.f32526g = new ChoreographerFrameCallbackC3570i(this, 0);
        } else {
            this.f32526g = null;
            this.f32527h = new Handler(Looper.myLooper());
        }
    }

    public static AbstractC3574m a(View view, int i7, Object obj) {
        if (obj == null) {
            return AbstractC3565d.f32501a.b(i7, view);
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(android.view.View r5, java.lang.Object[] r6, android.util.SparseIntArray r7, boolean r8) {
        /*
            r0 = 0
            if (r5 == 0) goto Ld
            r1 = 2131296556(0x7f09012c, float:1.8211032E38)
            java.lang.Object r1 = r5.getTag(r1)
            h0.m r1 = (h0.AbstractC3574m) r1
            goto Le
        Ld:
            r1 = r0
        Le:
            if (r1 == 0) goto L11
            return
        L11:
            java.lang.Object r1 = r5.getTag()
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L1c
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
        L1c:
            r1 = 0
            if (r8 == 0) goto L65
            if (r0 == 0) goto L65
            java.lang.String r8 = "layout"
            boolean r8 = r0.startsWith(r8)
            if (r8 == 0) goto L65
            r8 = 95
            int r8 = r0.lastIndexOf(r8)
            if (r8 <= 0) goto L8b
            int r8 = r8 + 1
            int r2 = r0.length()
            if (r2 != r8) goto L3a
            goto L8b
        L3a:
            r3 = r8
        L3b:
            if (r3 >= r2) goto L4b
            char r4 = r0.charAt(r3)
            boolean r4 = java.lang.Character.isDigit(r4)
            if (r4 != 0) goto L48
            goto L8b
        L48:
            int r3 = r3 + 1
            goto L3b
        L4b:
            int r2 = r0.length()
            r3 = r1
        L50:
            if (r8 >= r2) goto L5e
            int r3 = r3 * 10
            char r4 = r0.charAt(r8)
            int r4 = r4 + (-48)
            int r3 = r3 + r4
            int r8 = r8 + 1
            goto L50
        L5e:
            r8 = r6[r3]
            if (r8 != 0) goto La0
            r6[r3] = r5
            goto La0
        L65:
            if (r0 == 0) goto L8b
            java.lang.String r8 = "binding_"
            boolean r8 = r0.startsWith(r8)
            if (r8 == 0) goto L8b
            int r8 = r0.length()
            r2 = 8
            r3 = r1
        L76:
            if (r2 >= r8) goto L84
            int r3 = r3 * 10
            char r4 = r0.charAt(r2)
            int r4 = r4 + (-48)
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L76
        L84:
            r8 = r6[r3]
            if (r8 != 0) goto La0
            r6[r3] = r5
            goto La0
        L8b:
            int r8 = r5.getId()
            if (r8 <= 0) goto La0
            if (r7 == 0) goto La0
            r0 = -1
            int r8 = r7.get(r8, r0)
            if (r8 < 0) goto La0
            r0 = r6[r8]
            if (r0 != 0) goto La0
            r6[r8] = r5
        La0:
            boolean r8 = r5 instanceof android.view.ViewGroup
            if (r8 == 0) goto Lb7
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            int r8 = r5.getChildCount()
            r0 = r1
        Lab:
            if (r0 >= r8) goto Lb7
            android.view.View r2 = r5.getChildAt(r0)
            e(r2, r6, r7, r1)
            int r0 = r0 + 1
            goto Lab
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.AbstractC3574m.e(android.view.View, java.lang.Object[], android.util.SparseIntArray, boolean):void");
    }

    public static Object[] f(View view, int i7, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i7];
        e(view, objArr, sparseIntArray, true);
        return objArr;
    }

    public static int j(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean r(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void A(int i7, AbstractC3562a abstractC3562a) {
        if (abstractC3562a == null) {
            C3575n c3575n = this.f32522c[i7];
            if (c3575n != null) {
                c3575n.a();
                return;
            }
            return;
        }
        C3575n c3575n2 = this.f32522c[i7];
        Rb.c cVar = f32516n;
        if (c3575n2 == null) {
            h(i7, abstractC3562a, cVar);
        } else {
            if (c3575n2.f32531c == abstractC3562a) {
                return;
            }
            c3575n2.a();
            h(i7, abstractC3562a, cVar);
        }
    }

    public abstract void b();

    public final void c() {
        if (this.f32524e) {
            i();
        } else if (d()) {
            this.f32524e = true;
            b();
            this.f32524e = false;
        }
    }

    public abstract boolean d();

    public abstract boolean g(int i7, int i9, Object obj);

    public final void h(int i7, Object obj, InterfaceC3563b interfaceC3563b) {
        if (obj == null) {
            return;
        }
        C3575n[] c3575nArr = this.f32522c;
        C3575n c3575nJ = c3575nArr[i7];
        if (c3575nJ == null) {
            c3575nJ = interfaceC3563b.j(this, i7, f32518p);
            c3575nArr[i7] = c3575nJ;
            LifecycleOwner lifecycleOwner = this.f32528i;
            if (lifecycleOwner != null) {
                c3575nJ.f32529a.a(lifecycleOwner);
            }
        }
        c3575nJ.a();
        c3575nJ.f32531c = obj;
        c3575nJ.f32529a.c(obj);
    }

    public final void i() {
        LifecycleOwner lifecycleOwner = this.f32528i;
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f32521b) {
                        return;
                    }
                    this.f32521b = true;
                    if (f32515m) {
                        this.f32525f.postFrameCallback(this.f32526g);
                    } else {
                        this.f32527h.post(this.f32520a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void t(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        LifecycleOwner lifecycleOwner2 = this.f32528i;
        if (lifecycleOwner2 == lifecycleOwner) {
            return;
        }
        if (lifecycleOwner2 != null) {
            lifecycleOwner2.getLifecycle().removeObserver(this.j);
        }
        this.f32528i = lifecycleOwner;
        if (lifecycleOwner != null) {
            if (this.j == null) {
                this.j = new C3572k(this);
            }
            lifecycleOwner.getLifecycle().addObserver(this.j);
        }
        for (C3575n c3575n : this.f32522c) {
            if (c3575n != null) {
                c3575n.f32529a.a(lifecycleOwner);
            }
        }
    }

    public final void v(View view) {
        view.setTag(R.id.dataBinding, this);
    }

    public abstract boolean x(int i7, Object obj);

    public final void y() {
        for (C3575n c3575n : this.f32522c) {
            if (c3575n != null) {
                c3575n.a();
            }
        }
    }

    public final void z(int i7, LiveData liveData) {
        this.k = true;
        try {
            Z5.e eVar = f32517o;
            if (liveData == null) {
                C3575n c3575n = this.f32522c[i7];
                if (c3575n != null) {
                    c3575n.a();
                }
            } else {
                C3575n c3575n2 = this.f32522c[i7];
                if (c3575n2 == null) {
                    h(i7, liveData, eVar);
                } else if (c3575n2.f32531c != liveData) {
                    c3575n2.a();
                    h(i7, liveData, eVar);
                }
            }
        } finally {
            this.k = false;
        }
    }
}
