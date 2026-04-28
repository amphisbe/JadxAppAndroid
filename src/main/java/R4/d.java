package r4;

import com.example.shortsky.modules.launch.LaunchActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LaunchActivity f36932e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LaunchActivity launchActivity) {
        super(0);
        this.f36932e = launchActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f36932e.getDefaultViewModelProviderFactory();
    }
}
