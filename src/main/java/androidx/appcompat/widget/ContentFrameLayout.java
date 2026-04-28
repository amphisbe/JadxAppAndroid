package androidx.appcompat.widget;

import M.C0581o0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import d4.C3303a;
import i.v;
import m.MenuC3888m;
import n.C3960e;
import n.C3968i;
import n.InterfaceC3979n0;
import n.InterfaceC3981o0;
import n.n1;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TypedValue f9302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TypedValue f9303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f9304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TypedValue f9305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f9306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f9307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f9308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC3979n0 f9309h;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f9308g = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f9306e == null) {
            this.f9306e = new TypedValue();
        }
        return this.f9306e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f9307f == null) {
            this.f9307f = new TypedValue();
        }
        return this.f9307f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f9304c == null) {
            this.f9304c = new TypedValue();
        }
        return this.f9304c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f9305d == null) {
            this.f9305d = new TypedValue();
        }
        return this.f9305d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f9302a == null) {
            this.f9302a = new TypedValue();
        }
        return this.f9302a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f9303b == null) {
            this.f9303b = new TypedValue();
        }
        return this.f9303b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC3979n0 interfaceC3979n0 = this.f9309h;
        if (interfaceC3979n0 != null) {
            interfaceC3979n0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C3968i c3968i;
        super.onDetachedFromWindow();
        InterfaceC3979n0 interfaceC3979n0 = this.f9309h;
        if (interfaceC3979n0 != null) {
            v vVar = (v) ((C3303a) interfaceC3979n0).f31009b;
            InterfaceC3981o0 interfaceC3981o0 = vVar.f33132r;
            if (interfaceC3981o0 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC3981o0;
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((n1) actionBarOverlayLayout.f9266e).f34780a.f9388a;
                if (actionMenuView != null && (c3968i = actionMenuView.f9291t) != null) {
                    c3968i.j();
                    C3960e c3960e = c3968i.f34737t;
                    if (c3960e != null && c3960e.b()) {
                        c3960e.f34440i.dismiss();
                    }
                }
            }
            if (vVar.f33137w != null) {
                vVar.f33126l.getDecorView().removeCallbacks(vVar.f33138x);
                if (vVar.f33137w.isShowing()) {
                    try {
                        vVar.f33137w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                vVar.f33137w = null;
            }
            C0581o0 c0581o0 = vVar.f33139y;
            if (c0581o0 != null) {
                c0581o0.b();
            }
            MenuC3888m menuC3888m = vVar.A(0).f33083h;
            if (menuC3888m != null) {
                menuC3888m.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC3979n0 interfaceC3979n0) {
        this.f9309h = interfaceC3979n0;
    }
}
