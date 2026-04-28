package v4;

import com.example.shortsky.modules.mine.PlayListActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PlayListActivity f38157f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(PlayListActivity playListActivity, int i7) {
        super(0);
        this.f38156e = i7;
        this.f38157f = playListActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38156e) {
            case 0:
                return this.f38157f.getViewModelStore();
            default:
                return this.f38157f.getDefaultViewModelCreationExtras();
        }
    }
}
