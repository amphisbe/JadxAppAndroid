package n;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes.dex */
public final class n1 implements InterfaceC3983p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f34780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f34782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f34783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f34784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f34785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f34787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f34788i;
    public final CharSequence j;
    public Window.Callback k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f34789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C3968i f34790m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f34791n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f34792o;

    public n1(Toolbar toolbar, boolean z3) {
        Drawable drawable;
        this.f34791n = 0;
        this.f34780a = toolbar;
        this.f34787h = toolbar.getTitle();
        this.f34788i = toolbar.getSubtitle();
        this.f34786g = this.f34787h != null;
        this.f34785f = toolbar.getNavigationIcon();
        a2.f fVarZ = a2.f.z(toolbar.getContext(), null, h.a.f32477a, R.attr.actionBarStyle);
        int i7 = 15;
        this.f34792o = fVarZ.s(15);
        if (z3) {
            TypedArray typedArray = (TypedArray) fVarZ.f9077c;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f34786g = true;
                this.f34787h = text;
                if ((this.f34781b & 8) != 0) {
                    Toolbar toolbar2 = this.f34780a;
                    toolbar2.setTitle(text);
                    if (this.f34786g) {
                        AbstractC0561e0.q(toolbar2.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f34788i = text2;
                if ((this.f34781b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableS = fVarZ.s(20);
            if (drawableS != null) {
                this.f34784e = drawableS;
                c();
            }
            Drawable drawableS2 = fVarZ.s(17);
            if (drawableS2 != null) {
                this.f34783d = drawableS2;
                c();
            }
            if (this.f34785f == null && (drawable = this.f34792o) != null) {
                this.f34785f = drawable;
                int i9 = this.f34781b & 4;
                Toolbar toolbar3 = this.f34780a;
                if (i9 != 0) {
                    toolbar3.setNavigationIcon(drawable);
                } else {
                    toolbar3.setNavigationIcon((Drawable) null);
                }
            }
            a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f34782c;
                if (view != null && (this.f34781b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f34782c = viewInflate;
                if (viewInflate != null && (this.f34781b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                a(this.f34781b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.d();
                toolbar.f9405t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f9397l = resourceId2;
                C3961e0 c3961e0 = toolbar.f9389b;
                if (c3961e0 != null) {
                    c3961e0.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f9398m = resourceId3;
                C3961e0 c3961e02 = toolbar.f9390c;
                if (c3961e02 != null) {
                    c3961e02.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f34792o = toolbar.getNavigationIcon();
            } else {
                i7 = 11;
            }
            this.f34781b = i7;
        }
        fVarZ.B();
        if (R.string.abc_action_bar_up_description != this.f34791n) {
            this.f34791n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i10 = this.f34791n;
                this.j = i10 != 0 ? toolbar.getContext().getString(i10) : null;
                b();
            }
        }
        this.j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new m1(this));
    }

    public final void a(int i7) {
        View view;
        int i9 = this.f34781b ^ i7;
        this.f34781b = i7;
        if (i9 != 0) {
            if ((i9 & 4) != 0) {
                if ((i7 & 4) != 0) {
                    b();
                }
                int i10 = this.f34781b & 4;
                Toolbar toolbar = this.f34780a;
                if (i10 != 0) {
                    Drawable drawable = this.f34785f;
                    if (drawable == null) {
                        drawable = this.f34792o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i9 & 3) != 0) {
                c();
            }
            int i11 = i9 & 8;
            Toolbar toolbar2 = this.f34780a;
            if (i11 != 0) {
                if ((i7 & 8) != 0) {
                    toolbar2.setTitle(this.f34787h);
                    toolbar2.setSubtitle(this.f34788i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i9 & 16) == 0 || (view = this.f34782c) == null) {
                return;
            }
            if ((i7 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f34781b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.j);
            Toolbar toolbar = this.f34780a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f34791n);
            } else {
                toolbar.setNavigationContentDescription(this.j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i7 = this.f34781b;
        if ((i7 & 2) == 0) {
            drawable = null;
        } else if ((i7 & 1) == 0 || (drawable = this.f34784e) == null) {
            drawable = this.f34783d;
        }
        this.f34780a.setLogo(drawable);
    }
}
