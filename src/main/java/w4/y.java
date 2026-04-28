package w4;

import com.example.shortsky.modules.point.PointTaskActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PointTaskActivity f38543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(PointTaskActivity pointTaskActivity) {
        super(0);
        this.f38543e = pointTaskActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f38543e.getDefaultViewModelProviderFactory();
    }
}
