package x4;

import J9.A;
import android.view.View;
import android.widget.ImageView;
import b4.Q1;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends S3.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f38700y;

    public b(String point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.f38700y = point;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.point_info_dialog;
    }

    public final String getPoint() {
        return this.f38700y;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((Q1) getBinding()).f10932r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: x4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f38699b;

            {
                this.f38699b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        b this$0 = this.f38699b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        b this$02 = this.f38699b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView confirm = ((Q1) getBinding()).f10933s;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i9 = 1;
        fc.a.A(confirm, new W9.l(this) { // from class: x4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f38699b;

            {
                this.f38699b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        b this$0 = this.f38699b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        b this$02 = this.f38699b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                }
                return A.f4453a;
            }
        });
        ((Q1) getBinding()).f10934t.setText(this.f38700y);
    }
}
