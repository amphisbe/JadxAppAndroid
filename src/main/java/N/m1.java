package n;

import android.content.Context;
import android.view.View;
import android.view.Window;
import m.C3876a;

/* JADX INFO: loaded from: classes.dex */
public final class m1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3876a f34772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n1 f34773b;

    public m1(n1 n1Var) {
        this.f34773b = n1Var;
        Context context = n1Var.f34780a.getContext();
        CharSequence charSequence = n1Var.f34787h;
        C3876a c3876a = new C3876a();
        c3876a.f34314e = 4096;
        c3876a.f34316g = 4096;
        c3876a.f34319l = null;
        c3876a.f34320m = null;
        c3876a.f34321n = false;
        c3876a.f34322o = false;
        c3876a.f34323p = 16;
        c3876a.f34318i = context;
        c3876a.f34310a = charSequence;
        this.f34772a = c3876a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n1 n1Var = this.f34773b;
        Window.Callback callback = n1Var.k;
        if (callback == null || !n1Var.f34789l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f34772a);
    }
}
