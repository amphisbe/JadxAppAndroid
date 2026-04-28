package I4;

import a5.AbstractC0702b;
import com.facebook.H;
import com.facebook.internal.E;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f3956a = AbstractC0702b.u(200, 202);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f3957b = AbstractC0702b.u(503, 504, Integer.valueOf(CommonGatewayClient.CODE_TOO_MANY_REQUESTS));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j f3958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static List f3959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f3960e;

    public static final void a(String datasetID, String url, String accessKey) {
        Intrinsics.checkNotNullParameter(datasetID, "datasetID");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        B8.c cVar = E.f19623c;
        B8.c.p(H.f19426d, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", datasetID, url, accessKey);
        j jVar = new j(datasetID, url, accessKey);
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        f3958c = jVar;
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        f3959d = arrayList;
    }

    public static List b() {
        List list = f3959d;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transformedEvents");
        throw null;
    }
}
