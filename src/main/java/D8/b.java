package D8;

import M4.l;
import Z5.e;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.bytertc.volcbaselog.VolcBaseLogConfig;
import com.bytertc.volcbaselog.VolcBaseLogNative;
import com.pandora.common.applog.AppLogWrapper;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class f1512a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f1513b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f1514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f1515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f1516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f1517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f1518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f1519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f1520i;
    public static Context j;

    public static synchronized void a() {
        boolean z3;
        Context context = j;
        synchronized (b.class) {
            try {
                if (f1512a == null) {
                    try {
                        int i7 = VolcBaseLogNative.f19130a;
                        f1512a = VolcBaseLogNative.class;
                    } catch (Exception unused) {
                        z3 = false;
                    }
                }
                z3 = true;
                if (!z3) {
                    l.f("VodALog", "init alog not exist");
                    return;
                }
                if (context == null) {
                    return;
                }
                if (f1513b != -1) {
                    return;
                }
                String did = AppLogWrapper.getDid();
                l.f("VodALog", "init deviceID:" + did);
                if (TextUtils.isEmpty(did)) {
                    return;
                }
                b();
                if (!f1514c) {
                    l.f("VodALog", "init settings disable alog");
                    return;
                }
                VolcBaseLogConfig volcBaseLogConfig = new VolcBaseLogConfig();
                volcBaseLogConfig.logPath = context.getFilesDir().getAbsolutePath() + File.separator + "VolcVodLog";
                volcBaseLogConfig.enableStdout = false;
                volcBaseLogConfig.logLevel = 1;
                volcBaseLogConfig.enableLogFile = f1514c;
                volcBaseLogConfig.enableThreadLoop = f1515d;
                volcBaseLogConfig.query_url = f1520i;
                volcBaseLogConfig.interval = f1516e;
                volcBaseLogConfig.maxLogSize = f1517f;
                volcBaseLogConfig.singleLogSize = f1518g;
                volcBaseLogConfig.logExpireTime = f1519h;
                f1513b = VolcBaseLogNative.init(volcBaseLogConfig, 20, did);
                l.f("VodALog", "init handler:" + f1513b + ", deviceID:" + did);
                TTVideoEngineLog.setListener(new e(4));
                CmLog.setAlogCallback(new a());
            } finally {
            }
        }
    }

    public static void b() {
        JSONObject vodJsonObject = SettingsHelper.helper().getVodJsonObject("alog_config");
        if (vodJsonObject == null) {
            return;
        }
        f1514c = vodJsonObject.optInt("enable_log_file", 0) > 0;
        f1515d = vodJsonObject.optInt("enable_query", 0) > 0;
        f1516e = vodJsonObject.optInt("query_interval", UnityAdsConstants.RequestPolicy.RETRY_MAX_DURATION);
        f1517f = vodJsonObject.optInt("max_log_size", 100);
        f1518g = vodJsonObject.optInt("single_log_file_size", 2);
        f1519h = vodJsonObject.optInt("log_expire_time", 604800);
        f1520i = vodJsonObject.optString("query_url", "");
    }
}
