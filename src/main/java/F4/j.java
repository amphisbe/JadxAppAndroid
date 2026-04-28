package F4;

import com.android.installreferrer.api.InstallReferrerClient;
import com.example.shortsky.Config;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InstallReferrerClient f2945a;

    public static void c(String str) {
        String msg = "parseChannel " + str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        if (Intrinsics.areEqual(str, "") || Intrinsics.areEqual(str, "unknown")) {
            return;
        }
        List listD0 = u.d0(str, new String[]{"_"}, 0, 6);
        if (listD0.size() > 1) {
            Config.INSTANCE.setChannelId((String) listD0.get(1));
        }
        String msg2 = "parseChannel " + Config.INSTANCE.getChannelId();
        Intrinsics.checkNotNullParameter(msg2, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c2  */
    @Override // F4.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(android.app.Activity r17, N9.d r18) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F4.j.a(android.app.Activity, N9.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(com.example.shortsky.model.AdjModel r12, P9.c r13) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F4.j.b(com.example.shortsky.model.AdjModel, P9.c):java.lang.Object");
    }
}
