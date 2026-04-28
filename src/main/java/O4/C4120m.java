package o4;

import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o4.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4120m extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SubmitFeedbackActivity f35457f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4120m(SubmitFeedbackActivity submitFeedbackActivity, int i7) {
        super(0);
        this.f35456e = i7;
        this.f35457f = submitFeedbackActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f35456e) {
            case 0:
                return this.f35457f.getViewModelStore();
            default:
                return this.f35457f.getDefaultViewModelCreationExtras();
        }
    }
}
