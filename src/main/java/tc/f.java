package tc;

import Pb.I;
import Pb.J;
import Pb.K;
import Pb.L;
import Pb.S;
import java.io.File;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import n7.C4039a;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends e {
    public static void S(f fVar, String key, File file) {
        String strGuessContentTypeFromName;
        J jB = null;
        String name = file != null ? file.getName() : null;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        if (file == null) {
            return;
        }
        C4039a upFile = new C4039a();
        Intrinsics.checkNotNullParameter(upFile, "upFile");
        int i7 = wc.a.f38662a;
        if (name != null && (strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(name.substring(name.lastIndexOf(".") + 1))) != null) {
            Pattern pattern = J.f6422d;
            jB = I.b(strGuessContentTypeFromName);
        }
        S requestBody = new S(file, jB);
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        K part = T8.a.h(key, name, requestBody);
        Intrinsics.checkNotNullExpressionValue(part, "part(...)");
        Intrinsics.checkNotNullParameter(part, "part");
        b bVar = (b) fVar.f37705e;
        if (bVar.f37701i == null) {
            bVar.f37701i = new ArrayList();
            if (bVar.f37700h == null) {
                bVar.f37700h = L.f6429e;
            }
        }
        bVar.f37701i.add(part);
    }

    public void Q(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        b bVar = (b) this.f37705e;
        for (Map.Entry entry : map.entrySet()) {
            bVar.a(entry.getValue(), (String) entry.getKey());
        }
    }

    public void R(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(map, "map");
        a aVar = this.f37705e;
        for (Map.Entry entry : map.entrySet()) {
            qc.b bVar = new qc.b((String) entry.getKey(), entry.getValue());
            if (aVar.f37697e == null) {
                aVar.f37697e = new ArrayList();
            }
            aVar.f37697e.add(bVar);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type R of rxhttp.wrapper.param.RxHttp");
    }

    public void T(String key, List files) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(files, "files");
        for (Object obj : files) {
            if (obj instanceof File) {
                S(this, key, (File) obj);
            } else if (obj instanceof String) {
                String str = (String) obj;
                Intrinsics.checkNotNullParameter(key, "key");
                if (str != null) {
                    S(this, key, new File(str));
                }
            } else if (obj != null) {
                throw new IllegalArgumentException("Incoming data type exception, it must be String or File");
            }
        }
    }
}
