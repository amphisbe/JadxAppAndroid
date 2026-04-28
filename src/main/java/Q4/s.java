package q4;

import E4.C0404b;
import E4.b0;
import J9.A;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelLazy;
import b4.AbstractC0903i1;
import ba.z;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.Contact;
import com.example.shortsky.modules.h5.H5Activity;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeLinearLayout;
import e4.C3357e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4040b;
import o4.C4113f;
import o4.C4118k;
import ob.X;
import pa.C4227c;
import r6.C4350b;
import t3.EnumC4439a;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lq4/s;", "LP3/d;", "Lb4/i1;", "<init>", "()V", "n7/b", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInviteFriendsKolFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviteFriendsKolFragment.kt\ncom/example/shortsky/modules/invite/InviteFriendsKolFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 6 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n106#2,15:162\n54#3,12:177\n256#4,2:189\n13#5,6:191\n13#5,6:208\n705#6,4:197\n243#6,6:202\n243#6,6:214\n1#7:201\n*S KotlinDebug\n*F\n+ 1 InviteFriendsKolFragment.kt\ncom/example/shortsky/modules/invite/InviteFriendsKolFragment\n*L\n40#1:162,15\n42#1:177,12\n62#1:189,2\n91#1:191,6\n128#1:208,6\n113#1:197,4\n93#1:202,6\n131#1:214,6\n113#1:201\n*E\n"})
public final class s extends P3.d<AbstractC0903i1> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f36307G;
    public final D2.n H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ z[] f36306J = {com.mbridge.msdk.video.bt.component.e.d(s.class, "showBack", "getShowBack()Z", 0)};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C4040b f36305I = new C4040b();

    public s() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new j(new j(this, 2), 3));
        this.f36307G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(u.class), new C3357e(gVarK, 7), new r(this, gVarK), new q(gVarK));
        this.H = com.bumptech.glide.e.x(new C4118k(4));
    }

    @Override // P3.d
    public final void l() {
        final int i7 = 0;
        final int i9 = 1;
        ((AbstractC0903i1) m()).f11307C.setOnTitleBarListener(new C4227c(this, 1));
        TitleBar topBar = ((AbstractC0903i1) m()).f11307C;
        Intrinsics.checkNotNullExpressionValue(topBar, "topBar");
        z[] zVarArr = f36306J;
        z zVar = zVarArr[0];
        D2.n nVar = this.H;
        topBar.setVisibility(((Boolean) nVar.b(this, zVar)).booleanValue() ? 0 : 8);
        if (((Boolean) nVar.b(this, zVarArr[0])).booleanValue()) {
            TitleBar topBar2 = ((AbstractC0903i1) m()).f11307C;
            Intrinsics.checkNotNullExpressionValue(topBar2, "topBar");
            fc.a.B(topBar2);
        }
        FrameLayout inviteBtn = ((AbstractC0903i1) m()).f11311t;
        Intrinsics.checkNotNullExpressionValue(inviteBtn, "inviteBtn");
        C0404b.o(inviteBtn, 0.0f, 0L, 0, 30);
        LinearLayout promoTip = ((AbstractC0903i1) m()).f11315x;
        Intrinsics.checkNotNullExpressionValue(promoTip, "promoTip");
        fc.a.A(promoTip, new W9.l(this) { // from class: q4.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ s f36299b;

            {
                this.f36299b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                s this$0 = this.f36299b;
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C4040b c4040b = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        Context contextRequireContext = this$0.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        String str = this$0.o().k;
                        c4350b.getClass();
                        C4350b.w(contextRequireContext, str, "");
                        break;
                    case 1:
                        C4040b c4040b2 = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Contact contact = (Contact) this$0.o().f36316g.getValue();
                        if (contact != null) {
                            Context context = this$0.requireContext();
                            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                            String url = contact.getAccountLink();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(url, "url");
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        break;
                    default:
                        C4040b c4040b3 = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Contact contact2 = (Contact) this$0.o().f36317h.getValue();
                        if (contact2 != null) {
                            Context context2 = this$0.requireContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "requireContext(...)");
                            String url2 = contact2.getAccountLink();
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(url2, "url");
                            try {
                                context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url2)));
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        break;
                }
                return a3;
                return a3;
            }
        });
        FrameLayout inviteBtn2 = ((AbstractC0903i1) m()).f11311t;
        Intrinsics.checkNotNullExpressionValue(inviteBtn2, "inviteBtn");
        fc.a.A(inviteBtn2, new X(13));
        LinearLayout inviteNum = ((AbstractC0903i1) m()).f11313v;
        Intrinsics.checkNotNullExpressionValue(inviteNum, "inviteNum");
        fc.a.A(inviteNum, new X(14));
        TextView textView = ((AbstractC0903i1) m()).f11312u;
        b0 b0Var = b0.f2232a;
        textView.setText(b0.f());
        TextView inviteCode = ((AbstractC0903i1) m()).f11312u;
        Intrinsics.checkNotNullExpressionValue(inviteCode, "inviteCode");
        fc.a.A(inviteCode, new X(15));
        RecyclerView rv = ((AbstractC0903i1) m()).f11317z;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.s(rv, 3, 6);
        int iP = AbstractC4667b.p(12);
        EnumC4439a orientation = EnumC4439a.f37430b;
        Intrinsics.checkNotNullParameter(rv, "<this>");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        fc.a.m(rv, new Y.f(iP, orientation));
        fc.a.C(rv, new n(this, i9));
        RecyclerView ruleRv = ((AbstractC0903i1) m()).f11316y;
        Intrinsics.checkNotNullExpressionValue(ruleRv, "ruleRv");
        fc.a.v(ruleRv, 11);
        fc.a.m(ruleRv, new X(16));
        fc.a.C(ruleRv, new C4113f(10));
        ShapeLinearLayout contact1 = ((AbstractC0903i1) m()).f11309r;
        Intrinsics.checkNotNullExpressionValue(contact1, "contact1");
        fc.a.A(contact1, new W9.l(this) { // from class: q4.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ s f36299b;

            {
                this.f36299b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                s this$0 = this.f36299b;
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C4040b c4040b = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        Context contextRequireContext = this$0.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        String str = this$0.o().k;
                        c4350b.getClass();
                        C4350b.w(contextRequireContext, str, "");
                        break;
                    case 1:
                        C4040b c4040b2 = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Contact contact = (Contact) this$0.o().f36316g.getValue();
                        if (contact != null) {
                            Context context = this$0.requireContext();
                            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                            String url = contact.getAccountLink();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(url, "url");
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        break;
                    default:
                        C4040b c4040b3 = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Contact contact2 = (Contact) this$0.o().f36317h.getValue();
                        if (contact2 != null) {
                            Context context2 = this$0.requireContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "requireContext(...)");
                            String url2 = contact2.getAccountLink();
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(url2, "url");
                            try {
                                context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url2)));
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        break;
                }
                return a3;
                return a3;
            }
        });
        ShapeLinearLayout contact2 = ((AbstractC0903i1) m()).f11310s;
        Intrinsics.checkNotNullExpressionValue(contact2, "contact2");
        final int i10 = 2;
        fc.a.A(contact2, new W9.l(this) { // from class: q4.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ s f36299b;

            {
                this.f36299b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                s this$0 = this.f36299b;
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C4040b c4040b = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        Context contextRequireContext = this$0.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        String str = this$0.o().k;
                        c4350b.getClass();
                        C4350b.w(contextRequireContext, str, "");
                        break;
                    case 1:
                        C4040b c4040b2 = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Contact contact = (Contact) this$0.o().f36316g.getValue();
                        if (contact != null) {
                            Context context = this$0.requireContext();
                            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                            String url = contact.getAccountLink();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(url, "url");
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        break;
                    default:
                        C4040b c4040b3 = s.f36305I;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Contact contact22 = (Contact) this$0.o().f36317h.getValue();
                        if (contact22 != null) {
                            Context context2 = this$0.requireContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "requireContext(...)");
                            String url2 = contact22.getAccountLink();
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(url2, "url");
                            try {
                                context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url2)));
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        break;
                }
                return a3;
                return a3;
            }
        });
    }

    @Override // P3.d
    public final void n() {
        StateLayout stateLayout = ((AbstractC0903i1) m()).f11305A;
        n block = new n(this, 0);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.d
    public final int p() {
        return R.layout.invite_friends_kol_fragment;
    }

    @Override // P3.d
    public final void r(boolean z3) {
        if (z3) {
            return;
        }
        StateLayout stateLayout = ((AbstractC0903i1) m()).f11305A;
        stateLayout.getClass();
        StateLayout.j(stateLayout, null, true, false, 5);
    }

    @Override // P3.d
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final u o() {
        return (u) this.f36307G.getValue();
    }
}
