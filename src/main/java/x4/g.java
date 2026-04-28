package x4;

import E4.r;
import J9.A;
import android.view.View;
import android.widget.ImageView;
import b4.W1;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import d.AbstractActivityC3295p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f38711A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final String f38712B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Integer f38713C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final String f38714D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final r f38715E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final PointRaceActivity f38716y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CharSequence f38717z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(PointRaceActivity activity, CharSequence title, String coins, String str, Integer num, String str2, r btnClick) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coins, "coins");
        Intrinsics.checkNotNullParameter(btnClick, "btnClick");
        this.f38716y = activity;
        this.f38717z = title;
        this.f38711A = coins;
        this.f38712B = str;
        this.f38713C = num;
        this.f38714D = str2;
        this.f38715E = btnClick;
    }

    @Override // t8.f
    public final AbstractActivityC3295p getActivity() {
        return this.f38716y;
    }

    public final W9.l getBtnClick() {
        return this.f38715E;
    }

    public final Integer getBtnIcon() {
        return this.f38713C;
    }

    public final String getBtnText() {
        return this.f38714D;
    }

    public final String getCoins() {
        return this.f38711A;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.point_race_reward_dialog;
    }

    public final String getTips() {
        return this.f38712B;
    }

    public final CharSequence getTitle() {
        return this.f38717z;
    }

    @Override // S3.d
    public final void t() {
        ((W1) getBinding()).B(this);
        ImageView close = ((W1) getBinding()).f11042r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: x4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f38710b;

            {
                this.f38710b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        g this$0 = this.f38710b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        g this$02 = this.f38710b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f38715E.invoke(this$02);
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeLinearLayout confirm = ((W1) getBinding()).f11043s;
        Intrinsics.checkNotNullExpressionValue(confirm, "confirm");
        final int i9 = 1;
        fc.a.A(confirm, new W9.l(this) { // from class: x4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f38710b;

            {
                this.f38710b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        g this$0 = this.f38710b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        g this$02 = this.f38710b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.f38715E.invoke(this$02);
                        break;
                }
                return A.f4453a;
            }
        });
    }
}
