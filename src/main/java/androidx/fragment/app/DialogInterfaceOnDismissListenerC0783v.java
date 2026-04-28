package androidx.fragment.app;

import android.content.DialogInterface;

/* JADX INFO: renamed from: androidx.fragment.app.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC0783v implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0786y f10161a;

    public DialogInterfaceOnDismissListenerC0783v(DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y) {
        this.f10161a = dialogInterfaceOnCancelListenerC0786y;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y = this.f10161a;
        if (dialogInterfaceOnCancelListenerC0786y.mDialog != null) {
            dialogInterfaceOnCancelListenerC0786y.onDismiss(dialogInterfaceOnCancelListenerC0786y.mDialog);
        }
    }
}
