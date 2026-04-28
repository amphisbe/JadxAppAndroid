package o4;

import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o4.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4119l extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SubmitFeedbackActivity f35455e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4119l(SubmitFeedbackActivity submitFeedbackActivity) {
        super(0);
        this.f35455e = submitFeedbackActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f35455e.getDefaultViewModelProviderFactory();
    }
}
