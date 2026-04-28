package m;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import l.InterfaceC3834c;

/* JADX INFO: renamed from: m.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3892q extends FrameLayout implements InterfaceC3834c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f34423a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3892q(View view) {
        super(view.getContext());
        this.f34423a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // l.InterfaceC3834c
    public final void b() {
        this.f34423a.onActionViewExpanded();
    }

    @Override // l.InterfaceC3834c
    public final void e() {
        this.f34423a.onActionViewCollapsed();
    }
}
