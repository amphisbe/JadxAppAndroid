package p3;

import com.chuckerteam.chucker.internal.ui.MainActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35966f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(MainActivity mainActivity, int i7) {
        super(0);
        this.f35965e = i7;
        this.f35966f = mainActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f35965e) {
            case 0:
                return this.f35966f.getViewModelStore();
            default:
                return this.f35966f.getDefaultViewModelCreationExtras();
        }
    }
}
