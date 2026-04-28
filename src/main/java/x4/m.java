package x4;

import J9.A;
import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0895g2;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import d.AbstractActivityC3295p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f38733A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f38734B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Integer f38735C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f38736D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public W9.l f38737E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AbstractActivityC3295p f38738y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f38739z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AbstractActivityC3295p activity, String str, String str2, String str3, Integer num, String str4, B4.c btnClick) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(btnClick, "btnClick");
        this.f38738y = activity;
        this.f38739z = str;
        this.f38733A = str2;
        this.f38734B = str3;
        this.f38735C = num;
        this.f38736D = str4;
        this.f38737E = btnClick;
    }

    @Override // t8.f
    public final AbstractActivityC3295p getActivity() {
        return this.f38738y;
    }

    public final W9.l getBtnClick() {
        return this.f38737E;
    }

    public final Integer getBtnIcon() {
        return this.f38735C;
    }

    public final String getBtnText() {
        return this.f38736D;
    }

    public final String getCoin() {
        return this.f38739z;
    }

    public final String getEnergy() {
        return this.f38733A;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.point_task_reward_dialog;
    }

    public final String getTips() {
        return this.f38734B;
    }

    public final void setBtnClick(W9.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.f38737E = lVar;
    }

    public final void setBtnIcon(Integer num) {
        this.f38735C = num;
    }

    public final void setBtnText(String str) {
        this.f38736D = str;
    }

    public final void setCoin(String str) {
        this.f38739z = str;
    }

    public final void setEnergy(String str) {
        this.f38733A = str;
    }

    public final void setTips(String str) {
        this.f38734B = str;
    }

    @Override // S3.d
    public final void t() {
        ((AbstractC0895g2) getBinding()).B(this);
        ImageView close = ((AbstractC0895g2) getBinding()).f11253u;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: x4.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f38732b;

            {
                this.f38732b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        m this$0 = this.f38732b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        m this$02 = this.f38732b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f38737E.invoke(this$02);
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeLinearLayout confirm = ((AbstractC0895g2) getBinding()).f11254v;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i9 = 1;
        fc.a.A(confirm, new W9.l(this) { // from class: x4.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f38732b;

            {
                this.f38732b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        m this$0 = this.f38732b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        m this$02 = this.f38732b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f38737E.invoke(this$02);
                        break;
                }
                return A.f4453a;
            }
        });
    }
}
