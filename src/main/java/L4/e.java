package l4;

import A4.h;
import J9.A;
import W9.l;
import W9.p;
import android.view.View;
import android.widget.ImageView;
import b4.F3;
import com.example.shortsky.model.WithdrawModel;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends S3.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final WithdrawModel f34133y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final h f34134z;

    public e(WithdrawModel model, h confirmFun) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(confirmFun, "confirmFun");
        this.f34133y = model;
        this.f34134z = confirmFun;
    }

    public final p getConfirmFun() {
        return this.f34134z;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.withdraw_double_confirm_dialog;
    }

    public final WithdrawModel getModel() {
        return this.f34133y;
    }

    @Override // S3.d
    public final void t() {
        ((F3) getBinding()).B(this.f34133y);
        ImageView close = ((F3) getBinding()).f10712r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new l(this) { // from class: l4.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f34132b;

            {
                this.f34132b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        e this$0 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        e this$02 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f34134z.invoke(this$02.f34133y, this$02);
                        break;
                    default:
                        e this$03 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        new c(this$03.f34133y, this$03.f34134z).q();
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView confirmBtn = ((F3) getBinding()).f10713s;
        Intrinsics.checkNotNullExpressionValue(confirmBtn, "confirmBtn");
        final int i9 = 1;
        fc.a.A(confirmBtn, new l(this) { // from class: l4.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f34132b;

            {
                this.f34132b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        e this$0 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        e this$02 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f34134z.invoke(this$02.f34133y, this$02);
                        break;
                    default:
                        e this$03 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        new c(this$03.f34133y, this$03.f34134z).q();
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView reBtn = ((F3) getBinding()).f10714t;
        Intrinsics.checkNotNullExpressionValue(reBtn, "reBtn");
        final int i10 = 2;
        fc.a.A(reBtn, new l(this) { // from class: l4.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f34132b;

            {
                this.f34132b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        e this$0 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        e this$02 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f34134z.invoke(this$02.f34133y, this$02);
                        break;
                    default:
                        e this$03 = this.f34132b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        new c(this$03.f34133y, this$03.f34134z).q();
                        break;
                }
                return A.f4453a;
            }
        });
    }
}
