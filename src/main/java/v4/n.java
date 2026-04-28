package v4;

import com.example.shortsky.modules.mine.PlayListActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PlayListActivity f38155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(PlayListActivity playListActivity) {
        super(0);
        this.f38155e = playListActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f38155e.getDefaultViewModelProviderFactory();
    }
}
