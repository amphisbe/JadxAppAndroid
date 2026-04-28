package c4;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import b4.j3;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: c4.O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1050O extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final W9.l f12066A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final W9.l f12067B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12068y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12069z;

    public /* synthetic */ C1050O(String str, String str2, W9.l lVar) {
        this(AbstractC4667b.i(), str, str2, lVar, null);
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.tips_no_title_dialog;
    }

    @Override // S3.d
    public final void t() {
        ((j3) getBinding()).f11369s.setText(this.f12068y);
        ((j3) getBinding()).f11370t.setText(this.f12069z);
        if (this.f12066A == null) {
            ShapeTextView stv = ((j3) getBinding()).f11370t;
            Intrinsics.checkNotNullExpressionValue(stv, "stv");
            final int i7 = 0;
            fc.a.A(stv, new W9.l(this) { // from class: c4.N

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1050O f12065b;

                {
                    this.f12065b = this;
                }

                @Override // W9.l
                public final Object invoke(Object obj) {
                    View it = (View) obj;
                    switch (i7) {
                        case 0:
                            C1050O this$0 = this.f12065b;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$0.c();
                            break;
                        case 1:
                            C1050O this$02 = this.f12065b;
                            Intrinsics.checkNotNullParameter(this$02, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$02.f12066A.invoke(this$02);
                            break;
                        default:
                            C1050O this$03 = this.f12065b;
                            Intrinsics.checkNotNullParameter(this$03, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$03.c();
                            W9.l lVar = this$03.f12067B;
                            if (lVar != null) {
                                lVar.invoke(this$03);
                            }
                            break;
                    }
                    return J9.A.f4453a;
                }
            });
        } else {
            ShapeTextView stv2 = ((j3) getBinding()).f11370t;
            Intrinsics.checkNotNullExpressionValue(stv2, "stv");
            final int i9 = 1;
            fc.a.A(stv2, new W9.l(this) { // from class: c4.N

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1050O f12065b;

                {
                    this.f12065b = this;
                }

                @Override // W9.l
                public final Object invoke(Object obj) {
                    View it = (View) obj;
                    switch (i9) {
                        case 0:
                            C1050O this$0 = this.f12065b;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$0.c();
                            break;
                        case 1:
                            C1050O this$02 = this.f12065b;
                            Intrinsics.checkNotNullParameter(this$02, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$02.f12066A.invoke(this$02);
                            break;
                        default:
                            C1050O this$03 = this.f12065b;
                            Intrinsics.checkNotNullParameter(this$03, "this$0");
                            Intrinsics.checkNotNullParameter(it, "it");
                            this$03.c();
                            W9.l lVar = this$03.f12067B;
                            if (lVar != null) {
                                lVar.invoke(this$03);
                            }
                            break;
                    }
                    return J9.A.f4453a;
                }
            });
        }
        ImageView close = ((j3) getBinding()).f11368r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i10 = 2;
        fc.a.A(close, new W9.l(this) { // from class: c4.N

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1050O f12065b;

            {
                this.f12065b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C1050O this$0 = this.f12065b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C1050O this$02 = this.f12065b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f12066A.invoke(this$02);
                        break;
                    default:
                        C1050O this$03 = this.f12065b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        W9.l lVar = this$03.f12067B;
                        if (lVar != null) {
                            lVar.invoke(this$03);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1050O(Context ctx, String content, String btnText, W9.l lVar, W9.l lVar2) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        this.f12068y = content;
        this.f12069z = btnText;
        this.f12066A = lVar;
        this.f12067B = lVar2;
    }
}
