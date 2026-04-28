package Wb;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import dc.C3340k;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0636c[] f8176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f8177b;

    static {
        C0636c c0636c = new C0636c(C0636c.f8156i, "");
        C3340k c3340k = C0636c.f8153f;
        C0636c c0636c2 = new C0636c(c3340k, "GET");
        C0636c c0636c3 = new C0636c(c3340k, "POST");
        C3340k c3340k2 = C0636c.f8154g;
        C0636c c0636c4 = new C0636c(c3340k2, "/");
        C0636c c0636c5 = new C0636c(c3340k2, "/index.html");
        C3340k c3340k3 = C0636c.f8155h;
        C0636c c0636c6 = new C0636c(c3340k3, "http");
        C0636c c0636c7 = new C0636c(c3340k3, "https");
        C3340k c3340k4 = C0636c.f8152e;
        C0636c[] c0636cArr = {c0636c, c0636c2, c0636c3, c0636c4, c0636c5, c0636c6, c0636c7, new C0636c(c3340k4, "200"), new C0636c(c3340k4, "204"), new C0636c(c3340k4, "206"), new C0636c(c3340k4, "304"), new C0636c(c3340k4, "400"), new C0636c(c3340k4, "404"), new C0636c(c3340k4, "500"), new C0636c("accept-charset", ""), new C0636c("accept-encoding", "gzip, deflate"), new C0636c("accept-language", ""), new C0636c("accept-ranges", ""), new C0636c("accept", ""), new C0636c("access-control-allow-origin", ""), new C0636c("age", ""), new C0636c("allow", ""), new C0636c("authorization", ""), new C0636c("cache-control", ""), new C0636c("content-disposition", ""), new C0636c("content-encoding", ""), new C0636c("content-language", ""), new C0636c("content-length", ""), new C0636c("content-location", ""), new C0636c("content-range", ""), new C0636c("content-type", ""), new C0636c("cookie", ""), new C0636c("date", ""), new C0636c(DownloadModel.ETAG, ""), new C0636c("expect", ""), new C0636c("expires", ""), new C0636c(IPortraitService.FROM, ""), new C0636c(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, ""), new C0636c("if-match", ""), new C0636c("if-modified-since", ""), new C0636c("if-none-match", ""), new C0636c("if-range", ""), new C0636c("if-unmodified-since", ""), new C0636c("last-modified", ""), new C0636c("link", ""), new C0636c("location", ""), new C0636c("max-forwards", ""), new C0636c("proxy-authenticate", ""), new C0636c("proxy-authorization", ""), new C0636c("range", ""), new C0636c("referer", ""), new C0636c(ToolBar.REFRESH, ""), new C0636c("retry-after", ""), new C0636c("server", ""), new C0636c("set-cookie", ""), new C0636c("strict-transport-security", ""), new C0636c("transfer-encoding", ""), new C0636c("user-agent", ""), new C0636c("vary", ""), new C0636c("via", ""), new C0636c("www-authenticate", "")};
        f8176a = c0636cArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i7 = 0; i7 < 61; i7++) {
            if (!linkedHashMap.containsKey(c0636cArr[i7].f8157a)) {
                linkedHashMap.put(c0636cArr[i7].f8157a, Integer.valueOf(i7));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(result)");
        f8177b = mapUnmodifiableMap;
    }

    public static void a(C3340k name) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        int iD = name.d();
        for (int i7 = 0; i7 < iD; i7++) {
            byte bI = name.i(i7);
            if (65 <= bI && bI < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(name.r()));
            }
        }
    }
}
