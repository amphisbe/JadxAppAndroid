package z4;

import com.example.shortsky.modules.search.SearchActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f39919e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(SearchActivity searchActivity) {
        super(0);
        this.f39919e = searchActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f39919e.getDefaultViewModelProviderFactory();
    }
}
