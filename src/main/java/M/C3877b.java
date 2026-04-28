package m;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import n.AbstractViewOnTouchListenerC4003z0;
import n.C3960e;
import n.C3962f;
import n.C3966h;
import n.C3968i;

/* JADX INFO: renamed from: m.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3877b extends AbstractViewOnTouchListenerC4003z0 {
    public final /* synthetic */ int j = 0;
    public final /* synthetic */ View k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3877b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.k = actionMenuItemView;
    }

    @Override // n.AbstractViewOnTouchListenerC4003z0
    public final InterfaceC3873D b() {
        C3960e c3960e;
        switch (this.j) {
            case 0:
                AbstractC3878c abstractC3878c = ((ActionMenuItemView) this.k).f9212g;
                if (abstractC3878c == null || (c3960e = ((C3962f) abstractC3878c).f34714a.f34737t) == null) {
                    return null;
                }
                return c3960e.a();
            default:
                C3960e c3960e2 = ((C3966h) this.k).f34719v.f34736s;
                if (c3960e2 == null) {
                    return null;
                }
                return c3960e2.a();
        }
    }

    @Override // n.AbstractViewOnTouchListenerC4003z0
    public final boolean c() {
        InterfaceC3873D interfaceC3873DB;
        switch (this.j) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.k;
                InterfaceC3887l interfaceC3887l = actionMenuItemView.f9210e;
                return interfaceC3887l != null && interfaceC3887l.a(actionMenuItemView.f9207b) && (interfaceC3873DB = b()) != null && interfaceC3873DB.b();
            default:
                ((C3966h) this.k).f34719v.l();
                return true;
        }
    }

    @Override // n.AbstractViewOnTouchListenerC4003z0
    public boolean d() {
        switch (this.j) {
            case 1:
                C3968i c3968i = ((C3966h) this.k).f34719v;
                if (c3968i.f34738u != null) {
                    return false;
                }
                c3968i.j();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3877b(C3966h c3966h, C3966h c3966h2) {
        super(c3966h2);
        this.k = c3966h;
    }
}
