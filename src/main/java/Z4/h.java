package z4;

import com.example.shortsky.modules.search.SearchActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f39920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f39921f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(SearchActivity searchActivity, int i7) {
        super(0);
        this.f39920e = i7;
        this.f39921f = searchActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f39920e) {
            case 0:
                return this.f39921f.getViewModelStore();
            default:
                return this.f39921f.getDefaultViewModelCreationExtras();
        }
    }
}
