package m;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import i.C3650d;
import i.DialogInterfaceC3653g;

/* JADX INFO: renamed from: m.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3884i implements InterfaceC3901z, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f34354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f34355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MenuC3888m f34356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f34357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC3900y f34358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3883h f34359f;

    public C3884i(ContextWrapper contextWrapper) {
        this.f34354a = contextWrapper;
        this.f34355b = LayoutInflater.from(contextWrapper);
    }

    @Override // m.InterfaceC3901z
    public final void a(MenuC3888m menuC3888m, boolean z3) {
        InterfaceC3900y interfaceC3900y = this.f34358e;
        if (interfaceC3900y != null) {
            interfaceC3900y.a(menuC3888m, z3);
        }
    }

    @Override // m.InterfaceC3901z
    public final void c(Context context, MenuC3888m menuC3888m) {
        if (this.f34354a != null) {
            this.f34354a = context;
            if (this.f34355b == null) {
                this.f34355b = LayoutInflater.from(context);
            }
        }
        this.f34356c = menuC3888m;
        C3883h c3883h = this.f34359f;
        if (c3883h != null) {
            c3883h.notifyDataSetChanged();
        }
    }

    @Override // m.InterfaceC3901z
    public final void d(InterfaceC3900y interfaceC3900y) {
        throw null;
    }

    @Override // m.InterfaceC3901z
    public final void e() {
        C3883h c3883h = this.f34359f;
        if (c3883h != null) {
            c3883h.notifyDataSetChanged();
        }
    }

    @Override // m.InterfaceC3901z
    public final boolean f(C3890o c3890o) {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean g(C3890o c3890o) {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean h() {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean i(SubMenuC3875F subMenuC3875F) {
        if (!subMenuC3875F.hasVisibleItems()) {
            return false;
        }
        DialogInterfaceOnKeyListenerC3889n dialogInterfaceOnKeyListenerC3889n = new DialogInterfaceOnKeyListenerC3889n();
        dialogInterfaceOnKeyListenerC3889n.f34389a = subMenuC3875F;
        Context context = subMenuC3875F.f34367a;
        A0.o oVar = new A0.o(context);
        C3650d c3650d = (C3650d) oVar.f53c;
        C3884i c3884i = new C3884i(c3650d.f33004a);
        dialogInterfaceOnKeyListenerC3889n.f34391c = c3884i;
        c3884i.f34358e = dialogInterfaceOnKeyListenerC3889n;
        subMenuC3875F.b(c3884i, context);
        C3884i c3884i2 = dialogInterfaceOnKeyListenerC3889n.f34391c;
        if (c3884i2.f34359f == null) {
            c3884i2.f34359f = new C3883h(c3884i2);
        }
        c3650d.f33015n = c3884i2.f34359f;
        c3650d.f33016o = dialogInterfaceOnKeyListenerC3889n;
        View view = subMenuC3875F.f34379o;
        if (view != null) {
            c3650d.f33008e = view;
        } else {
            c3650d.f33006c = subMenuC3875F.f34378n;
            c3650d.f33007d = subMenuC3875F.f34377m;
        }
        c3650d.f33013l = dialogInterfaceOnKeyListenerC3889n;
        DialogInterfaceC3653g dialogInterfaceC3653gI = oVar.i();
        dialogInterfaceOnKeyListenerC3889n.f34390b = dialogInterfaceC3653gI;
        dialogInterfaceC3653gI.setOnDismissListener(dialogInterfaceOnKeyListenerC3889n);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC3889n.f34390b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnKeyListenerC3889n.f34390b.show();
        InterfaceC3900y interfaceC3900y = this.f34358e;
        if (interfaceC3900y == null) {
            return true;
        }
        interfaceC3900y.g(subMenuC3875F);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        this.f34356c.q(this.f34359f.getItem(i7), this, 0);
    }
}
