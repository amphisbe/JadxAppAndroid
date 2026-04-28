package n;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import d4.C3303a;
import java.lang.reflect.Method;
import m.C3890o;
import m.MenuC3888m;

/* JADX INFO: loaded from: classes.dex */
public final class N0 extends H0 implements I0 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Method f34617D;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C3303a f34618C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f34617D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // n.I0
    public final void c(MenuC3888m menuC3888m, C3890o c3890o) {
        C3303a c3303a = this.f34618C;
        if (c3303a != null) {
            c3303a.c(menuC3888m, c3890o);
        }
    }

    @Override // n.H0
    public final C3997w0 o(Context context, boolean z3) {
        M0 m02 = new M0(context, z3);
        m02.setHoverListener(this);
        return m02;
    }

    @Override // n.I0
    public final void q(MenuC3888m menuC3888m, C3890o c3890o) {
        C3303a c3303a = this.f34618C;
        if (c3303a != null) {
            c3303a.q(menuC3888m, c3890o);
        }
    }
}
