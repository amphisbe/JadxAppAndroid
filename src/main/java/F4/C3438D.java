package f4;

import androidx.view.HasDefaultViewModelProviderFactory;
import androidx.view.ViewModelStoreOwner;
import androidx.view.viewmodel.CreationExtras;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f4.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3438D extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31799e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3438D(J9.g gVar) {
        super(0);
        this.f31799e = gVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // W9.a
    public final Object invoke() {
        ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) this.f31799e.getValue();
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwner : null;
        return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
    }
}
