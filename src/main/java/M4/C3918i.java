package m4;

import com.example.shortsky.modules.h5.H5Activity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m4.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3918i extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H5Activity f34495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3918i(H5Activity h5Activity) {
        super(0);
        this.f34495e = h5Activity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f34495e.getDefaultViewModelProviderFactory();
    }
}
