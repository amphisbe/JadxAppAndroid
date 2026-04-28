package x4;

import J9.A;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.view.LifecycleOwnerKt;
import b4.S1;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f38705A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final long f38706B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f38707y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f38708z;

    public e(long j, String point, String magnification, boolean z3) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(magnification, "magnification");
        this.f38707y = point;
        this.f38708z = z3;
        this.f38705A = magnification;
        this.f38706B = j;
    }

    public final long getEndTime() {
        return this.f38706B;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.point_info_plus_dialog;
    }

    public final String getMagnification() {
        return this.f38705A;
    }

    public final String getPoint() {
        return this.f38707y;
    }

    public final boolean getShowTips() {
        return this.f38708z;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((S1) getBinding()).f10965r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: x4.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f38702b;

            {
                this.f38702b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        e this$0 = this.f38702b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        e this$02 = this.f38702b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView confirm = ((S1) getBinding()).f10966s;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i9 = 1;
        fc.a.A(confirm, new W9.l(this) { // from class: x4.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f38702b;

            {
                this.f38702b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        e this$0 = this.f38702b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        e this$02 = this.f38702b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        break;
                }
                return A.f4453a;
            }
        });
        ((S1) getBinding()).f10968u.setText(this.f38707y);
        TextView tips = ((S1) getBinding()).f10970w;
        Intrinsics.checkNotNullExpressionValue(tips, "tips");
        tips.setVisibility(this.f38708z ? 0 : 8);
        ((S1) getBinding()).f10967t.setText(TextureRenderKeys.KEY_IS_X + this.f38705A);
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new d(this, null), 3);
    }
}
