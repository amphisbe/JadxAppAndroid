package M3;

import S3.g;
import android.app.Activity;
import com.bumptech.glide.e;
import com.example.shortsky.ad.model.AdInfoModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f5634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static g f5636c;

    static {
        new LinkedHashMap();
    }

    public static void a() {
        g gVar = f5636c;
        if (gVar != null) {
            gVar.c();
        }
        f5636c = null;
        f5634a = false;
    }

    public static void b(int i7, N3.a aVar, Activity context, String str) {
        E3.g gVar = E3.g.f2131a;
        List listA = E3.g.a(str);
        List list = listA;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (i7 < 0 || i7 >= list.size()) {
            a();
            aVar.q(null, "no ad");
            return;
        }
        AdInfoModel adInfoModel = (AdInfoModel) listA.get(i7);
        adInfoModel.setTypeInt(1);
        I2.b bVarJ = e.j(context, adInfoModel);
        if (bVarJ == null) {
            b(i7 + 1, aVar, context, str);
            return;
        }
        a();
        Intrinsics.checkNotNullParameter(context, "context");
        g gVar2 = new g(context);
        gVar2.q();
        f5636c = gVar2;
        f5634a = true;
        bVarJ.j(new J0.c(i7, aVar, context, str));
    }
}
