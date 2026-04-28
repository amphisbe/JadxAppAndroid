package p3;

import com.chuckerteam.chucker.internal.ui.MainActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35964e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MainActivity mainActivity) {
        super(0);
        this.f35964e = mainActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f35964e.getDefaultViewModelProviderFactory();
    }
}
