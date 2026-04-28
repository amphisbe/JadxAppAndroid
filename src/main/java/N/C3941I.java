package n;

import m.InterfaceC3873D;

/* JADX INFO: renamed from: n.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3941I extends AbstractViewOnTouchListenerC4003z0 {
    public final /* synthetic */ C3948P j;
    public final /* synthetic */ C3951T k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3941I(C3951T c3951t, C3951T c3951t2, C3948P c3948p) {
        super(c3951t2);
        this.k = c3951t;
        this.j = c3948p;
    }

    @Override // n.AbstractViewOnTouchListenerC4003z0
    public final InterfaceC3873D b() {
        return this.j;
    }

    @Override // n.AbstractViewOnTouchListenerC4003z0
    public final boolean c() {
        C3951T c3951t = this.k;
        if (c3951t.getInternalPopup().b()) {
            return true;
        }
        c3951t.f34649f.j(AbstractC3943K.b(c3951t), AbstractC3943K.a(c3951t));
        return true;
    }
}
