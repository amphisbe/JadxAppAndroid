package androidx.fragment.app;

import android.content.DialogInterface;

/* JADX INFO: renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0782u implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0786y f10151a;

    public DialogInterfaceOnCancelListenerC0782u(DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y) {
        this.f10151a = dialogInterfaceOnCancelListenerC0786y;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y = this.f10151a;
        if (dialogInterfaceOnCancelListenerC0786y.mDialog != null) {
            dialogInterfaceOnCancelListenerC0786y.onCancel(dialogInterfaceOnCancelListenerC0786y.mDialog);
        }
    }
}
