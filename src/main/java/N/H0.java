package n;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import m.InterfaceC3873D;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public class H0 implements InterfaceC3873D {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Method f34581A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Method f34582B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f34584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3997w0 f34585c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34589g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34591i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Lb.a f34594n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f34595o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f34596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f34597q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f34602v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Rect f34604x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f34605y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C3934B f34606z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34586d = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34587e = -2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34590h = 1002;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34592l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f34593m = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final E0 f34598r = new E0(this, 1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final G0 f34599s = new G0(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final F0 f34600t = new F0(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final E0 f34601u = new E0(this, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f34603w = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f34581A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f34582B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public H0(Context context, AttributeSet attributeSet, int i7) {
        int resourceId;
        this.f34583a = context;
        this.f34602v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.a.f32489o, i7, 0);
        this.f34588f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f34589g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f34591i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C3934B c3934b = new C3934B(context, attributeSet, i7, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, h.a.f32493s, i7, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            S.l.c(c3934b, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c3934b.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : AbstractC4550a.o(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f34606z = c3934b;
        c3934b.setInputMethodMode(1);
    }

    public final int a() {
        return this.f34588f;
    }

    @Override // m.InterfaceC3873D
    public final boolean b() {
        return this.f34606z.isShowing();
    }

    public final void d(int i7) {
        this.f34588f = i7;
    }

    @Override // m.InterfaceC3873D
    public final void dismiss() {
        C3934B c3934b = this.f34606z;
        c3934b.dismiss();
        c3934b.setContentView(null);
        this.f34585c = null;
        this.f34602v.removeCallbacks(this.f34598r);
    }

    public final Drawable f() {
        return this.f34606z.getBackground();
    }

    public final void h(int i7) {
        this.f34589g = i7;
        this.f34591i = true;
    }

    public final int k() {
        if (this.f34591i) {
            return this.f34589g;
        }
        return 0;
    }

    public void l(ListAdapter listAdapter) {
        Lb.a aVar = this.f34594n;
        if (aVar == null) {
            this.f34594n = new Lb.a(this, 3);
        } else {
            ListAdapter listAdapter2 = this.f34584b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(aVar);
            }
        }
        this.f34584b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f34594n);
        }
        C3997w0 c3997w0 = this.f34585c;
        if (c3997w0 != null) {
            c3997w0.setAdapter(this.f34584b);
        }
    }

    @Override // m.InterfaceC3873D
    public final C3997w0 m() {
        return this.f34585c;
    }

    public final void n(Drawable drawable) {
        this.f34606z.setBackgroundDrawable(drawable);
    }

    public C3997w0 o(Context context, boolean z3) {
        return new C3997w0(context, z3);
    }

    public final void p(int i7) {
        Drawable background = this.f34606z.getBackground();
        if (background == null) {
            this.f34587e = i7;
            return;
        }
        Rect rect = this.f34603w;
        background.getPadding(rect);
        this.f34587e = rect.left + rect.right + i7;
    }

    @Override // m.InterfaceC3873D
    public final void show() {
        int i7;
        int paddingBottom;
        C3997w0 c3997w0;
        C3997w0 c3997w02 = this.f34585c;
        C3934B c3934b = this.f34606z;
        Context context = this.f34583a;
        if (c3997w02 == null) {
            C3997w0 c3997w0O = o(context, !this.f34605y);
            this.f34585c = c3997w0O;
            c3997w0O.setAdapter(this.f34584b);
            this.f34585c.setOnItemClickListener(this.f34596p);
            this.f34585c.setFocusable(true);
            this.f34585c.setFocusableInTouchMode(true);
            this.f34585c.setOnItemSelectedListener(new B0(this, 0));
            this.f34585c.setOnScrollListener(this.f34600t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f34597q;
            if (onItemSelectedListener != null) {
                this.f34585c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c3934b.setContentView(this.f34585c);
        }
        Drawable background = c3934b.getBackground();
        Rect rect = this.f34603w;
        if (background != null) {
            background.getPadding(rect);
            int i9 = rect.top;
            i7 = rect.bottom + i9;
            if (!this.f34591i) {
                this.f34589g = -i9;
            }
        } else {
            rect.setEmpty();
            i7 = 0;
        }
        int iA = C0.a(c3934b, this.f34595o, this.f34589g, c3934b.getInputMethodMode() == 2);
        int i10 = this.f34586d;
        if (i10 == -1) {
            paddingBottom = iA + i7;
        } else {
            int i11 = this.f34587e;
            int iA2 = this.f34585c.a(i11 != -2 ? i11 != -1 ? View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f34585c.getPaddingBottom() + this.f34585c.getPaddingTop() + i7 : 0);
        }
        boolean z3 = this.f34606z.getInputMethodMode() == 2;
        S.l.d(c3934b, this.f34590h);
        if (c3934b.isShowing()) {
            View view = this.f34595o;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (view.isAttachedToWindow()) {
                int width = this.f34587e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f34595o.getWidth();
                }
                if (i10 == -1) {
                    i10 = z3 ? paddingBottom : -1;
                    if (z3) {
                        c3934b.setWidth(this.f34587e == -1 ? -1 : 0);
                        c3934b.setHeight(0);
                    } else {
                        c3934b.setWidth(this.f34587e == -1 ? -1 : 0);
                        c3934b.setHeight(-1);
                    }
                } else if (i10 == -2) {
                    i10 = paddingBottom;
                }
                c3934b.setOutsideTouchable(true);
                c3934b.update(this.f34595o, this.f34588f, this.f34589g, width < 0 ? -1 : width, i10 < 0 ? -1 : i10);
                return;
            }
            return;
        }
        int width2 = this.f34587e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f34595o.getWidth();
        }
        if (i10 == -1) {
            i10 = -1;
        } else if (i10 == -2) {
            i10 = paddingBottom;
        }
        c3934b.setWidth(width2);
        c3934b.setHeight(i10);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f34581A;
            if (method != null) {
                try {
                    method.invoke(c3934b, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            D0.b(c3934b, true);
        }
        c3934b.setOutsideTouchable(true);
        c3934b.setTouchInterceptor(this.f34599s);
        if (this.k) {
            S.l.c(c3934b, this.j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f34582B;
            if (method2 != null) {
                try {
                    method2.invoke(c3934b, this.f34604x);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            D0.a(c3934b, this.f34604x);
        }
        c3934b.showAsDropDown(this.f34595o, this.f34588f, this.f34589g, this.f34592l);
        this.f34585c.setSelection(-1);
        if ((!this.f34605y || this.f34585c.isInTouchMode()) && (c3997w0 = this.f34585c) != null) {
            c3997w0.setListSelectionHidden(true);
            c3997w0.requestLayout();
        }
        if (this.f34605y) {
            return;
        }
        this.f34602v.post(this.f34601u);
    }
}
