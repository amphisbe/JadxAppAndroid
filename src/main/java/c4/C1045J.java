package c4;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0881d3;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: c4.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1045J extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f12044A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final W9.l f12045B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final W9.l f12046C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12047y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12048z;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1045J(Context ctx, String content, String cancelText, String confirmText, W9.l cancelOnClick, W9.l confirmOnClick, int i7) {
        ctx = (i7 & 1) != 0 ? AbstractC4667b.i() : ctx;
        cancelText = (i7 & 4) != 0 ? com.example.shortsky.common.language.e.a("cancle") : cancelText;
        confirmText = (i7 & 8) != 0 ? com.example.shortsky.common.language.e.a("comfirm") : confirmText;
        cancelOnClick = (i7 & 16) != 0 ? new W3.a(11) : cancelOnClick;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(cancelOnClick, "cancelOnClick");
        Intrinsics.checkNotNullParameter(confirmOnClick, "confirmOnClick");
        super(ctx);
        this.f12047y = content;
        this.f12048z = cancelText;
        this.f12044A = confirmText;
        this.f12045B = cancelOnClick;
        this.f12046C = confirmOnClick;
    }

    public final W9.l getCancelOnClick() {
        return this.f12045B;
    }

    public final String getCancelText() {
        return this.f12048z;
    }

    public final W9.l getConfirmOnClick() {
        return this.f12046C;
    }

    public final String getConfirmText() {
        return this.f12044A;
    }

    public final String getContent() {
        return this.f12047y;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.tips_dialog2;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((AbstractC0881d3) getBinding()).f11186s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.I

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1045J f12043b;

            {
                this.f12043b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C1045J this$0 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C1045J this$02 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12045B.invoke(this$02);
                        break;
                    default:
                        C1045J this$03 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.f12046C.invoke(this$03);
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ((AbstractC0881d3) getBinding()).f11188u.setText(this.f12047y);
        ((AbstractC0881d3) getBinding()).f11185r.setText(this.f12048z);
        ((AbstractC0881d3) getBinding()).f11187t.setText(this.f12044A);
        ShapeTextView cancel = ((AbstractC0881d3) getBinding()).f11185r;
        Intrinsics.checkNotNullExpressionValue(cancel, "cancel");
        final int i9 = 1;
        fc.a.A(cancel, new W9.l(this) { // from class: c4.I

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1045J f12043b;

            {
                this.f12043b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C1045J this$0 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C1045J this$02 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12045B.invoke(this$02);
                        break;
                    default:
                        C1045J this$03 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.f12046C.invoke(this$03);
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ShapeTextView confirm = ((AbstractC0881d3) getBinding()).f11187t;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i10 = 2;
        fc.a.A(confirm, new W9.l(this) { // from class: c4.I

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1045J f12043b;

            {
                this.f12043b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C1045J this$0 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C1045J this$02 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12045B.invoke(this$02);
                        break;
                    default:
                        C1045J this$03 = this.f12043b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.f12046C.invoke(this$03);
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
