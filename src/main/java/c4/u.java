package c4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b4.AbstractC0953v0;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final W9.l f12124A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final W9.l f12125B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final W9.l f12126C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12127y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12128z;

    public u(String email, String cardName, W9.l reloadOnClick, W9.l confirmOnClick) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(reloadOnClick, "reloadOnClick");
        Intrinsics.checkNotNullParameter(confirmOnClick, "confirmOnClick");
        this.f12127y = email;
        this.f12128z = cardName;
        this.f12124A = reloadOnClick;
        this.f12125B = confirmOnClick;
        this.f12126C = null;
    }

    public final String getCardName() {
        return this.f12128z;
    }

    public final W9.l getCloseFun() {
        return this.f12126C;
    }

    public final W9.l getConfirmOnClick() {
        return this.f12125B;
    }

    public final String getEmail() {
        return this.f12127y;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.gift_card_email_dialog;
    }

    public final W9.l getReloadOnClick() {
        return this.f12124A;
    }

    @Override // S3.d
    public final void t() {
        ((AbstractC0953v0) getBinding()).f11602x.setText(this.f12127y);
        TextView textView = ((AbstractC0953v0) getBinding()).f11599u;
        String str = this.f12128z;
        textView.setText(C8.a.t(com.example.shortsky.common.language.e.c("card_confirm", new J9.j(MetricsSQLiteCacheKt.METRICS_PARAMS, str)), str, false, new W3.a(7), 6));
        ShapeTextView reload = ((AbstractC0953v0) getBinding()).f11600v;
        Intrinsics.checkNotNullExpressionValue(reload, "reload");
        final int i7 = 0;
        fc.a.A(reload, new W9.l(this) { // from class: c4.t

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ u f12123b;

            {
                this.f12123b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        u this$0 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12124A.invoke(this$0);
                        break;
                    case 1:
                        u this$02 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12125B.invoke(this$02);
                        break;
                    default:
                        u this$03 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        W9.l lVar = this$03.f12126C;
                        if (lVar != null) {
                            lVar.invoke(this$03);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ShapeTextView confirm = ((AbstractC0953v0) getBinding()).f11598t;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i9 = 1;
        fc.a.A(confirm, new W9.l(this) { // from class: c4.t

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ u f12123b;

            {
                this.f12123b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        u this$0 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12124A.invoke(this$0);
                        break;
                    case 1:
                        u this$02 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12125B.invoke(this$02);
                        break;
                    default:
                        u this$03 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        W9.l lVar = this$03.f12126C;
                        if (lVar != null) {
                            lVar.invoke(this$03);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ImageView close = ((AbstractC0953v0) getBinding()).f11597s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i10 = 2;
        fc.a.A(close, new W9.l(this) { // from class: c4.t

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ u f12123b;

            {
                this.f12123b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        u this$0 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12124A.invoke(this$0);
                        break;
                    case 1:
                        u this$02 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12125B.invoke(this$02);
                        break;
                    default:
                        u this$03 = this.f12123b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        W9.l lVar = this$03.f12126C;
                        if (lVar != null) {
                            lVar.invoke(this$03);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
