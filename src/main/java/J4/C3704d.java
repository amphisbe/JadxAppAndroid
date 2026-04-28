package j4;

import com.example.shortsky.modules.firefly.FireFlyH5Activity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3704d extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FireFlyH5Activity f33415f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3704d(FireFlyH5Activity fireFlyH5Activity, int i7) {
        super(0);
        this.f33414e = i7;
        this.f33415f = fireFlyH5Activity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f33414e) {
            case 0:
                return this.f33415f.getViewModelStore();
            default:
                return this.f33415f.getDefaultViewModelCreationExtras();
        }
    }
}
