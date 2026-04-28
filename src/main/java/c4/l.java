package C4;

import J9.A;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W9.a f892b;

    public /* synthetic */ l(W9.a aVar, int i7) {
        this.f891a = i7;
        this.f892b = aVar;
    }

    @Override // W9.l
    public final Object invoke(Object it) {
        switch (this.f891a) {
            case 0:
                W9.a onDialogDismiss = this.f892b;
                Intrinsics.checkNotNullParameter(onDialogDismiss, "$onDialogDismiss");
                onDialogDismiss.invoke();
                return A.f4453a;
            case 1:
                W9.a onDialogDismiss2 = this.f892b;
                Intrinsics.checkNotNullParameter(onDialogDismiss2, "$onDialogDismiss");
                onDialogDismiss2.invoke();
                return A.f4453a;
            case 2:
                t8.f it2 = (t8.f) it;
                W9.a onFailedDialogDismiss = this.f892b;
                Intrinsics.checkNotNullParameter(onFailedDialogDismiss, "$onFailedDialogDismiss");
                Intrinsics.checkNotNullParameter(it2, "it");
                it2.c();
                onFailedDialogDismiss.invoke();
                return A.f4453a;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                return this.f892b.invoke();
        }
    }
}
