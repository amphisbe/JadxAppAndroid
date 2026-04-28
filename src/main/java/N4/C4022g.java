package n4;

import com.example.shortsky.modules.hd.HdActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4022g extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HdActivity f34904e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4022g(HdActivity hdActivity) {
        super(0);
        this.f34904e = hdActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f34904e.getDefaultViewModelProviderFactory();
    }
}
