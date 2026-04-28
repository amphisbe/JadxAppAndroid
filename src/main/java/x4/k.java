package x4;

import E4.r;
import J9.A;
import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0865a2;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import d.AbstractActivityC3295p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f38723A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final String f38724B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final String f38725C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Integer f38726D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f38727E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final r f38728F;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AbstractActivityC3295p f38729y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f38730z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AbstractActivityC3295p activity, String str, String str2, String str3, String str4, Integer num, String str5, r btnClick) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(btnClick, "btnClick");
        this.f38729y = activity;
        this.f38730z = str;
        this.f38723A = str2;
        this.f38724B = str3;
        this.f38725C = str4;
        this.f38726D = num;
        this.f38727E = str5;
        this.f38728F = btnClick;
    }

    @Override // t8.f
    public final AbstractActivityC3295p getActivity() {
        return this.f38729y;
    }

    public final W9.l getBtnClick() {
        return this.f38728F;
    }

    public final Integer getBtnIcon() {
        return this.f38726D;
    }

    public final String getBtnText() {
        return this.f38727E;
    }

    public final String getContent() {
        return this.f38723A;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.point_reward_dialog;
    }

    public final String getPoint() {
        return this.f38724B;
    }

    public final String getTips() {
        return this.f38725C;
    }

    public final String getTitle() {
        return this.f38730z;
    }

    @Override // S3.d
    public final void t() {
        ((AbstractC0865a2) getBinding()).B(this);
        ImageView close = ((AbstractC0865a2) getBinding()).f11108r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: x4.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f38722b;

            {
                this.f38722b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        k this$0 = this.f38722b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        k this$02 = this.f38722b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f38728F.invoke(this$02);
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeLinearLayout confirm = ((AbstractC0865a2) getBinding()).f11109s;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i9 = 1;
        fc.a.A(confirm, new W9.l(this) { // from class: x4.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f38722b;

            {
                this.f38722b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        k this$0 = this.f38722b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        k this$02 = this.f38722b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f38728F.invoke(this$02);
                        break;
                }
                return A.f4453a;
            }
        });
    }
}
