package q3;

import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class I extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36193a;

    public /* synthetic */ I() {
        this(0L);
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, H.class)) {
            return new H(this.f36193a);
        }
        throw new IllegalArgumentException(Z1.a.i(modelClass, "Cannot create ").toString());
    }

    public I(long j) {
        this.f36193a = j;
    }
}
