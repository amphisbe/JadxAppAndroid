package c4;

import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0867b;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.toast.Toaster;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1054b extends S3.c {
    @Override // S3.c
    public int getLayoutId() {
        return R.layout.account_login_dialog;
    }

    @Override // S3.c
    public final void s() {
        ImageView close = ((AbstractC0867b) getBinding()).f11114r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1054b f12077b;

            {
                this.f12077b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C1054b this$0 = this.f12077b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        C1054b this$02 = this.f12077b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String strValueOf = String.valueOf(((AbstractC0867b) this$02.getBinding()).f11117u.getText());
                        String strValueOf2 = String.valueOf(((AbstractC0867b) this$02.getBinding()).f11116t.getText());
                        if (mb.u.R(strValueOf) || mb.u.R(strValueOf2)) {
                            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("login_user_tips"));
                        } else {
                            com.facebook.appevents.g.x(this$02, new A4.j(strValueOf, strValueOf2, this$02, null, 2));
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ShapeTextView loginBtn = ((AbstractC0867b) getBinding()).f11115s;
        Intrinsics.checkNotNullExpressionValue(loginBtn, "loginBtn");
        final int i9 = 1;
        fc.a.A(loginBtn, new W9.l(this) { // from class: c4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1054b f12077b;

            {
                this.f12077b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C1054b this$0 = this.f12077b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        C1054b this$02 = this.f12077b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String strValueOf = String.valueOf(((AbstractC0867b) this$02.getBinding()).f11117u.getText());
                        String strValueOf2 = String.valueOf(((AbstractC0867b) this$02.getBinding()).f11116t.getText());
                        if (mb.u.R(strValueOf) || mb.u.R(strValueOf2)) {
                            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("login_user_tips"));
                        } else {
                            com.facebook.appevents.g.x(this$02, new A4.j(strValueOf, strValueOf2, this$02, null, 2));
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
