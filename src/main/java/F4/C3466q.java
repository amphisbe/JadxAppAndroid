package f4;

import com.example.shortsky.modules.drama.DramaPlayActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f4.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3466q extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31891e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3466q(DramaPlayActivity dramaPlayActivity) {
        super(0);
        this.f31891e = dramaPlayActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f31891e.getDefaultViewModelProviderFactory();
    }
}
