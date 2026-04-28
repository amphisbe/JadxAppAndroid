package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import androidx.view.LifecycleOwner;
import androidx.view.Observer;

/* JADX INFO: renamed from: androidx.fragment.app.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0784w implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0786y f10176a;

    public C0784w(DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y) {
        this.f10176a = dialogInterfaceOnCancelListenerC0786y;
    }

    @Override // androidx.view.Observer
    public final void onChanged(Object obj) {
        if (((LifecycleOwner) obj) != null) {
            DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y = this.f10176a;
            if (dialogInterfaceOnCancelListenerC0786y.mShowsDialog) {
                View viewRequireView = dialogInterfaceOnCancelListenerC0786y.requireView();
                if (viewRequireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if (dialogInterfaceOnCancelListenerC0786y.mDialog != null) {
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + dialogInterfaceOnCancelListenerC0786y.mDialog);
                    }
                    dialogInterfaceOnCancelListenerC0786y.mDialog.setContentView(viewRequireView);
                }
            }
        }
    }
}
