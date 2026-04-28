package u4;

import E4.C0404b;
import J9.A;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0932p2;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends S3.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f37816y;

    public l(String coins) {
        Intrinsics.checkNotNullParameter(coins, "coins");
        this.f37816y = coins;
    }

    public final String getCoins() {
        return this.f37816y;
    }

    @Override // S3.c
    public int getLayoutId() {
        return R.layout.reward_box_opened_dialog;
    }

    @Override // S3.c
    public final void s() {
        ImageView close = ((AbstractC0932p2) getBinding()).f11474s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: u4.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f37815b;

            {
                this.f37815b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        l this$0 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        l this$02 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                    default:
                        l this$03 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        Context context = this$03.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C0404b.m(context);
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView cancel = ((AbstractC0932p2) getBinding()).f11473r;
        Intrinsics.checkNotNullExpressionValue(cancel, "cancel");
        final int i9 = 1;
        fc.a.A(cancel, new W9.l(this) { // from class: u4.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f37815b;

            {
                this.f37815b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        l this$0 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        l this$02 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                    default:
                        l this$03 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        Context context = this$03.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C0404b.m(context);
                        break;
                }
                return A.f4453a;
            }
        });
        ((AbstractC0932p2) getBinding()).f11475t.setText(this.f37816y);
        ShapeTextView moreBtn = ((AbstractC0932p2) getBinding()).f11476u;
        Intrinsics.checkNotNullExpressionValue(moreBtn, "moreBtn");
        final int i10 = 2;
        fc.a.A(moreBtn, new W9.l(this) { // from class: u4.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f37815b;

            {
                this.f37815b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        l this$0 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        l this$02 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                    default:
                        l this$03 = this.f37815b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        Context context = this$03.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C0404b.m(context);
                        break;
                }
                return A.f4453a;
            }
        });
    }
}
