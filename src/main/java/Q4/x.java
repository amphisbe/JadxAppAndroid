package q4;

import E4.b0;
import android.widget.LinearLayout;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.view.ViewModelLazy;
import b4.AbstractC0911k1;
import ba.z;
import com.formal.shortsky.R;
import e4.C3357e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4039a;
import n7.C4040b;
import n7.C4041c;
import o4.C4118k;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lq4/x;", "LP3/d;", "Lb4/k1;", "<init>", "()V", "n7/c", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInviteFriendsOrKolFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviteFriendsOrKolFragment.kt\ncom/example/shortsky/modules/invite/InviteFriendsOrKolFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n*L\n1#1,80:1\n106#2,15:81\n54#3,12:96\n*S KotlinDebug\n*F\n+ 1 InviteFriendsOrKolFragment.kt\ncom/example/shortsky/modules/invite/InviteFriendsOrKolFragment\n*L\n15#1:81,15\n19#1:96,12\n*E\n"})
public final class x extends P3.d<AbstractC0911k1> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f36335G;
    public P3.d H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final D2.n f36336I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final /* synthetic */ z[] f36334K = {com.mbridge.msdk.video.bt.component.e.d(x.class, "showBack", "getShowBack()Z", 0)};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C4041c f36333J = new C4041c();

    public x() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new j(new j(this, 4), 5));
        this.f36335G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(y.class), new C3357e(gVarK, 8), new w(this, gVarK), new v(gVarK));
        this.f36336I = com.bumptech.glide.e.x(new C4118k(5));
    }

    @Override // P3.d
    public final void l() {
        t();
    }

    @Override // P3.d
    public final void n() {
    }

    @Override // P3.d
    public final P3.e o() {
        return (y) this.f36335G.getValue();
    }

    @Override // P3.d
    public final int p() {
        return R.layout.invite_friends_or_kol_fragment;
    }

    @Override // P3.d
    public final void q() {
        t4.h.f37452d.observe(getViewLifecycleOwner(), new A4.d(new A4.a(this, 26), (char) 0));
    }

    @Override // P3.d
    public final void r(boolean z3) {
        t4.h hVar = t4.h.f37449a;
        LinearLayout rightLayout = ((AbstractC0911k1) m()).f11382s;
        Intrinsics.checkNotNullExpressionValue(rightLayout, "rightLayout");
        t4.h.a(rightLayout, (List) t4.h.f37452d.getValue(), "invite");
        if (z3) {
            return;
        }
        t();
    }

    public final void t() {
        P3.d mVar;
        b0 b0Var = b0.f2232a;
        boolean z3 = b0.f2233b.isKol() == 1;
        D2.n nVar = this.f36336I;
        z[] zVarArr = f36334K;
        if (z3 && !(this.H instanceof s)) {
            C4040b c4040b = s.f36305I;
            Boolean bool = (Boolean) nVar.b(this, zVarArr[0]);
            bool.booleanValue();
            c4040b.getClass();
            mVar = new s();
            com.bumptech.glide.d.B0(mVar, new J9.j("showBack", bool));
        } else if (b0.f2233b.isKol() == 1 || (this.H instanceof m)) {
            mVar = null;
        } else {
            C4039a c4039a = m.f36293I;
            Boolean bool2 = (Boolean) nVar.b(this, zVarArr[0]);
            bool2.booleanValue();
            c4039a.getClass();
            mVar = new m();
            com.bumptech.glide.d.B0(mVar, new J9.j("showBack", bool2));
        }
        if (mVar == null) {
            return;
        }
        AbstractC0766i0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C0749a c0749a = new C0749a(childFragmentManager);
        c0749a.d(mVar, R.id.fragmentContainer);
        c0749a.h(true, true);
        this.H = mVar;
    }
}
