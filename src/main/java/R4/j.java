package r4;

import E4.C0404b;
import J9.A;
import W9.p;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.example.shortsky.Config;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements p {
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new j(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        jVar.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        Calendar calendar = Calendar.getInstance();
        Config config = Config.INSTANCE;
        if (config.getInstallationDate().length() == 0) {
            Date time = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            config.setInstallationDate(C0404b.e(time, 2));
            y2.g.a(Z1.a.l("reportRetentionD1Event: 存入今天时间 ", config.getInstallationDate()));
        } else {
            calendar.add(5, -1);
            Date time2 = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
            String strE = C0404b.e(time2, 2);
            y2.g.a(Z1.a.l("reportRetentionD1Event: 昨天时间 ", strE));
            if (Intrinsics.areEqual(config.getInstallationDate(), strE) && !config.getEventSecondStayState()) {
                config.setEventSecondStayState(true);
                y2.g.a("reportRetentionD1Event: 昨天时间与安装时间相同");
                Adjust.trackEvent(new AdjustEvent("2wviuu"));
            }
        }
        return A.f4453a;
    }
}
