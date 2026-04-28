package c4;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b4.U;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1064l extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final long f12103A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final W9.l f12104B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f12105C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12106y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f12107z;

    public C1064l(String jinbi, int i7, long j, W9.l onComplete) {
        Intrinsics.checkNotNullParameter(jinbi, "jinbi");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        this.f12106y = jinbi;
        this.f12107z = i7;
        this.f12103A = j;
        this.f12104B = onComplete;
    }

    public final int getDiamond() {
        return this.f12107z;
    }

    public final String getJinbi() {
        return this.f12106y;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.download_ad_dialog;
    }

    public final W9.l getOnComplete() {
        return this.f12104B;
    }

    public final long getPlayTime() {
        return this.f12103A;
    }

    public final void setIng(boolean z3) {
        this.f12105C = z3;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((U) getBinding()).f10987s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1064l f12100b;

            {
                this.f12100b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1064l this$0 = this.f12100b;
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                            Activity activity = this$0.getActivity();
                            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                            V6.c cVar = new V6.c(this$0, 27);
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter("play_video", "position");
                            boolean z3 = M3.c.f5634a;
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter("play_video", "position");
                            M3.c.b(0, cVar, activity, "play_video");
                        } else {
                            this$0.f12104B.invoke(this$0);
                        }
                        break;
                }
                return a3;
            }
        });
        ((U) getBinding()).f10991w.setText("+" + this.f12106y);
        ((U) getBinding()).f10988t.setText(com.example.shortsky.common.language.e.b("pop_downloads_desc", String.valueOf(this.f12103A / ((long) 60))));
        int i9 = this.f12107z;
        if (i9 > 0) {
            ImageView add = ((U) getBinding()).f10986r;
            Intrinsics.checkNotNullExpressionValue(add, "add");
            add.setVisibility(0);
            ((U) getBinding()).f10989u.setText("+" + i9);
            TextView diamond = ((U) getBinding()).f10989u;
            Intrinsics.checkNotNullExpressionValue(diamond, "diamond");
            diamond.setVisibility(0);
        }
        ShapeLinearLayout downloads = ((U) getBinding()).f10990v;
        Intrinsics.checkNotNullExpressionValue(downloads, "downloads");
        final int i10 = 1;
        fc.a.A(downloads, new W9.l(this) { // from class: c4.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1064l f12100b;

            {
                this.f12100b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1064l this$0 = this.f12100b;
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                            Activity activity = this$0.getActivity();
                            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                            V6.c cVar = new V6.c(this$0, 27);
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter("play_video", "position");
                            boolean z3 = M3.c.f5634a;
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter("play_video", "position");
                            M3.c.b(0, cVar, activity, "play_video");
                        } else {
                            this$0.f12104B.invoke(this$0);
                        }
                        break;
                }
                return a3;
            }
        });
    }
}
