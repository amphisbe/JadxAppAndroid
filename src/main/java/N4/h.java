package n4;

import com.example.shortsky.modules.hd.HdActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f34905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HdActivity f34906f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(HdActivity hdActivity, int i7) {
        super(0);
        this.f34905e = i7;
        this.f34906f = hdActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f34905e) {
            case 0:
                return this.f34906f.getViewModelStore();
            default:
                return this.f34906f.getDefaultViewModelCreationExtras();
        }
    }
}
