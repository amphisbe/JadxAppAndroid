package c4;

import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0931p1;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1036A extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f12003A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final String f12004B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final String f12005C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C4.i f12006D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f12007E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.fragment.app.N f12008y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f12009z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1036A(androidx.fragment.app.N act, int i7, String totalSubsidy, String totalWithdrawn, String totalExtracted, C4.i onDone) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(totalSubsidy, "totalSubsidy");
        Intrinsics.checkNotNullParameter(totalWithdrawn, "totalWithdrawn");
        Intrinsics.checkNotNullParameter(totalExtracted, "totalExtracted");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        this.f12008y = act;
        this.f12009z = i7;
        this.f12003A = totalSubsidy;
        this.f12004B = totalWithdrawn;
        this.f12005C = totalExtracted;
        this.f12006D = onDone;
        this.f12007E = com.example.shortsky.common.language.e.b("kol_additional_subsidy", String.valueOf(i7));
    }

    public final int getIndex() {
        return this.f12009z;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.kol_subsidies_active_dialog;
    }

    public final W9.a getOnDone() {
        return this.f12006D;
    }

    public final String getTitle() {
        return this.f12007E;
    }

    public final String getTotalExtracted() {
        return this.f12005C;
    }

    public final String getTotalSubsidy() {
        return this.f12003A;
    }

    public final String getTotalWithdrawn() {
        return this.f12004B;
    }

    @Override // S3.d
    public final void t() {
        ((AbstractC0931p1) getBinding()).B(this);
        ImageView close = ((AbstractC0931p1) getBinding()).f11470r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1036A f12139b;

            {
                this.f12139b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C1036A this$0 = this.f12139b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        C1036A this$02 = this.f12139b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        com.facebook.appevents.g.x(this$02, new A4.b(this$02, null, 3));
                        break;
                }
                return J9.A.f4453a;
            }
        });
        if (Intrinsics.areEqual(this.f12005C, "0")) {
            ((AbstractC0931p1) getBinding()).f11471s.setAlpha(0.5f);
            ((AbstractC0931p1) getBinding()).f11471s.setEnabled(false);
        }
        ShapeTextView inviteBtn = ((AbstractC0931p1) getBinding()).f11471s;
        Intrinsics.checkNotNullExpressionValue(inviteBtn, "inviteBtn");
        final int i9 = 1;
        fc.a.A(inviteBtn, new W9.l(this) { // from class: c4.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1036A f12139b;

            {
                this.f12139b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C1036A this$0 = this.f12139b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        C1036A this$02 = this.f12139b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        com.facebook.appevents.g.x(this$02, new A4.b(this$02, null, 3));
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
