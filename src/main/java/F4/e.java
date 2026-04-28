package F4;

import K9.p;
import android.net.Uri;
import com.example.shortsky.Config;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f2933a = p.f0(new a(0), new j(), new a(1));

    public static void a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        y2.g.a("handleUri: " + uri);
        String queryParameter = uri.getQueryParameter("drama_id");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("episode");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("type");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        if (queryParameter.length() > 0) {
            Config config = Config.INSTANCE;
            Long lR0 = u.r0(queryParameter);
            config.setChannelDramaId(lR0 != null ? lR0.longValue() : 0L);
        }
        if (queryParameter.length() > 0) {
            Config config2 = Config.INSTANCE;
            Integer numQ0 = u.q0(queryParameter2);
            config2.setChannelDramaIndex(numQ0 != null ? numQ0.intValue() : 1);
        }
        if (queryParameter3.length() > 0) {
            Config.INSTANCE.setTzType(queryParameter3);
        }
        String queryParameter4 = uri.getQueryParameter("uuid");
        if (queryParameter4 == null) {
            queryParameter4 = "";
        }
        String queryParameter5 = uri.getQueryParameter("channel_id");
        if (queryParameter5 == null) {
            queryParameter5 = "";
        }
        String queryParameter6 = uri.getQueryParameter("delivery_param");
        String str = queryParameter6 != null ? queryParameter6 : "";
        if (queryParameter4.length() > 0) {
            Config.INSTANCE.setChannelUUID(queryParameter4);
        }
        if (str.length() > 0) {
            Config.INSTANCE.setDeliveryParam(str);
        }
        if (queryParameter5.length() > 0) {
            Config.INSTANCE.setChannelId(queryParameter5);
        }
    }
}
