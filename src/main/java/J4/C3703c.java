package j4;

import com.example.shortsky.modules.firefly.FireFlyH5Activity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3703c extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FireFlyH5Activity f33413e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3703c(FireFlyH5Activity fireFlyH5Activity) {
        super(0);
        this.f33413e = fireFlyH5Activity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f33413e.getDefaultViewModelProviderFactory();
    }
}
