package i4;

import E4.C0404b;
import E4.b0;
import J9.A;
import W9.l;
import android.content.Context;
import android.view.View;
import b4.AbstractC0860L;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3676g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3678i f33223b;

    public /* synthetic */ C3676g(C3678i c3678i, int i7) {
        this.f33222a = i7;
        this.f33223b = c3678i;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        C3678i this$0 = this.f33223b;
        switch (this.f33222a) {
            case 0:
                View it = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.c();
                break;
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.getClass();
                b0 b0Var = b0.f2232a;
                long j = Long.parseLong(b0.g().getJinbi());
                ((AbstractC0860L) this$0.getBinding()).f10848v.setText(com.example.shortsky.common.language.e.a("coins_full_button") + j + " " + com.example.shortsky.common.language.e.a("coins"));
                if (j >= this$0.f33225y) {
                    ((AbstractC0860L) this$0.getBinding()).f10847u.setText(com.example.shortsky.common.language.e.a("drama_coins_button"));
                    ShapeTextView unlock = ((AbstractC0860L) this$0.getBinding()).f10847u;
                    Intrinsics.checkNotNullExpressionValue(unlock, "unlock");
                    fc.a.A(unlock, new C3676g(this$0, 4));
                } else {
                    ((AbstractC0860L) this$0.getBinding()).f10847u.setText(com.example.shortsky.common.language.e.a("coins_lack_button"));
                    ShapeTextView unlock2 = ((AbstractC0860L) this$0.getBinding()).f10847u;
                    Intrinsics.checkNotNullExpressionValue(unlock2, "unlock");
                    fc.a.A(unlock2, new C3676g(this$0, 3));
                }
                break;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (zBooleanValue) {
                    this$0.c();
                }
                break;
            case 3:
                View it2 = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                Context context = this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0404b.m(context);
                break;
            default:
                View it3 = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                this$0.f33226z.invoke(this$0);
                break;
        }
        return a3;
    }
}
