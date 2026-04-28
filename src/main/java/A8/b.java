package A8;

import B8.c;
import M4.l;
import android.content.Context;
import android.text.TextUtils;
import com.pandora.common.applog.AppLogWrapper;
import com.pandora.ttlicense2.LicenseManager;
import com.pandora.vod.VodSDK;
import com.ss.ttvideoengine.AppInfo;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static B8.b f251a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f252b = true;

    public static synchronized B8.b a() {
        return f251a;
    }

    public static void b(B8.b bVar) {
        String did;
        synchronized (b.class) {
            f251a = bVar;
        }
        l.f("Env", "init TTSDK Version 1.42.300.1 " + bVar);
        Context context = bVar.f566a;
        String str = bVar.f570e;
        if (context != null) {
            try {
                LicenseManager.init(context);
                if (!TextUtils.isEmpty(str)) {
                    LicenseManager.getInstance().addLicense(str, bVar.f571f);
                }
            } catch (Exception e2) {
                l.f("Env", "initLicense exception:" + e2);
            }
        }
        f252b = true;
        if (C8.a.i()) {
            boolean z3 = f252b;
            Context context2 = bVar.f566a;
            if (context2 != null) {
                StringBuilder sb2 = new StringBuilder("init appid:");
                String str2 = bVar.f567b;
                sb2.append(str2);
                sb2.append(", channel:");
                String str3 = bVar.f569d;
                sb2.append(str3);
                l.f("AppLogUtils", sb2.toString());
                if (!TextUtils.isEmpty(str2)) {
                    AppLogWrapper.init(context2, str2, AppInfo.APP_REGION_SINGAPORE, str3, z3, true);
                }
            }
        }
        try {
            VodSDK.class.getMethod("initLog", Context.class, String.class).invoke(VodSDK.class, bVar.f566a, "");
        } catch (Exception e10) {
            l.f("Env", "initVodLog " + e10);
            e10.printStackTrace();
        }
        try {
            VodSDK.class.getMethod("init", B8.b.class).invoke(VodSDK.class, bVar);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (!C8.a.i() || AppLogWrapper.getAppLogInstance() == null) {
            did = "";
        } else {
            did = AppLogWrapper.getDid();
            if (TextUtils.isEmpty(did)) {
                AppLogWrapper.getAppLogInstance().addDataObserver(new a());
            }
        }
        if (TextUtils.isEmpty(did) && C8.a.i()) {
            return;
        }
        c();
        d();
        e();
    }

    public static void c() {
        try {
            Class<?> cls = Class.forName("com.pandora.ttlivestrategy.TTLiveStrategySDK");
            cls.getMethod("init", c.class).invoke(cls, a().f573h);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
        }
    }

    public static void d() {
        try {
            Class<?> cls = Class.forName("com.pandora.live.player.TTVeLivePlayerSDK");
            cls.getMethod("setLogConfig", c.class).invoke(cls, a().f573h);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
        }
    }

    public static void e() {
        try {
            Class<?> cls = Class.forName("com.pandora.live.TTVeLivePusherSDK");
            cls.getMethod("setLogConfig", c.class).invoke(cls, a().f573h);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
        }
    }
}
