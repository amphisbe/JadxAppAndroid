package k4;

import J9.A;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f33820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33822d;

    public /* synthetic */ m(w wVar, int i7, String str, int i9) {
        this.f33819a = i9;
        this.f33820b = wVar;
        this.f33821c = i7;
        this.f33822d = str;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        t8.f view = (t8.f) obj;
        switch (this.f33819a) {
            case 0:
                w this$0 = this.f33820b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String email = this.f33822d;
                Intrinsics.checkNotNullParameter(email, "$email");
                Intrinsics.checkNotNullParameter(view, "view");
                view.c();
                com.facebook.appevents.g.v(this$0, new r(this$0, this.f33821c, email, null, 1));
                break;
            case 1:
                w this$02 = this.f33820b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                String email2 = this.f33822d;
                Intrinsics.checkNotNullParameter(email2, "$email");
                Intrinsics.checkNotNullParameter(view, "view");
                view.c();
                com.facebook.appevents.g.v(this$02, new r(this$02, this.f33821c, email2, null, 0));
                break;
            default:
                w this$03 = this.f33820b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                String email3 = this.f33822d;
                Intrinsics.checkNotNullParameter(email3, "$email");
                Intrinsics.checkNotNullParameter(view, "view");
                view.c();
                com.facebook.appevents.g.v(this$03, new r(this$03, this.f33821c, email3, null, 2));
                break;
        }
        return A.f4453a;
    }
}
