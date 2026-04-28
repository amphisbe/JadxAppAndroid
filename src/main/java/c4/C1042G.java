package c4;

import E4.b0;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import b4.J2;
import com.example.shortsky.Config;
import com.example.shortsky.data.ShareData;
import com.example.shortsky.modules.invite.InviteFriendsActivity;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.toast.Toaster;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: c4.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1042G extends S3.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f12036A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f12037B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f12038y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12039z;

    public C1042G(String url, int i7) {
        ShareData shareData;
        boolean z3 = (i7 & 1) != 0;
        if ((i7 & 2) != 0 && ((shareData = Config.INSTANCE.getShareData()) == null || (url = shareData.getUrl()) == null)) {
            url = "";
        }
        Intrinsics.checkNotNullParameter(url, "url");
        this.f12038y = z3;
        this.f12039z = url;
        r(new W3.a(10));
        this.f12036A = "";
    }

    public final int getIndex() {
        return this.f12037B;
    }

    @Override // S3.c
    public int getLayoutId() {
        return R.layout.share_dialog;
    }

    public final String getShareContent() {
        return this.f12036A;
    }

    public final boolean getShowInviteTips() {
        return this.f12038y;
    }

    @Override // S3.c
    public final void s() {
        String inviteTotalRewardCoin;
        final int i7 = 8;
        final int i9 = 0;
        LinearLayout inviteTipsLayout = ((J2) getBinding()).f10820w;
        Intrinsics.checkNotNullExpressionValue(inviteTipsLayout, "inviteTipsLayout");
        b0 b0Var = b0.f2232a;
        inviteTipsLayout.setVisibility((b0.j() || !this.f12038y || b0.k()) ? 8 : 0);
        ShareData shareData = Config.INSTANCE.getShareData();
        if (shareData == null || (inviteTotalRewardCoin = shareData.getInviteTotalRewardCoin()) == null) {
            inviteTotalRewardCoin = "";
        }
        ((J2) getBinding()).f10819v.setText(C8.a.u(com.example.shortsky.common.language.e.b("kol_total_friends_get", inviteTotalRewardCoin), inviteTotalRewardCoin, new W3.a(9)));
        LinearLayout inviteTipsLayout2 = ((J2) getBinding()).f10820w;
        Intrinsics.checkNotNullExpressionValue(inviteTipsLayout2, "inviteTipsLayout");
        fc.a.A(inviteTipsLayout2, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i10 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
        u();
        ((J2) getBinding()).f10813B.setText(this.f12039z);
        ShapeLinearLayout switchText = ((J2) getBinding()).f10822y;
        Intrinsics.checkNotNullExpressionValue(switchText, "switchText");
        final int i10 = 1;
        fc.a.A(switchText, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i102 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
        ImageView close = ((J2) getBinding()).f10815r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i11 = 2;
        fc.a.A(close, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i11) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i102 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
        ShapeLinearLayout copy = ((J2) getBinding()).f10817t;
        Intrinsics.checkNotNullExpressionValue(copy, "copy");
        final int i12 = 3;
        fc.a.A(copy, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i12) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i102 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
        ImageView twitter = ((J2) getBinding()).f10812A;
        Intrinsics.checkNotNullExpressionValue(twitter, "twitter");
        final int i13 = 4;
        fc.a.A(twitter, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i13) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i102 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
        ImageView facebook = ((J2) getBinding()).f10818u;
        Intrinsics.checkNotNullExpressionValue(facebook, "facebook");
        final int i14 = 5;
        fc.a.A(facebook, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i14) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i102 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
        ImageView whatsapp = ((J2) getBinding()).f10814C;
        Intrinsics.checkNotNullExpressionValue(whatsapp, "whatsapp");
        final int i15 = 6;
        fc.a.A(whatsapp, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i15) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i102 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
        ImageView telegram = ((J2) getBinding()).f10823z;
        Intrinsics.checkNotNullExpressionValue(telegram, "telegram");
        final int i16 = 7;
        fc.a.A(telegram, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i16) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i102 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
        ImageView others = ((J2) getBinding()).f10821x;
        Intrinsics.checkNotNullExpressionValue(others, "others");
        fc.a.A(others, new W9.l(this) { // from class: c4.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1042G f12035b;

            {
                this.f12035b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                J9.A a3 = J9.A.f4453a;
                C1042G this$0 = this.f12035b;
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i102 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.f12037B++;
                        this$0.u();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        String text = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AbstractC4667b.d().getPackageName(), text));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("copy_successful"));
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context2 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String str = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        fc.a.D(context2, "com.twitter.android", str);
                        break;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context3 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String str2 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        fc.a.D(context3, FbValidationUtils.FB_PACKAGE, str2);
                        break;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context4 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String str3 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context4, "context");
                        fc.a.D(context4, "com.whatsapp", str3);
                        break;
                    case 7:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context5 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String str4 = this$0.f12036A;
                        Intrinsics.checkNotNullParameter(context5, "context");
                        fc.a.D(context5, "org.telegram.messenger", str4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Context context6 = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        fc.a.D(context6, null, this$0.f12036A);
                        break;
                }
                return a3;
            }
        });
    }

    public final void setIndex(int i7) {
        this.f12037B = i7;
    }

    public final void setShareContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f12036A = str;
    }

    public final void u() {
        ShareData shareData = Config.INSTANCE.getShareData();
        if (shareData != null) {
            List<String> desc = shareData.getDesc();
            int size = this.f12037B % shareData.getDesc().size();
            String str = (size < 0 || size >= desc.size()) ? "" : desc.get(size);
            ((J2) getBinding()).f10816s.setText(str);
            this.f12036A = str + "\n" + this.f12039z;
        }
    }
}
