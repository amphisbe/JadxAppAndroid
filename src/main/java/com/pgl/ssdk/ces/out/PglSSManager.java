package com.pgl.ssdk.ces.out;

import android.content.Context;
import android.view.MotionEvent;
import com.pgl.ssdk.ces.b;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class PglSSManager {
    public static final int INIT_STATUS_FAIL_CONTEXT_NULL = 4;
    public static final int INIT_STATUS_FAIL_SO_LOADFAIL = 3;
    public static final int INIT_STATUS_FAIL_SO_MISSING = 2;
    public static final int INIT_STATUS_OK = 0;
    public static final int INIT_STATUS_UNINITIALIZE = 1;
    public static final String REPORT_SCENE_ADSHOW = "AdShow";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile PglSSManager f30625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f30626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f30627c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile PglSSCallBack f30628d;

    private PglSSManager(Context context, PglSSConfig pglSSConfig) {
        this.f30626b = b.a(context, pglSSConfig.getAppId(), pglSSConfig.getOVRegionType(), pglSSConfig.getCollectMode(), pglSSConfig.getAdSdkVersion());
    }

    public static int getInitStatus() {
        return b.g();
    }

    public static PglSSManager getInstance() {
        return f30625a;
    }

    public static String getLoadError() {
        if (b.i() != null) {
            return b.i().f30729b;
        }
        return null;
    }

    @DungeonFlag
    public static PglSSManager init(Context context, PglSSConfig pglSSConfig, String str, String str2, String str3, String str4) {
        if (context == null && pglSSConfig == null) {
            return null;
        }
        if (f30625a == null) {
            synchronized (PglSSManager.class) {
                try {
                    if (f30625a == null) {
                        f30625a = new PglSSManager(context, pglSSConfig);
                        if (b.g() == 0) {
                            f30625a.f30628d = pglSSConfig.getCallBack();
                            f30625a.f30626b.a(pglSSConfig.getCustomInfo());
                            f30625a.f30626b.a(str, str3, str2, str4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f30625a;
    }

    public void checkEventVirtual(MotionEvent motionEvent) {
        if (b.g() == 0) {
            this.f30626b.a(motionEvent);
        }
    }

    public long getECForBidding() {
        if (b.g() == 0) {
            return this.f30626b.e();
        }
        return 0L;
    }

    public Map<String, String> getFeatureHash(String str, byte[] bArr) {
        if (b.g() == 0) {
            return this.f30626b.a(str, bArr);
        }
        return null;
    }

    public PglSSCallBack getPglCallBack() {
        return this.f30628d;
    }

    public String getSofChara() {
        if (b.g() == 0) {
            return this.f30626b.j();
        }
        return null;
    }

    public String getToken() {
        if (b.g() == 0) {
            return this.f30626b.k();
        }
        return null;
    }

    public void reportNow(String str, Map<String, Object> map) {
        if (b.g() == 0) {
            if (REPORT_SCENE_ADSHOW.equals(str)) {
                this.f30626b.b();
            }
            int i7 = this.f30627c;
            b bVar = this.f30626b;
            if (i7 % bVar.f30610p == 0) {
                bVar.a(str, map);
            }
            this.f30627c++;
        }
    }

    public void setCustomInfo(Map<String, Object> map) {
        if (b.g() == 0) {
            this.f30626b.a(map);
        }
    }

    public void setDeviceId(String str) {
        if (b.g() == 0) {
            this.f30626b.b(str);
        }
    }

    public void setGaid(String str) {
        if (b.g() == 0) {
            this.f30626b.c(str);
        }
    }
}
