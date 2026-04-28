package n;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import i.C3650d;
import i.DialogInterfaceC3653g;

/* JADX INFO: renamed from: n.M, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC3945M implements InterfaceC3950S, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DialogInterfaceC3653g f34607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3946N f34608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f34609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3951T f34610d;

    public DialogInterfaceOnClickListenerC3945M(C3951T c3951t) {
        this.f34610d = c3951t;
    }

    @Override // n.InterfaceC3950S
    public final int a() {
        return 0;
    }

    @Override // n.InterfaceC3950S
    public final boolean b() {
        DialogInterfaceC3653g dialogInterfaceC3653g = this.f34607a;
        if (dialogInterfaceC3653g != null) {
            return dialogInterfaceC3653g.isShowing();
        }
        return false;
    }

    @Override // n.InterfaceC3950S
    public final void d(int i7) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // n.InterfaceC3950S
    public final void dismiss() {
        DialogInterfaceC3653g dialogInterfaceC3653g = this.f34607a;
        if (dialogInterfaceC3653g != null) {
            dialogInterfaceC3653g.dismiss();
            this.f34607a = null;
        }
    }

    @Override // n.InterfaceC3950S
    public final CharSequence e() {
        return this.f34609c;
    }

    @Override // n.InterfaceC3950S
    public final Drawable f() {
        return null;
    }

    @Override // n.InterfaceC3950S
    public final void g(CharSequence charSequence) {
        this.f34609c = charSequence;
    }

    @Override // n.InterfaceC3950S
    public final void h(int i7) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // n.InterfaceC3950S
    public final void i(int i7) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // n.InterfaceC3950S
    public final void j(int i7, int i9) {
        if (this.f34608b == null) {
            return;
        }
        C3951T c3951t = this.f34610d;
        A0.o oVar = new A0.o(c3951t.getPopupContext());
        CharSequence charSequence = this.f34609c;
        C3650d c3650d = (C3650d) oVar.f53c;
        if (charSequence != null) {
            c3650d.f33007d = charSequence;
        }
        C3946N c3946n = this.f34608b;
        int selectedItemPosition = c3951t.getSelectedItemPosition();
        c3650d.f33015n = c3946n;
        c3650d.f33016o = this;
        c3650d.f33019r = selectedItemPosition;
        c3650d.f33018q = true;
        DialogInterfaceC3653g dialogInterfaceC3653gI = oVar.i();
        this.f34607a = dialogInterfaceC3653gI;
        AlertController$RecycleListView alertController$RecycleListView = dialogInterfaceC3653gI.f33050f.f33031f;
        AbstractC3943K.d(alertController$RecycleListView, i7);
        AbstractC3943K.c(alertController$RecycleListView, i9);
        this.f34607a.show();
    }

    @Override // n.InterfaceC3950S
    public final int k() {
        return 0;
    }

    @Override // n.InterfaceC3950S
    public final void l(ListAdapter listAdapter) {
        this.f34608b = (C3946N) listAdapter;
    }

    @Override // n.InterfaceC3950S
    public final void n(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        C3951T c3951t = this.f34610d;
        c3951t.setSelection(i7);
        if (c3951t.getOnItemClickListener() != null) {
            c3951t.performItemClick(null, i7, this.f34608b.getItemId(i7));
        }
        dismiss();
    }
}
