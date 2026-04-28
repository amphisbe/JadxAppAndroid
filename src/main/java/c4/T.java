package c4;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import b4.x3;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final class T extends S3.d {
    @Override // S3.d
    public int getLayoutId() {
        return R.layout.winning_record_dialog;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((x3) getBinding()).f11682r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.P

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ T f12071b;

            {
                this.f12071b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i7) {
                    case 0:
                        View it = (View) obj;
                        T this$0 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        View it2 = (View) obj;
                        T this$02 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this$02.c();
                        break;
                    default:
                        PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                        T this$03 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$03), null, null, new S(onRefresh, null), 3);
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ShapeTextView comfirm = ((x3) getBinding()).f11683s;
        Intrinsics.checkNotNullExpressionValue(comfirm, "comfirm");
        final int i9 = 1;
        fc.a.A(comfirm, new W9.l(this) { // from class: c4.P

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ T f12071b;

            {
                this.f12071b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i9) {
                    case 0:
                        View it = (View) obj;
                        T this$0 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        View it2 = (View) obj;
                        T this$02 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this$02.c();
                        break;
                    default:
                        PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                        T this$03 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$03), null, null, new S(onRefresh, null), 3);
                        break;
                }
                return J9.A.f4453a;
            }
        });
        RecyclerView rv = ((x3) getBinding()).f11685u;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 15);
        fc.a.m(rv, new W3.a(13));
        fc.a.C(rv, new B4.d(7));
        PageRefreshLayout pageRefreshLayout = ((x3) getBinding()).f11684t;
        final int i10 = 2;
        W9.l block = new W9.l(this) { // from class: c4.P

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ T f12071b;

            {
                this.f12071b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        View it = (View) obj;
                        T this$0 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        View it2 = (View) obj;
                        T this$02 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this$02.c();
                        break;
                    default:
                        PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                        T this$03 = this.f12071b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$03), null, null, new S(onRefresh, null), 3);
                        break;
                }
                return J9.A.f4453a;
            }
        };
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }
}
