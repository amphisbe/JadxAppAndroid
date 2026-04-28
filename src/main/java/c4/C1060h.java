package c4;

import E4.C0404b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import r8.C4352a;

/* JADX INFO: renamed from: c4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1060h implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1061i f12092b;

    public /* synthetic */ C1060h(C1061i c1061i, int i7) {
        this.f12091a = i7;
        this.f12092b = c1061i;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f12091a) {
            case 0:
                View it = (View) obj;
                C1061i this$0 = this.f12092b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                if (this$0.f12095B) {
                    C0404b.l();
                } else {
                    Context context = this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Intrinsics.checkNotNullParameter(context, "context");
                    String url = this$0.f12096C;
                    Intrinsics.checkNotNullParameter(url, "url");
                    try {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                break;
            case 1:
                View it2 = (View) obj;
                C1061i this$02 = this.f12092b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                this$02.c();
                break;
            default:
                C4352a build = (C4352a) obj;
                Intrinsics.checkNotNullParameter(this.f12092b, "this$0");
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.f36975a.f8949d = Boolean.valueOf(!r1.f12094A);
                build.f36975a.f8950e = Boolean.valueOf(!r1.f12094A);
                break;
        }
        return J9.A.f4453a;
    }
}
