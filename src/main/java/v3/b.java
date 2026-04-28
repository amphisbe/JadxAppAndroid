package V3;

import E4.C0405c;
import J9.j;
import J9.n;
import K9.F;
import com.example.shortsky.Config;
import java.util.Calendar;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f7925a = C8.a.l(new C0405c(8));

    public static Map a() {
        Config config = Config.INSTANCE;
        j jVar = new j("pingju", config.getAuthToken());
        j jVar2 = new j("kehuduan", "android");
        j jVar3 = new j("diqu", config.getSystemCountry());
        j jVar4 = new j("banben", AbstractC4667b.e());
        j jVar5 = new j("banbenhao", config.getBanbenhao());
        j jVar6 = new j("shebeihao", config.getAndroidID());
        j jVar7 = new j("yuyan", config.getAppLanguage());
        String id = Calendar.getInstance().getTimeZone().getID();
        if (id == null) {
            id = "";
        }
        j jVar8 = new j("shiqu", id);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        return F.C(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, new j("shiqu-xiaoshi", String.valueOf(((calendar.get(16) + calendar.get(15)) / 1000) / 3600)));
    }

    public static nc.a b() {
        return (nc.a) f7925a.getValue();
    }
}
