package x4;

import J9.A;
import android.view.View;
import android.widget.ImageView;
import b4.Y1;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends S3.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f38720y;

    public i(String coins) {
        Intrinsics.checkNotNullParameter(coins, "coins");
        this.f38720y = coins;
    }

    public final String getCoins() {
        return this.f38720y;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.point_reward_append_dialog;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((Y1) getBinding()).f11075r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: x4.h

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f38719b;

            {
                this.f38719b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        i this$0 = this.f38719b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        i this$02 = this.f38719b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView confirm = ((Y1) getBinding()).f11076s;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i9 = 1;
        fc.a.A(confirm, new W9.l(this) { // from class: x4.h

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f38719b;

            {
                this.f38719b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        i this$0 = this.f38719b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        i this$02 = this.f38719b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                }
                return A.f4453a;
            }
        });
        ((Y1) getBinding()).f11077t.setText(this.f38720y);
    }
}
