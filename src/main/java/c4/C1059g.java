package c4;

import E4.C0404b;
import a5.AbstractC0702b;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0933q;
import com.example.shortsky.model.ActivityDialogModel;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1059g extends S3.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ActivityDialogModel f12090y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1059g(androidx.fragment.app.N ctx, ActivityDialogModel model) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(model, "model");
        this.f12090y = model;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.app_activity_dialog;
    }

    public final ActivityDialogModel getModel() {
        return this.f12090y;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((AbstractC0933q) getBinding()).f11479r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1059g f12089b;

            {
                this.f12089b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C1059g this$0 = this.f12089b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        C1059g this$02 = this.f12089b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context = this$02.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ActivityDialogModel activityDialogModel = this$02.f12090y;
                        C0404b.j(context, activityDialogModel.getRedirectType(), activityDialogModel.getRedirectParam());
                        this$02.c();
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ImageView image = ((AbstractC0933q) getBinding()).f11480s;
        Intrinsics.checkNotNullExpressionValue(image, "image");
        AbstractC0702b.w(image, this.f12090y.getImg(), null, null, 0, false, false, 0, 0, 0, 0);
        ImageView image2 = ((AbstractC0933q) getBinding()).f11480s;
        Intrinsics.checkNotNullExpressionValue(image2, "image");
        final int i9 = 1;
        fc.a.A(image2, new W9.l(this) { // from class: c4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1059g f12089b;

            {
                this.f12089b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C1059g this$0 = this.f12089b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        C1059g this$02 = this.f12089b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context = this$02.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ActivityDialogModel activityDialogModel = this$02.f12090y;
                        C0404b.j(context, activityDialogModel.getRedirectType(), activityDialogModel.getRedirectParam());
                        this$02.c();
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
