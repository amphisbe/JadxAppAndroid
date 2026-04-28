package c4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b4.h3;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: c4.M, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1048M extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f12057A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final String f12058B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f12059C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final W9.l f12060D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final W9.l f12061E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12062y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12063z;

    public C1048M(String title, String content, String retryText, int i7, W9.l lVar, A4.e eVar, int i9) {
        title = (i9 & 1) != 0 ? "" : title;
        i7 = (i9 & 16) != 0 ? 17 : i7;
        lVar = (i9 & 32) != 0 ? null : lVar;
        eVar = (i9 & 64) != 0 ? null : eVar;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter("", "content2");
        Intrinsics.checkNotNullParameter(retryText, "retryText");
        this.f12062y = title;
        this.f12063z = content;
        this.f12057A = "";
        this.f12058B = retryText;
        this.f12059C = i7;
        this.f12060D = lVar;
        this.f12061E = eVar;
    }

    public final W9.l getCloseFun() {
        return this.f12061E;
    }

    public final String getContent() {
        return this.f12063z;
    }

    public final String getContent2() {
        return this.f12057A;
    }

    public final int getContentGravity() {
        return this.f12059C;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.tips_dialog;
    }

    public final W9.l getRetryOnClick() {
        return this.f12060D;
    }

    public final String getRetryText() {
        return this.f12058B;
    }

    public final String getTitle() {
        return this.f12062y;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((h3) getBinding()).f11295r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.H

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1048M f12041b;

            {
                this.f12041b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C1048M this$0 = this.f12041b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        W9.l lVar = this$0.f12061E;
                        if (lVar != null) {
                            lVar.invoke(this$0);
                        }
                        break;
                    case 1:
                        C1048M this$02 = this.f12041b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                    default:
                        C1048M this$03 = this.f12041b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.f12060D.invoke(this$03);
                        break;
                }
                return J9.A.f4453a;
            }
        });
        TextView textView = ((h3) getBinding()).f11299v;
        String str = this.f12062y;
        textView.setText(str);
        if (mb.u.R(str)) {
            TextView title = ((h3) getBinding()).f11299v;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            title.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = ((h3) getBinding()).f11296s.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = AbstractC4667b.p(39);
            layoutParams2.bottomMargin = AbstractC4667b.p(30);
            ((h3) getBinding()).f11296s.setLayoutParams(layoutParams2);
        }
        ((h3) getBinding()).f11296s.setGravity(this.f12059C);
        ((h3) getBinding()).f11296s.setText(this.f12063z);
        TextView content2 = ((h3) getBinding()).f11297t;
        Intrinsics.checkNotNullExpressionValue(content2, "content2");
        String str2 = this.f12057A;
        content2.setVisibility(str2.length() > 0 ? 0 : 8);
        if (str2.length() > 0) {
            ((h3) getBinding()).f11297t.setText(str2);
        }
        ((h3) getBinding()).f11298u.setText(this.f12058B);
        if (this.f12060D == null) {
            ShapeTextView retry = ((h3) getBinding()).f11298u;
            Intrinsics.checkNotNullExpressionValue(retry, "retry");
            final int i9 = 1;
            fc.a.A(retry, new W9.l(this) { // from class: c4.H

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1048M f12041b;

                {
                    this.f12041b = this;
                }

                @Override // W9.l
                public final Object invoke(Object obj) {
                    View it = (View) obj;
                    switch (i9) {
                        case 0:
                            C1048M this$0 = this.f12041b;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$0.c();
                            W9.l lVar = this$0.f12061E;
                            if (lVar != null) {
                                lVar.invoke(this$0);
                            }
                            break;
                        case 1:
                            C1048M this$02 = this.f12041b;
                            Intrinsics.checkNotNullParameter(this$02, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$02.c();
                            break;
                        default:
                            C1048M this$03 = this.f12041b;
                            Intrinsics.checkNotNullParameter(this$03, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$03.f12060D.invoke(this$03);
                            break;
                    }
                    return J9.A.f4453a;
                }
            });
            return;
        }
        ShapeTextView retry2 = ((h3) getBinding()).f11298u;
        Intrinsics.checkNotNullExpressionValue(retry2, "retry");
        final int i10 = 2;
        fc.a.A(retry2, new W9.l(this) { // from class: c4.H

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1048M f12041b;

            {
                this.f12041b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C1048M this$0 = this.f12041b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        W9.l lVar = this$0.f12061E;
                        if (lVar != null) {
                            lVar.invoke(this$0);
                        }
                        break;
                    case 1:
                        C1048M this$02 = this.f12041b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                    default:
                        C1048M this$03 = this.f12041b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.f12060D.invoke(this$03);
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
