package c4;

import android.text.Editable;
import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0868b0;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1068p extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f12112A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final W9.p f12113B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final W9.l f12114C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12116z;

    public C1068p(String str, String reward, String str2, W9.p confirmOnClick, int i7) {
        str = (i7 & 1) != 0 ? null : str;
        str2 = (i7 & 4) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(confirmOnClick, "confirmOnClick");
        this.f12115y = str;
        this.f12116z = reward;
        this.f12112A = str2;
        this.f12113B = confirmOnClick;
        this.f12114C = null;
    }

    public final String getCardName() {
        return this.f12112A;
    }

    public final W9.l getCloseFun() {
        return this.f12114C;
    }

    public final W9.p getConfirmOnClick() {
        return this.f12113B;
    }

    public final String getEmail() {
        return this.f12115y;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.email_bind_dialog;
    }

    public final String getReward() {
        return this.f12116z;
    }

    @Override // S3.d
    public final void t() {
        String str = this.f12116z;
        if (str.length() == 0) {
            ((AbstractC0868b0) getBinding()).f11123w.setText(com.example.shortsky.common.language.e.a("task_email_desc"));
            ((AbstractC0868b0) getBinding()).f11118r.setText(com.example.shortsky.common.language.e.a("comfirm"));
            String str2 = this.f12112A;
            if (str2 != null) {
                ((AbstractC0868b0) getBinding()).f11120t.setText(C8.a.t(com.example.shortsky.common.language.e.b("card_confirm", str2), str2, false, new W3.a(5), 6));
            }
        } else {
            ((AbstractC0868b0) getBinding()).f11123w.setText(com.example.shortsky.common.language.e.a("email_bind_title"));
            ((AbstractC0868b0) getBinding()).f11120t.setText(C8.a.t(com.example.shortsky.common.language.e.c("email_bind_description", new J9.j(MetricsSQLiteCacheKt.METRICS_PARAMS, str)), com.example.shortsky.common.language.e.c("email_bind_coins", new J9.j(MetricsSQLiteCacheKt.METRICS_PARAMS, str)), false, new W3.a(6), 6));
            ((AbstractC0868b0) getBinding()).f11118r.setText(com.example.shortsky.common.language.e.a("button_bind"));
        }
        ShapeEditText edit = ((AbstractC0868b0) getBinding()).f11121u;
        Intrinsics.checkNotNullExpressionValue(edit, "edit");
        edit.addTextChangedListener(new C1067o(this, 0));
        String str3 = this.f12115y;
        if (str3 != null && str3.length() != 0) {
            ((AbstractC0868b0) getBinding()).f11121u.setText(str3);
            ShapeEditText shapeEditText = ((AbstractC0868b0) getBinding()).f11121u;
            Editable text = ((AbstractC0868b0) getBinding()).f11121u.getText();
            Intrinsics.checkNotNull(text);
            shapeEditText.setSelection(text.length());
        }
        ShapeTextView btn = ((AbstractC0868b0) getBinding()).f11118r;
        Intrinsics.checkNotNullExpressionValue(btn, "btn");
        final int i7 = 0;
        fc.a.A(btn, new W9.l(this) { // from class: c4.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1068p f12109b;

            {
                this.f12109b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C1068p this$0 = this.f12109b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12113B.invoke(this$0, String.valueOf(((AbstractC0868b0) this$0.getBinding()).f11121u.getText()));
                        break;
                    default:
                        C1068p this$02 = this.f12109b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        W9.l lVar = this$02.f12114C;
                        if (lVar != null) {
                            lVar.invoke(this$02);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ImageView close = ((AbstractC0868b0) getBinding()).f11119s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i9 = 1;
        fc.a.A(close, new W9.l(this) { // from class: c4.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1068p f12109b;

            {
                this.f12109b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C1068p this$0 = this.f12109b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12113B.invoke(this$0, String.valueOf(((AbstractC0868b0) this$0.getBinding()).f11121u.getText()));
                        break;
                    default:
                        C1068p this$02 = this.f12109b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        W9.l lVar = this$02.f12114C;
                        if (lVar != null) {
                            lVar.invoke(this$02);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
