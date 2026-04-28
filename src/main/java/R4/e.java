package r4;

import com.example.shortsky.modules.launch.LaunchActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LaunchActivity f36934f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(LaunchActivity launchActivity, int i7) {
        super(0);
        this.f36933e = i7;
        this.f36934f = launchActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f36933e) {
            case 0:
                return this.f36934f.getViewModelStore();
            default:
                return this.f36934f.getDefaultViewModelCreationExtras();
        }
    }
}
