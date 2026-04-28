package p4;

import android.widget.ImageView;
import b4.R0;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4209g implements E5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y3.a f35984a = Y3.a.f8626c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f35985b;

    public C4209g(m mVar) {
        this.f35985b = mVar;
    }

    @Override // E5.d
    public final void a(AppBarLayout appBarLayout, int i7) {
        Y3.a aVar;
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        if (i7 == 0) {
            Y3.a aVar2 = this.f35984a;
            aVar = Y3.a.f8624a;
            if (aVar2 != aVar) {
                b(aVar);
            }
        } else if (Math.abs(i7) >= appBarLayout.getTotalScrollRange()) {
            Y3.a aVar3 = this.f35984a;
            aVar = Y3.a.f8625b;
            if (aVar3 != aVar) {
                b(aVar);
            }
        } else {
            Y3.a aVar4 = this.f35984a;
            aVar = Y3.a.f8626c;
            if (aVar4 != aVar) {
                b(aVar);
            }
        }
        this.f35984a = aVar;
    }

    public final void b(Y3.a aVar) {
        int i7 = AbstractC4208f.f35983a[aVar.ordinal()];
        m mVar = this.f35985b;
        if (i7 == 1) {
            ImageView dynamicBackground = ((R0) mVar.m()).f10949v;
            Intrinsics.checkNotNullExpressionValue(dynamicBackground, "dynamicBackground");
            dynamicBackground.setVisibility(8);
        } else {
            ImageView dynamicBackground2 = ((R0) mVar.m()).f10949v;
            Intrinsics.checkNotNullExpressionValue(dynamicBackground2, "dynamicBackground");
            dynamicBackground2.setVisibility(0);
        }
    }
}
