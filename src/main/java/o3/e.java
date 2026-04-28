package O3;

import E4.b0;
import android.app.Activity;
import com.example.shortsky.Config;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import com.example.shortsky.modules.launch.LaunchActivity;
import com.example.shortsky.modules.login.LoginActivity;
import com.facebook.appevents.n;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import kotlin.jvm.internal.Intrinsics;
import y2.s;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements s {
    @Override // y2.s
    public final void a(Activity activity) {
        String msg = "AdOpenTool onForeground " + (activity != null ? activity.getClass().getName() : null);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        if (!(activity instanceof P3.c)) {
            Intrinsics.checkNotNullParameter("AdOpenTool onForeground is not AppActivity", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if ((activity instanceof LaunchActivity) || (activity instanceof SubmitFeedbackActivity) || (activity instanceof LoginActivity)) {
            Intrinsics.checkNotNullParameter("AdOpenTool onForeground is teshu", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if (M3.b.f5630a || M3.c.f5634a) {
            Intrinsics.checkNotNullParameter("AdOpenTool onForeground loading", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if (M3.b.f5631b || M3.c.f5635b) {
            Intrinsics.checkNotNullParameter("AdOpenTool onForeground showing", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter("AdOpenTool showHotAd", "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        Config config = Config.INSTANCE;
        if (!config.getShowOpenScreenAdHot()) {
            Intrinsics.checkNotNullParameter("AdOpenTool showHotAd Config.showOpenScreenAdHot is false", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if (n.f19530b == null) {
            Intrinsics.checkNotNullParameter("AdOpenTool showHotAd kpAd == null", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if (n.f19532d > 0) {
            if (System.currentTimeMillis() - n.f19532d < ((long) config.getHotInterval()) * 1000) {
                Intrinsics.checkNotNullParameter("AdOpenTool showHotAd interval", "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                return;
            }
        }
        b0 b0Var = b0.f2232a;
        if (b0.n()) {
            Intrinsics.checkNotNullParameter("AdOpenTool showHotAd UserTools.isVip", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        } else {
            N3.b bVar = n.f19530b;
            if (bVar != null) {
                bVar.a(activity, new Z5.e(11));
            }
        }
    }
}
