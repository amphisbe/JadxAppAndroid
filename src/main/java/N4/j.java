package n4;

import J9.A;
import W9.l;
import android.content.Context;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import b4.G0;
import com.example.shortsky.modules.hd.HdActivity;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f34909A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f34910B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C4016a f34911C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C4016a f34912D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final C4016a f34913E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final HdActivity f34914y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f34915z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(HdActivity ctx, String coin, int i7, int i9, C4016a c4016a, C4016a c4016a2, C4016a c4016a3) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(coin, "coin");
        this.f34914y = ctx;
        this.f34915z = coin;
        this.f34909A = i7;
        this.f34910B = i9;
        this.f34911C = c4016a;
        this.f34912D = c4016a2;
        this.f34913E = c4016a3;
    }

    public final l getCancelFun() {
        return this.f34912D;
    }

    public final l getCloseFun() {
        return this.f34913E;
    }

    public final String getCoin() {
        return this.f34915z;
    }

    public final l getConfirmFun() {
        return this.f34911C;
    }

    public final Context getCtx() {
        return this.f34914y;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.hd_no_finish_dialog;
    }

    public final int getMax() {
        return this.f34910B;
    }

    public final int getProgress() {
        return this.f34909A;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((G0) getBinding()).f10724r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new l(this) { // from class: n4.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f34908b;

            {
                this.f34908b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        j this$0 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        C4016a c4016a = this$0.f34913E;
                        if (c4016a != null) {
                            c4016a.invoke(this$0);
                        }
                        break;
                    case 1:
                        j this$02 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        C4016a c4016a2 = this$02.f34911C;
                        if (c4016a2 != null) {
                            c4016a2.invoke(this$02);
                        }
                        break;
                    default:
                        j this$03 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        C4016a c4016a3 = this$03.f34912D;
                        if (c4016a3 != null) {
                            c4016a3.invoke(this$03);
                        }
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView confirm = ((G0) getBinding()).f10725s;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i9 = 1;
        fc.a.A(confirm, new l(this) { // from class: n4.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f34908b;

            {
                this.f34908b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        j this$0 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        C4016a c4016a = this$0.f34913E;
                        if (c4016a != null) {
                            c4016a.invoke(this$0);
                        }
                        break;
                    case 1:
                        j this$02 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        C4016a c4016a2 = this$02.f34911C;
                        if (c4016a2 != null) {
                            c4016a2.invoke(this$02);
                        }
                        break;
                    default:
                        j this$03 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        C4016a c4016a3 = this$03.f34912D;
                        if (c4016a3 != null) {
                            c4016a3.invoke(this$03);
                        }
                        break;
                }
                return A.f4453a;
            }
        });
        TextView tvBack = ((G0) getBinding()).f10730x;
        Intrinsics.checkNotNullExpressionValue(tvBack, "tvBack");
        final int i10 = 2;
        fc.a.A(tvBack, new l(this) { // from class: n4.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f34908b;

            {
                this.f34908b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        j this$0 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        C4016a c4016a = this$0.f34913E;
                        if (c4016a != null) {
                            c4016a.invoke(this$0);
                        }
                        break;
                    case 1:
                        j this$02 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        C4016a c4016a2 = this$02.f34911C;
                        if (c4016a2 != null) {
                            c4016a2.invoke(this$02);
                        }
                        break;
                    default:
                        j this$03 = this.f34908b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$03.c();
                        C4016a c4016a3 = this$03.f34912D;
                        if (c4016a3 != null) {
                            c4016a3.invoke(this$03);
                        }
                        break;
                }
                return A.f4453a;
            }
        });
        ((G0) getBinding()).f10730x.setText(C8.a.x(com.example.shortsky.common.language.e.a("task_interact_back"), new UnderlineSpan()));
        int i11 = this.f34910B;
        if (i11 > 0) {
            ((G0) getBinding()).f10727u.setMax(i11);
            ProgressBar progressBar = ((G0) getBinding()).f10727u;
            int i12 = this.f34909A;
            progressBar.setProgress(i12);
            float f5 = (i12 / i11) * 100;
            TextView textView = ((G0) getBinding()).f10728v;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(f5)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str.concat("%"));
        }
        ((G0) getBinding()).f10731y.setText("+" + this.f34915z);
    }
}
