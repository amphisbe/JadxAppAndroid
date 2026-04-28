package S3;

import J9.A;
import W9.l;
import kotlin.jvm.internal.Intrinsics;
import r8.C4352a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f7252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f7253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f7254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f7255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f7256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f7257g;

    public /* synthetic */ a(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, int i7) {
        this.f7251a = i7;
        this.f7252b = lVar;
        this.f7253c = lVar2;
        this.f7254d = lVar3;
        this.f7255e = lVar4;
        this.f7256f = lVar5;
        this.f7257g = lVar6;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        C4352a build = (C4352a) obj;
        switch (this.f7251a) {
            case 0:
                l onCreate = this.f7252b;
                Intrinsics.checkNotNullParameter(onCreate, "$onCreate");
                l beforeShow = this.f7253c;
                Intrinsics.checkNotNullParameter(beforeShow, "$beforeShow");
                l onShow = this.f7254d;
                Intrinsics.checkNotNullParameter(onShow, "$onShow");
                l onDismiss = this.f7255e;
                Intrinsics.checkNotNullParameter(onDismiss, "$onDismiss");
                l beforeDismiss = this.f7256f;
                Intrinsics.checkNotNullParameter(beforeDismiss, "$beforeDismiss");
                l onBackPressed = this.f7257g;
                Intrinsics.checkNotNullParameter(onBackPressed, "$onBackPressed");
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.f36975a.f8952g = new b(onCreate, beforeShow, onShow, onDismiss, beforeDismiss, onBackPressed, 0);
                break;
            default:
                l onCreate2 = this.f7252b;
                Intrinsics.checkNotNullParameter(onCreate2, "$onCreate");
                l beforeShow2 = this.f7253c;
                Intrinsics.checkNotNullParameter(beforeShow2, "$beforeShow");
                l onShow2 = this.f7254d;
                Intrinsics.checkNotNullParameter(onShow2, "$onShow");
                l onDismiss2 = this.f7255e;
                Intrinsics.checkNotNullParameter(onDismiss2, "$onDismiss");
                l beforeDismiss2 = this.f7256f;
                Intrinsics.checkNotNullParameter(beforeDismiss2, "$beforeDismiss");
                l onBackPressed2 = this.f7257g;
                Intrinsics.checkNotNullParameter(onBackPressed2, "$onBackPressed");
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.f36975a.f8952g = new b(onCreate2, beforeShow2, onShow2, onDismiss2, beforeDismiss2, onBackPressed2, 1);
                break;
        }
        return A.f4453a;
    }
}
