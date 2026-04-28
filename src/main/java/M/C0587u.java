package M;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: M.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0587u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f5562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f5563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f5564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f5566e;

    public C0587u(ViewGroup viewGroup) {
        this.f5564c = viewGroup;
    }

    public final boolean a(float f5, float f10, boolean z3) {
        ViewParent viewParentE;
        if (!this.f5565d || (viewParentE = e(0)) == null) {
            return false;
        }
        try {
            return AbstractC0577m0.a(viewParentE, this.f5564c, f5, f10, z3);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedFling", e2);
            return false;
        }
    }

    public final boolean b(float f5, float f10) {
        ViewParent viewParentE;
        if (!this.f5565d || (viewParentE = e(0)) == null) {
            return false;
        }
        try {
            return AbstractC0577m0.b(viewParentE, this.f5564c, f5, f10);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreFling", e2);
            return false;
        }
    }

    public final boolean c(int i7, int i9, int[] iArr, int[] iArr2, int i10) {
        ViewParent viewParentE;
        int i11;
        int i12;
        int[] iArr3;
        if (!this.f5565d || (viewParentE = e(i10)) == null) {
            return false;
        }
        if (i7 == 0 && i9 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f5564c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i11 = iArr2[0];
            i12 = iArr2[1];
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (iArr == null) {
            if (this.f5566e == null) {
                this.f5566e = new int[2];
            }
            iArr3 = this.f5566e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentE instanceof InterfaceC0588v) {
            ((InterfaceC0588v) viewParentE).c(viewGroup, i7, i9, iArr3, i10);
        } else if (i10 == 0) {
            try {
                AbstractC0577m0.c(viewParentE, viewGroup, i7, i9, iArr3);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreScroll", e2);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i11;
            iArr2[1] = iArr2[1] - i12;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final boolean d(int i7, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        ViewParent viewParentE;
        int i13;
        int i14;
        int[] iArr3;
        if (!this.f5565d || (viewParentE = e(i12)) == null) {
            return false;
        }
        if (i7 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        ViewGroup viewGroup = this.f5564c;
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            i13 = iArr[0];
            i14 = iArr[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr2 == null) {
            if (this.f5566e == null) {
                this.f5566e = new int[2];
            }
            int[] iArr4 = this.f5566e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        if (viewParentE instanceof InterfaceC0589w) {
            ((InterfaceC0589w) viewParentE).d(viewGroup, i7, i9, i10, i11, i12, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i10;
            iArr3[1] = iArr3[1] + i11;
            if (viewParentE instanceof InterfaceC0588v) {
                ((InterfaceC0588v) viewParentE).e(viewGroup, i7, i9, i10, i11, i12);
            } else if (i12 == 0) {
                try {
                    AbstractC0577m0.d(viewParentE, viewGroup, i7, i9, i10, i11);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedScroll", e2);
                }
            }
        }
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i13;
            iArr[1] = iArr[1] - i14;
        }
        return true;
    }

    public final ViewParent e(int i7) {
        if (i7 == 0) {
            return this.f5562a;
        }
        if (i7 != 1) {
            return null;
        }
        return this.f5563b;
    }

    public final boolean f(int i7) {
        return e(i7) != null;
    }

    public final void g(boolean z3) {
        if (this.f5565d) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            S.z(this.f5564c);
        }
        this.f5565d = z3;
    }

    public final boolean h(int i7, int i9) {
        boolean zF;
        if (f(i9)) {
            return true;
        }
        if (this.f5565d) {
            ViewGroup viewGroup = this.f5564c;
            View view = viewGroup;
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                boolean z3 = parent instanceof InterfaceC0588v;
                if (z3) {
                    zF = ((InterfaceC0588v) parent).f(view, viewGroup, i7, i9);
                } else if (i9 == 0) {
                    try {
                        zF = AbstractC0577m0.f(parent, view, viewGroup, i7);
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e2);
                        zF = false;
                    }
                } else {
                    zF = false;
                }
                if (zF) {
                    if (i9 == 0) {
                        this.f5562a = parent;
                    } else if (i9 == 1) {
                        this.f5563b = parent;
                    }
                    if (z3) {
                        ((InterfaceC0588v) parent).b(view, viewGroup, i7, i9);
                    } else if (i9 == 0) {
                        try {
                            AbstractC0577m0.e(parent, view, viewGroup, i7);
                        } catch (AbstractMethodError e10) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e10);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    public final void i(int i7) {
        ViewParent viewParentE = e(i7);
        if (viewParentE != null) {
            boolean z3 = viewParentE instanceof InterfaceC0588v;
            ViewGroup viewGroup = this.f5564c;
            if (z3) {
                ((InterfaceC0588v) viewParentE).a(i7, viewGroup);
            } else if (i7 == 0) {
                try {
                    AbstractC0577m0.g(viewParentE, viewGroup);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onStopNestedScroll", e2);
                }
            }
            if (i7 == 0) {
                this.f5562a = null;
            } else {
                if (i7 != 1) {
                    return;
                }
                this.f5563b = null;
            }
        }
    }
}
