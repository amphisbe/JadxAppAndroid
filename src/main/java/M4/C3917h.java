package m4;

import E4.C0404b;
import Za.J;
import android.webkit.JavascriptInterface;
import androidx.view.LifecycleOwnerKt;
import com.example.shortsky.data.TurntableJiangliData;
import com.example.shortsky.modules.h5.H5Activity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.just.agentweb.AgentWeb;
import i4.C3670a;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import w1.AbstractC4549a;
import y2.AbstractC4670e;

/* JADX INFO: renamed from: m4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3917h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H5Activity f34492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AgentWeb f34493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f34494c;

    public C3917h(H5Activity activity, AgentWeb agentWeb) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(agentWeb, "agentWeb");
        this.f34492a = activity;
        this.f34493b = agentWeb;
        this.f34494c = "";
        T3.f fVar = new T3.f(0, new A4.a(this, 20));
        Observable observable = LiveEventBus.get(new String[]{"login_success"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(activity, fVar);
    }

    public final void a(Object obj, String str) {
        AgentWeb agentWeb = this.f34493b;
        if (obj == null) {
            y2.g.a(Z1.a.l("调用js方法", str));
            agentWeb.getJsAccessEntrace().quickCallJs(str);
        } else {
            String strI = AbstractC4670e.b().i(obj);
            y2.g.a(AbstractC4549a.h("调用js方法", str, "json:", strI));
            agentWeb.getJsAccessEntrace().quickCallJs(str, strI);
        }
    }

    @JavascriptInterface
    public final void getAppHeaders(String callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this.f34492a), null, null, new C3910a(this, callback, null), 3);
    }

    @JavascriptInterface
    public final void getLan(String callback, String json) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(json, "json");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this.f34492a), null, null, new C3911b(json, this, callback, null), 3);
    }

    @JavascriptInterface
    public final void login(String callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this.f34492a), null, null, new C3912c(this, callback, null), 3);
    }

    @JavascriptInterface
    public final void lookAd(String callback, String tag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this.f34492a), null, null, new C3913d(this, callback, null), 3);
    }

    @JavascriptInterface
    public final void onBack() {
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this.f34492a), null, null, new C3914e(this, null), 3);
    }

    @JavascriptInterface
    public final void showJiangliDialog(String json, int i7) {
        boolean z3 = false;
        Intrinsics.checkNotNullParameter(json, "json");
        H5Activity activity = this.f34492a;
        if (i7 != 1) {
            TurntableJiangliData turntableJiangliData = (TurntableJiangliData) AbstractC4670e.a(TurntableJiangliData.class, json);
            if (turntableJiangliData != null) {
                C0404b.q(activity, turntableJiangliData.getJinbiXinxi(), "draw_video", new C3670a(16), 20);
                return;
            }
            return;
        }
        J j = new J(10, json, this, z3);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter("draw_plaque", "position");
        boolean z7 = M3.b.f5630a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter("draw_plaque", "position");
        M3.b.c(0, j, activity, "draw_plaque");
    }

    @JavascriptInterface
    public final void showRecordDialog() {
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this.f34492a), null, null, new C3915f(2, null), 3);
    }

    @JavascriptInterface
    public final void showShareDialog() {
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this.f34492a), null, null, new C3916g(2, null), 3);
    }
}
