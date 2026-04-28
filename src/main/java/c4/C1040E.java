package c4;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b4.AbstractC0939r2;
import com.example.shortsky.model.AdType;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: c4.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1040E extends S3.d {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f12023J = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final CharSequence f12024A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final CharSequence f12025B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final String f12026C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Integer f12027D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final AdType f12028E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f12029F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final W9.l f12030G;
    public final W9.l H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final W9.l f12031I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Context f12032y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12033z;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1040E(Context context, String title, String str, String str2, String reward, Integer num, AdType adType, String confirmText, W9.l lVar, W9.l lVar2, int i7) {
        title = (i7 & 2) != 0 ? com.example.shortsky.common.language.e.a("receiving_title") : title;
        str = (i7 & 4) != 0 ? null : str;
        str2 = (i7 & 8) != 0 ? null : str2;
        num = (i7 & 32) != 0 ? null : num;
        adType = (i7 & 64) != 0 ? AdType.DEFAULT : adType;
        confirmText = (i7 & 128) != 0 ? com.example.shortsky.common.language.e.a("ok") : confirmText;
        lVar = (i7 & 256) != 0 ? null : lVar;
        lVar2 = (i7 & 1024) != 0 ? null : lVar2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Context contextI = context == null ? AbstractC4667b.i() : context;
        Intrinsics.checkNotNull(contextI);
        super(contextI);
        this.f12032y = context;
        this.f12033z = title;
        this.f12024A = str;
        this.f12025B = str2;
        this.f12026C = reward;
        this.f12027D = num;
        this.f12028E = adType;
        this.f12029F = confirmText;
        this.f12030G = lVar;
        this.H = null;
        this.f12031I = lVar2;
    }

    public final AdType getAdType() {
        return this.f12028E;
    }

    public final CharSequence getBottomText() {
        return this.f12025B;
    }

    public final Context getC() {
        return this.f12032y;
    }

    public final W9.l getCloseFun() {
        return this.H;
    }

    public final W9.l getConfirmOnClick() {
        return this.f12030G;
    }

    public final String getConfirmText() {
        return this.f12029F;
    }

    public final CharSequence getContent() {
        return this.f12024A;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.reward_dialog;
    }

    public final W9.l getOnDismissFun() {
        return this.f12031I;
    }

    public final String getReward() {
        return this.f12026C;
    }

    public final String getTitle() {
        return this.f12033z;
    }

    public final Integer getVipDay() {
        return this.f12027D;
    }

    @Override // S3.d, t8.f
    public final void n() {
        super.n();
        W9.l lVar = this.f12031I;
        if (lVar != null) {
            lVar.invoke(this);
        }
    }

    @Override // S3.d
    public final void t() {
        ((AbstractC0939r2) getBinding()).f11520A.setText(this.f12033z);
        ((AbstractC0939r2) getBinding()).f11526u.setText(this.f12029F);
        CharSequence charSequence = this.f12024A;
        if (charSequence == null) {
            ((AbstractC0939r2) getBinding()).f11531z.setVisibility(8);
        } else {
            ((AbstractC0939r2) getBinding()).f11531z.setText(charSequence);
        }
        CharSequence charSequence2 = this.f12025B;
        if (charSequence2 == null) {
            ((AbstractC0939r2) getBinding()).f11524s.setVisibility(8);
        } else {
            ((AbstractC0939r2) getBinding()).f11524s.setText(charSequence2);
        }
        Integer num = this.f12027D;
        boolean z3 = num != null && num.intValue() > 0;
        TextView coin = ((AbstractC0939r2) getBinding()).f11528w;
        Intrinsics.checkNotNullExpressionValue(coin, "coin");
        coin.setVisibility(z3 ? 8 : 0);
        LinearLayout coinLayout = ((AbstractC0939r2) getBinding()).f11530y;
        Intrinsics.checkNotNullExpressionValue(coinLayout, "coinLayout");
        coinLayout.setVisibility(z3 ? 0 : 8);
        LinearLayout vipLayout = ((AbstractC0939r2) getBinding()).f11521B;
        Intrinsics.checkNotNullExpressionValue(vipLayout, "vipLayout");
        vipLayout.setVisibility(z3 ? 0 : 8);
        String str = this.f12026C;
        if (z3) {
            ((AbstractC0939r2) getBinding()).f11522C.setText(com.example.shortsky.common.language.e.b("event_vip_days", String.valueOf(num)));
            ((AbstractC0939r2) getBinding()).f11529x.setText("+" + str + com.example.shortsky.common.language.e.a("coins"));
        } else {
            ((AbstractC0939r2) getBinding()).f11528w.setText("+" + str);
        }
        int i7 = AbstractC1039D.f12022a[this.f12028E.ordinal()];
        if (i7 == 1) {
            ((AbstractC0939r2) getBinding()).f11523r.setImageResource(R.drawable.pop_icon_btn_ad);
        } else if (i7 != 2) {
            ((AbstractC0939r2) getBinding()).f11523r.setVisibility(8);
        } else {
            ((AbstractC0939r2) getBinding()).f11523r.setImageResource(R.drawable.pop_icon_btn_news);
        }
        ShapeLinearLayout btn = ((AbstractC0939r2) getBinding()).f11525t;
        Intrinsics.checkNotNullExpressionValue(btn, "btn");
        final int i9 = 0;
        fc.a.A(btn, new W9.l(this) { // from class: c4.C

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1040E f12021b;

            {
                this.f12021b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C1040E this$0 = this.f12021b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        W9.l lVar = this$0.f12030G;
                        if (lVar == null) {
                            this$0.c();
                        } else {
                            lVar.invoke(this$0);
                        }
                        break;
                    default:
                        C1040E this$02 = this.f12021b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        W9.l lVar2 = this$02.H;
                        if (lVar2 != null) {
                            lVar2.invoke(this$02);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
        ImageView close = ((AbstractC0939r2) getBinding()).f11527v;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i10 = 1;
        fc.a.A(close, new W9.l(this) { // from class: c4.C

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1040E f12021b;

            {
                this.f12021b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C1040E this$0 = this.f12021b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        W9.l lVar = this$0.f12030G;
                        if (lVar == null) {
                            this$0.c();
                        } else {
                            lVar.invoke(this$0);
                        }
                        break;
                    default:
                        C1040E this$02 = this.f12021b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$02.c();
                        W9.l lVar2 = this$02.H;
                        if (lVar2 != null) {
                            lVar2.invoke(this$02);
                        }
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
