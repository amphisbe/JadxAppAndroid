package Q8;

import E5.d;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ R8.a f6750a;

    public a(R8.a aVar) {
        this.f6750a = aVar;
    }

    @Override // E5.d
    public final void a(AppBarLayout appBarLayout, int i7) {
        boolean z3 = i7 >= 0;
        boolean z7 = appBarLayout.getTotalScrollRange() + i7 <= 0;
        R8.a aVar = this.f6750a;
        aVar.f7073g = z3;
        aVar.f7074h = z7;
    }
}
