package g4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lg4/s;", "Lh0/m;", "DB", "Lcom/bytedance/sdk/shortplay/api/ShortPlayFragment;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAliShortPlayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliShortPlayFragment.kt\ncom/example/shortsky/modules/drama/ali/AliShortPlayFragment\n+ 2 ImmersionBar.kt\ncom/gyf/immersionbar/ktx/ImmersionBarKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n*L\n1#1,135:1\n22#2,2:136\n1#3:138\n143#4:139\n137#4,7:140\n*S KotlinDebug\n*F\n+ 1 AliShortPlayFragment.kt\ncom/example/shortsky/modules/drama/ali/AliShortPlayFragment\n*L\n74#1:136,2\n74#1:138\n133#1:139\n133#1:140,7\n*E\n"})
public abstract class s<DB extends AbstractC3574m> extends ShortPlayFragment {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public AbstractC3574m f32312E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f32313F = true;

    public abstract void l();

    public final AbstractC3574m m() {
        AbstractC3574m abstractC3574m = this.f32312E;
        if (abstractC3574m != null) {
            return abstractC3574m;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public abstract void n();

    public abstract P3.e o();

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AbstractC3574m abstractC3574mC = AbstractC3565d.c(inflater, p(), viewGroup, false);
        Intrinsics.checkNotNullParameter(abstractC3574mC, "<set-?>");
        this.f32312E = abstractC3574mC;
        AbstractC3574m abstractC3574mM = m();
        abstractC3574mM.t(getViewLifecycleOwner());
        abstractC3574mM.x(1, o());
        abstractC3574mM.c();
        abstractC3574mM.f32523d.setOnClickListener(new P3.a(2));
        return m().f32523d;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m().y();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        q(this.f32313F);
        this.f32313F = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        l();
        n();
    }

    public abstract int p();

    public void q(boolean z3) {
    }
}
