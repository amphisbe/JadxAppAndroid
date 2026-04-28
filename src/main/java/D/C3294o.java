package d;

import M.C0580o;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.view.SavedStateViewModelFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: d.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3294o extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f30916f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3294o(AbstractActivityC3295p abstractActivityC3295p, int i7) {
        super(0);
        this.f30915e = i7;
        this.f30916f = abstractActivityC3295p;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f30915e) {
            case 0:
                AbstractActivityC3295p abstractActivityC3295p = this.f30916f;
                return new SavedStateViewModelFactory(abstractActivityC3295p.getApplication(), abstractActivityC3295p, abstractActivityC3295p.getIntent() != null ? abstractActivityC3295p.getIntent().getExtras() : null);
            case 1:
                this.f30916f.reportFullyDrawn();
                return J9.A.f4453a;
            case 2:
                AbstractActivityC3295p abstractActivityC3295p2 = this.f30916f;
                return new r(abstractActivityC3295p2.reportFullyDrawnExecutor, new C3294o(abstractActivityC3295p2, 1));
            default:
                AbstractActivityC3295p abstractActivityC3295p3 = this.f30916f;
                z zVar = new z(new RunnableC3283d(abstractActivityC3295p3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                        abstractActivityC3295p3.getLifecycle().addObserver(new C0580o(2, zVar, abstractActivityC3295p3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new com.vungle.ads.internal.b(7, abstractActivityC3295p3, zVar));
                    }
                }
                return zVar;
        }
    }
}
