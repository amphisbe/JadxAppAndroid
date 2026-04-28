package n;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.formal.shortsky.R;
import m.ViewTreeObserverOnGlobalLayoutListenerC3880e;

/* JADX INFO: renamed from: n.P, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3948P extends H0 implements InterfaceC3950S {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public CharSequence f34621C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public C3946N f34622D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Rect f34623E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f34624F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final /* synthetic */ C3951T f34625G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3948P(C3951T c3951t, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.f34625G = c3951t;
        this.f34623E = new Rect();
        this.f34595o = c3951t;
        this.f34605y = true;
        this.f34606z.setFocusable(true);
        this.f34596p = new d6.r(this, 1);
    }

    @Override // n.InterfaceC3950S
    public final CharSequence e() {
        return this.f34621C;
    }

    @Override // n.InterfaceC3950S
    public final void g(CharSequence charSequence) {
        this.f34621C = charSequence;
    }

    @Override // n.InterfaceC3950S
    public final void i(int i7) {
        this.f34624F = i7;
    }

    @Override // n.InterfaceC3950S
    public final void j(int i7, int i9) {
        ViewTreeObserver viewTreeObserver;
        C3934B c3934b = this.f34606z;
        boolean zIsShowing = c3934b.isShowing();
        r();
        this.f34606z.setInputMethodMode(2);
        show();
        C3997w0 c3997w0 = this.f34585c;
        c3997w0.setChoiceMode(1);
        AbstractC3943K.d(c3997w0, i7);
        AbstractC3943K.c(c3997w0, i9);
        C3951T c3951t = this.f34625G;
        int selectedItemPosition = c3951t.getSelectedItemPosition();
        C3997w0 c3997w02 = this.f34585c;
        if (c3934b.isShowing() && c3997w02 != null) {
            c3997w02.setListSelectionHidden(false);
            c3997w02.setSelection(selectedItemPosition);
            if (c3997w02.getChoiceMode() != 0) {
                c3997w02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = c3951t.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC3880e viewTreeObserverOnGlobalLayoutListenerC3880e = new ViewTreeObserverOnGlobalLayoutListenerC3880e(this, 3);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC3880e);
        this.f34606z.setOnDismissListener(new C3947O(this, viewTreeObserverOnGlobalLayoutListenerC3880e));
    }

    @Override // n.H0, n.InterfaceC3950S
    public final void l(ListAdapter listAdapter) {
        super.l(listAdapter);
        this.f34622D = (C3946N) listAdapter;
    }

    public final void r() {
        int i7;
        C3934B c3934b = this.f34606z;
        Drawable background = c3934b.getBackground();
        C3951T c3951t = this.f34625G;
        if (background != null) {
            background.getPadding(c3951t.f34651h);
            boolean zA = r1.a(c3951t);
            Rect rect = c3951t.f34651h;
            i7 = zA ? rect.right : -rect.left;
        } else {
            Rect rect2 = c3951t.f34651h;
            rect2.right = 0;
            rect2.left = 0;
            i7 = 0;
        }
        int paddingLeft = c3951t.getPaddingLeft();
        int paddingRight = c3951t.getPaddingRight();
        int width = c3951t.getWidth();
        int i9 = c3951t.f34650g;
        if (i9 == -2) {
            int iA = c3951t.a(this.f34622D, c3934b.getBackground());
            int i10 = c3951t.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = c3951t.f34651h;
            int i11 = (i10 - rect3.left) - rect3.right;
            if (iA > i11) {
                iA = i11;
            }
            p(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i9 == -1) {
            p((width - paddingLeft) - paddingRight);
        } else {
            p(i9);
        }
        this.f34588f = r1.a(c3951t) ? (((width - paddingRight) - this.f34587e) - this.f34624F) + i7 : paddingLeft + this.f34624F + i7;
    }
}
