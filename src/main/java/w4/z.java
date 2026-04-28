package w4;

import com.example.shortsky.modules.point.PointTaskActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PointTaskActivity f38545f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(PointTaskActivity pointTaskActivity, int i7) {
        super(0);
        this.f38544e = i7;
        this.f38545f = pointTaskActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38544e) {
            case 0:
                return this.f38545f.getViewModelStore();
            default:
                return this.f38545f.getDefaultViewModelCreationExtras();
        }
    }
}
