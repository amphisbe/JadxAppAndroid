package c4;

import E4.C0405c;
import E4.b0;
import T3.C0626b;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b4.Z0;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.toast.Toaster;
import kotlin.jvm.internal.Intrinsics;
import y4.C4674b;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends S3.d {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final /* synthetic */ int f12134B = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final W9.p f12136y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final W9.l f12137z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final J9.n f12135A = C8.a.l(new C0405c(16));

    public y(C4674b c4674b) {
        this.f12136y = c4674b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0626b getInputHandler() {
        return (C0626b) this.f12135A.getValue();
    }

    public final W9.l getCloseFun() {
        return this.f12137z;
    }

    public final W9.p getConfirmOnClick() {
        return this.f12136y;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.invitation_code_dialog;
    }

    @Override // S3.d
    public final void t() {
        ((Z0) getBinding()).f11087t.setAlpha(0.5f);
        ((Z0) getBinding()).f11087t.setEnabled(false);
        ShapeEditText codeEd = ((Z0) getBinding()).f11086s;
        Intrinsics.checkNotNullExpressionValue(codeEd, "codeEd");
        codeEd.addTextChangedListener(new C1067o(this, 1));
        ((Z0) getBinding()).f11086s.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c4.v
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i7, KeyEvent keyEvent) {
                y this$0 = this.f12129a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (i7 != 6) {
                    return false;
                }
                this$0.w();
                return true;
            }
        });
        ImageView close = ((Z0) getBinding()).f11085r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.w

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y f12131b;

            {
                this.f12131b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        y this$0 = this.f12131b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        W9.l lVar = this$0.f12137z;
                        if (lVar != null) {
                            lVar.invoke(this$0);
                        }
                        break;
                    default:
                        y this$02 = this.f12131b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.w();
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ShapeTextView submit = ((Z0) getBinding()).f11087t;
        Intrinsics.checkNotNullExpressionValue(submit, "submit");
        final int i9 = 1;
        fc.a.A(submit, new W9.l(this) { // from class: c4.w

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y f12131b;

            {
                this.f12131b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        y this$0 = this.f12131b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        W9.l lVar = this$0.f12137z;
                        if (lVar != null) {
                            lVar.invoke(this$0);
                        }
                        break;
                    default:
                        y this$02 = this.f12131b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.w();
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }

    public final void w() {
        if (((Z0) getBinding()).f11087t.isEnabled()) {
            String string = mb.u.s0(String.valueOf(((Z0) getBinding()).f11086s.getText())).toString();
            if (b0.f2233b.getId() < Integer.parseInt(string)) {
                Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("invite_invalid"));
                return;
            }
            W9.p pVar = this.f12136y;
            if (pVar != null) {
                pVar.invoke(this, string);
            }
        }
    }
}
