package w4;

import com.example.shortsky.modules.point.PointRaceActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PointRaceActivity f38488e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(PointRaceActivity pointRaceActivity) {
        super(0);
        this.f38488e = pointRaceActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f38488e.getDefaultViewModelProviderFactory();
    }
}
