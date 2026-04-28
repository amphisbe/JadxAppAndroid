package c4;

import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0891f3;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.L, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1047L extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f12051A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final String f12052B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final W9.l f12053C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final B4.c f12054D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12055y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12056z;

    public C1047L(androidx.fragment.app.N ctx, String title, String content, String confirmText, B4.c confirmOnClick) {
        String cancelText = com.example.shortsky.common.language.e.a("cancle");
        W3.a cancelOnClick = new W3.a(12);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(cancelOnClick, "cancelOnClick");
        Intrinsics.checkNotNullParameter(confirmOnClick, "confirmOnClick");
        super(ctx);
        this.f12055y = title;
        this.f12056z = content;
        this.f12051A = cancelText;
        this.f12052B = confirmText;
        this.f12053C = cancelOnClick;
        this.f12054D = confirmOnClick;
    }

    public final W9.l getCancelOnClick() {
        return this.f12053C;
    }

    public final String getCancelText() {
        return this.f12051A;
    }

    public final W9.l getConfirmOnClick() {
        return this.f12054D;
    }

    public final String getConfirmText() {
        return this.f12052B;
    }

    public final String getContent() {
        return this.f12056z;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.tips_dialog3;
    }

    public final String getTitle() {
        return this.f12055y;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((AbstractC0891f3) getBinding()).f11232s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.K

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1047L f12050b;

            {
                this.f12050b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C1047L this$0 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C1047L this$02 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12053C.invoke(this$02);
                        break;
                    default:
                        C1047L this$03 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.f12054D.invoke(this$03);
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ((AbstractC0891f3) getBinding()).f11235v.setText(this.f12055y);
        ((AbstractC0891f3) getBinding()).f11234u.setText(this.f12056z);
        ((AbstractC0891f3) getBinding()).f11231r.setText(this.f12051A);
        ((AbstractC0891f3) getBinding()).f11233t.setText(this.f12052B);
        ShapeTextView cancel = ((AbstractC0891f3) getBinding()).f11231r;
        Intrinsics.checkNotNullExpressionValue(cancel, "cancel");
        final int i9 = 1;
        fc.a.A(cancel, new W9.l(this) { // from class: c4.K

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1047L f12050b;

            {
                this.f12050b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C1047L this$0 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C1047L this$02 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12053C.invoke(this$02);
                        break;
                    default:
                        C1047L this$03 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.f12054D.invoke(this$03);
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ShapeTextView confirm = ((AbstractC0891f3) getBinding()).f11233t;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i10 = 2;
        fc.a.A(confirm, new W9.l(this) { // from class: c4.K

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1047L f12050b;

            {
                this.f12050b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C1047L this$0 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C1047L this$02 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12053C.invoke(this$02);
                        break;
                    default:
                        C1047L this$03 = this.f12050b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.f12054D.invoke(this$03);
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
