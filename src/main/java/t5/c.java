package T5;

import android.window.OnBackInvokedCallback;
import i.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7588b;

    public /* synthetic */ c(Object obj, int i7) {
        this.f7587a = i7;
        this.f7588b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f7587a) {
            case 0:
                ((b) this.f7588b).c();
                break;
            case 1:
                W9.a onBackInvoked = (W9.a) this.f7588b;
                Intrinsics.checkNotNullParameter(onBackInvoked, "$onBackInvoked");
                onBackInvoked.invoke();
                break;
            case 2:
                ((v) this.f7588b).E();
                break;
            default:
                ((Runnable) this.f7588b).run();
                break;
        }
    }
}
