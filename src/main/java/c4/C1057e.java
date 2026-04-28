package c4;

import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0887f;
import com.example.shortsky.model.AdType;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1057e extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final CharSequence f12081A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final AdType f12082B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final String f12083C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final A4.a f12084D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final W9.l f12085E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12086y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12087z;

    public C1057e(String title, String content, AdType adType, String confirmText, A4.a confirmOnClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(confirmOnClick, "confirmOnClick");
        this.f12086y = title;
        this.f12087z = content;
        this.f12081A = null;
        this.f12082B = adType;
        this.f12083C = confirmText;
        this.f12084D = confirmOnClick;
        this.f12085E = null;
    }

    public final AdType getAdType() {
        return this.f12082B;
    }

    public final CharSequence getBottomText() {
        return this.f12081A;
    }

    public final W9.l getCloseFun() {
        return this.f12085E;
    }

    public final W9.l getConfirmOnClick() {
        return this.f12084D;
    }

    public final String getConfirmText() {
        return this.f12083C;
    }

    public final CharSequence getContent() {
        return this.f12087z;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.ad_tip_dialog;
    }

    public final String getTitle() {
        return this.f12086y;
    }

    @Override // S3.d
    public final void t() {
        ((AbstractC0887f) getBinding()).f11220x.setText(this.f12086y);
        ((AbstractC0887f) getBinding()).f11219w.setText(this.f12087z);
        ((AbstractC0887f) getBinding()).f11217u.setText(this.f12083C);
        CharSequence charSequence = this.f12081A;
        if (charSequence == null) {
            ((AbstractC0887f) getBinding()).f11215s.setVisibility(8);
        } else {
            ((AbstractC0887f) getBinding()).f11215s.setText(charSequence);
        }
        int i7 = AbstractC1056d.f12080a[this.f12082B.ordinal()];
        if (i7 == 1) {
            ((AbstractC0887f) getBinding()).f11214r.setImageResource(R.drawable.pop_icon_btn_ad);
        } else if (i7 != 2) {
            ((AbstractC0887f) getBinding()).f11214r.setVisibility(8);
        } else {
            ((AbstractC0887f) getBinding()).f11214r.setImageResource(R.drawable.pop_icon_btn_news);
        }
        ShapeLinearLayout btn = ((AbstractC0887f) getBinding()).f11216t;
        Intrinsics.checkNotNullExpressionValue(btn, "btn");
        final int i9 = 0;
        fc.a.A(btn, new W9.l(this) { // from class: c4.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1057e f12079b;

            {
                this.f12079b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C1057e this$0 = this.f12079b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12084D.invoke(this$0);
                        break;
                    default:
                        C1057e this$02 = this.f12079b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        W9.l lVar = this$02.f12085E;
                        if (lVar != null) {
                            lVar.invoke(this$02);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ImageView close = ((AbstractC0887f) getBinding()).f11218v;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i10 = 1;
        fc.a.A(close, new W9.l(this) { // from class: c4.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1057e f12079b;

            {
                this.f12079b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C1057e this$0 = this.f12079b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12084D.invoke(this$0);
                        break;
                    default:
                        C1057e this$02 = this.f12079b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        W9.l lVar = this$02.f12085E;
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
