package f4;

import com.example.shortsky.modules.drama.DramaPlayActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f31892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31893f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(DramaPlayActivity dramaPlayActivity, int i7) {
        super(0);
        this.f31892e = i7;
        this.f31893f = dramaPlayActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31892e) {
            case 0:
                return this.f31893f.getViewModelStore();
            default:
                return this.f31893f.getDefaultViewModelCreationExtras();
        }
    }
}
