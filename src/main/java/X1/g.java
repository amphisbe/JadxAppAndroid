package x1;

import android.net.Uri;
import android.view.InputEvent;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.M;
import z1.AbstractC4738a;
import z1.AbstractC4740c;
import z1.C4739b;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4739b f38697a;

    public g(C4739b mMeasurementManager) {
        Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
        this.f38697a = mMeasurementManager;
    }

    @Override // x1.h
    public j6.c b() {
        return com.bumptech.glide.d.i(AbstractC4133C.g(AbstractC4133C.b(M.f35587a), new C4586b(this, null)));
    }

    @Override // x1.h
    public j6.c c(Uri attributionSource, InputEvent inputEvent) {
        Intrinsics.checkNotNullParameter(attributionSource, "attributionSource");
        return com.bumptech.glide.d.i(AbstractC4133C.g(AbstractC4133C.b(M.f35587a), new C4587c(this, attributionSource, inputEvent, null)));
    }

    @Override // x1.h
    public j6.c d(Uri trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return com.bumptech.glide.d.i(AbstractC4133C.g(AbstractC4133C.b(M.f35587a), new C4588d(this, trigger, null)));
    }

    public j6.c e(AbstractC4738a deletionRequest) {
        Intrinsics.checkNotNullParameter(deletionRequest, "deletionRequest");
        return com.bumptech.glide.d.i(AbstractC4133C.g(AbstractC4133C.b(M.f35587a), new C4585a(this, null)));
    }

    public j6.c f(AbstractC4740c request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return com.bumptech.glide.d.i(AbstractC4133C.g(AbstractC4133C.b(M.f35587a), new e(this, null)));
    }

    public j6.c g(z1.d request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return com.bumptech.glide.d.i(AbstractC4133C.g(AbstractC4133C.b(M.f35587a), new f(this, null)));
    }
}
