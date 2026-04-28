package m;

import android.content.Context;
import android.view.ActionProvider;
import android.view.View;

/* JADX INFO: renamed from: m.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ActionProviderVisibilityListenerC3891p implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActionProvider f34420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MenuItemC3895t f34421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Z6.a f34422d;

    public ActionProviderVisibilityListenerC3891p(MenuItemC3895t menuItemC3895t, Context context, ActionProvider actionProvider) {
        this.f34421c = menuItemC3895t;
        this.f34419a = context;
        this.f34420b = actionProvider;
    }

    public final View a(C3890o c3890o) {
        return this.f34420b.onCreateActionView(c3890o);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z3) {
        Z6.a aVar = this.f34422d;
        if (aVar != null) {
            MenuC3888m menuC3888m = ((C3890o) aVar.f8862b).f34406n;
            menuC3888m.f34374h = true;
            menuC3888m.p(true);
        }
    }
}
