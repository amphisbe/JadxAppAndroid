package I5;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f4053a;

    public k(m mVar) {
        this.f4053a = mVar;
    }

    @Override // I5.d
    public final void b(View view) {
    }

    @Override // I5.d
    public final void c(int i7, View view) {
        if (i7 == 5) {
            this.f4053a.cancel();
        }
    }
}
