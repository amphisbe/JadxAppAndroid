package F0;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import y0.C4663z;

/* JADX INFO: renamed from: F0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0468o implements A0.k, N.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2832b;

    public /* synthetic */ C0468o(Object obj, int i7) {
        this.f2832b = obj;
        this.f2831a = i7;
    }

    @Override // A0.k
    public void invoke(Object obj) {
        ((y0.M) obj).onMediaItemTransition((C4663z) this.f2832b, this.f2831a);
    }

    @Override // N.t
    public boolean perform(View view, N.l lVar) {
        ((SideSheetBehavior) this.f2832b).w(this.f2831a);
        return true;
    }
}
