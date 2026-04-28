package w4;

import com.example.shortsky.modules.point.PointRaceActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PointRaceActivity f38490f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(PointRaceActivity pointRaceActivity, int i7) {
        super(0);
        this.f38489e = i7;
        this.f38490f = pointRaceActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38489e) {
            case 0:
                return this.f38490f.getViewModelStore();
            default:
                return this.f38490f.getDefaultViewModelCreationExtras();
        }
    }
}
