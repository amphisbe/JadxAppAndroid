package d6;

import android.view.View;

/* JADX INFO: renamed from: d6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC3316a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f31045b;

    public /* synthetic */ ViewOnFocusChangeListenerC3316a(n nVar, int i7) {
        this.f31044a = i7;
        this.f31045b = nVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z3) {
        switch (this.f31044a) {
            case 0:
                C3319d c3319d = (C3319d) this.f31045b;
                c3319d.t(c3319d.u());
                break;
            default:
                i iVar = (i) this.f31045b;
                iVar.f31067l = z3;
                iVar.q();
                if (!z3) {
                    iVar.t(false);
                    iVar.f31068m = false;
                }
                break;
        }
    }
}
