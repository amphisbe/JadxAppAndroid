package P3;

import C1.p;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.gyf.immersionbar.h;
import com.gyf.immersionbar.m;
import com.gyf.immersionbar.n;
import com.gyf.immersionbar.o;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LP3/d;", "Lh0/m;", "DB", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppFragment.kt\ncom/example/shortsky/common/base/AppFragment\n+ 2 ImmersionBar.kt\ncom/gyf/immersionbar/ktx/ImmersionBarKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n*L\n1#1,133:1\n22#2,2:134\n1#3:136\n143#4:137\n137#4,7:138\n*S KotlinDebug\n*F\n+ 1 AppFragment.kt\ncom/example/shortsky/common/base/AppFragment\n*L\n72#1:134,2\n72#1:136\n131#1:137\n131#1:138,7\n*E\n"})
public abstract class d<DB extends AbstractC3574m> extends Fragment {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public AbstractC3574m f6309E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f6310F = true;

    public static void s(d dVar, LinearLayout linearLayout, int i7) {
        if ((i7 & 2) != 0) {
            linearLayout = null;
        }
        n nVar = m.f20737a;
        nVar.getClass();
        if (dVar.getActivity() == null) {
            throw new NullPointerException("fragment.getActivity() is null");
        }
        StringBuilder sbB = AbstractC4428f.b(nVar.f20738a + dVar.getClass().getName());
        sbB.append(System.identityHashCode(dVar));
        sbB.append(".tag.notOnly.");
        o oVarB = nVar.b(dVar.getChildFragmentManager(), sbB.toString());
        if (oVarB.f20744E == null) {
            oVarB.f20744E = new p(dVar);
        }
        h hVar = (h) oVarB.f20744E.f781b;
        Intrinsics.checkNotNullExpressionValue(hVar, "this");
        com.gyf.immersionbar.b bVar = hVar.f20730h;
        bVar.f20702b = false;
        bVar.getClass();
        hVar.f20730h.getClass();
        if (linearLayout != null) {
            if (hVar.f20732l == 0) {
                hVar.f20732l = 1;
            }
            com.gyf.immersionbar.b bVar2 = hVar.f20730h;
            bVar2.f20705e = linearLayout;
            bVar2.f20703c = true;
        }
        hVar.d();
    }

    public abstract void l();

    public final AbstractC3574m m() {
        AbstractC3574m abstractC3574m = this.f6309E;
        if (abstractC3574m != null) {
            return abstractC3574m;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public abstract void n();

    public abstract e o();

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AbstractC3574m abstractC3574mC = AbstractC3565d.c(inflater, p(), viewGroup, false);
        Intrinsics.checkNotNullParameter(abstractC3574mC, "<set-?>");
        this.f6309E = abstractC3574mC;
        AbstractC3574m abstractC3574mM = m();
        abstractC3574mM.t(getViewLifecycleOwner());
        abstractC3574mM.x(1, o());
        abstractC3574mM.c();
        abstractC3574mM.f32523d.setOnClickListener(new a(1));
        return m().f32523d;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m().y();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        r(this.f6310F);
        this.f6310F = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        l();
        q();
        n();
    }

    public abstract int p();

    public void q() {
    }

    public void r(boolean z3) {
    }
}
