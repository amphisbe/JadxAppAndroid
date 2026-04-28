package M3;

import E3.g;
import N3.d;
import R1.q;
import android.app.Activity;
import c4.C1065m;
import com.bumptech.glide.e;
import com.example.shortsky.ad.model.AdInfoModel;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f5630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f5632c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C1065m f5633d;

    public static boolean a(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        List list = (List) f5632c.get(position);
        return list != null && (list.isEmpty() ^ true);
    }

    public static void b() {
        C1065m c1065m = f5633d;
        if (c1065m != null) {
            c1065m.c();
        }
        f5633d = null;
        f5630a = false;
    }

    public static void c(int i7, N3.a aVar, Activity context, String str) {
        LinkedHashMap linkedHashMap = f5632c;
        if (linkedHashMap.containsKey(str)) {
            List list = (List) linkedHashMap.get(str);
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                d dVar = (d) list.remove(0);
                String msg = "插屏显示预加载广告 :" + dVar;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/preLoadAdShow", ITTVideoEngineEventSource.KEY_TAG);
                f5631b = true;
                dVar.a(context, new q(aVar, 25));
                return;
            }
        }
        g gVar = g.f2131a;
        List listA = g.a(str);
        List list3 = listA;
        if (list3 == null || list3.isEmpty()) {
            return;
        }
        if (i7 < 0 || i7 >= list3.size()) {
            b();
            aVar.q(null, "no ad");
            return;
        }
        AdInfoModel adInfoModel = (AdInfoModel) listA.get(i7);
        adInfoModel.setTypeInt(4);
        I2.b bVarJ = e.j(context, adInfoModel);
        if (bVarJ == null) {
            c(i7 + 1, aVar, context, str);
            return;
        }
        b();
        Intrinsics.checkNotNullParameter(context, "context");
        C1065m c1065m = new C1065m(context);
        c1065m.q();
        f5633d = c1065m;
        f5630a = true;
        String msg2 = "插屏loadAd :" + adInfoModel;
        Intrinsics.checkNotNullParameter(msg2, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/logAd", ITTVideoEngineEventSource.KEY_TAG);
        bVarJ.h(new a(aVar, context, str, i7, 0));
    }

    public static void d(int i7, N3.a aVar, Activity activity, String str) {
        List list = (List) f5632c.get(str);
        boolean z3 = false;
        if ((list != null ? list.size() : 0) > 3) {
            return;
        }
        g gVar = g.f2131a;
        List listA = g.a(str);
        List list2 = listA;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        if (i7 >= 0 && i7 < list2.size()) {
            z3 = true;
        }
        if (!z3) {
            if (aVar != null) {
                aVar.q(null, "no ad");
                return;
            }
            return;
        }
        AdInfoModel adInfoModel = (AdInfoModel) listA.get(i7);
        adInfoModel.setTypeInt(4);
        I2.b bVarJ = e.j(activity, adInfoModel);
        if (bVarJ == null) {
            d(i7 + 1, aVar, activity, str);
            return;
        }
        String msg = "预加载插屏 :" + adInfoModel;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/preLoadAd", ITTVideoEngineEventSource.KEY_TAG);
        bVarJ.l(new a(aVar, activity, str, i7, 1));
    }

    public static void e(String position, d ad) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(ad, "ad");
        LinkedHashMap linkedHashMap = f5632c;
        if (linkedHashMap.get(position) == null) {
            linkedHashMap.put(position, new ArrayList());
        }
        List list = (List) linkedHashMap.get(position);
        if (list != null) {
            list.add(ad);
        }
    }
}
