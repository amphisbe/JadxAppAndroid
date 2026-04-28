package m;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import i.DialogInterfaceC3653g;

/* JADX INFO: renamed from: m.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnKeyListenerC3889n implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC3900y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SubMenuC3875F f34389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DialogInterfaceC3653g f34390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3884i f34391c;

    @Override // m.InterfaceC3900y
    public final void a(MenuC3888m menuC3888m, boolean z3) {
        DialogInterfaceC3653g dialogInterfaceC3653g;
        if ((z3 || menuC3888m == this.f34389a) && (dialogInterfaceC3653g = this.f34390b) != null) {
            dialogInterfaceC3653g.dismiss();
        }
    }

    @Override // m.InterfaceC3900y
    public final boolean g(MenuC3888m menuC3888m) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        C3884i c3884i = this.f34391c;
        if (c3884i.f34359f == null) {
            c3884i.f34359f = new C3883h(c3884i);
        }
        this.f34389a.q(c3884i.f34359f.getItem(i7), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f34391c.a(this.f34389a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i7, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC3875F subMenuC3875F = this.f34389a;
        if (i7 == 82 || i7 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f34390b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f34390b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC3875F.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC3875F.performShortcut(i7, keyEvent, 0);
    }
}
