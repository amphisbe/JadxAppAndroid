package B8;

import android.content.Context;
import android.text.TextUtils;
import com.pandora.ttlicense2.LicenseManager;
import com.ss.ttvideoengine.AppInfo;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LicenseManager.Callback f563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A6.a f564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f565h;

    public final b a() {
        if (this.f558a == null) {
            throw new NullPointerException("applicationContext is null");
        }
        if (TextUtils.isEmpty(this.f559b)) {
            throw new NullPointerException("appID is null");
        }
        if (TextUtils.isEmpty(this.f561d)) {
            throw new NullPointerException("appChannel is null");
        }
        if (TextUtils.isEmpty(AppInfo.APP_REGION_SINGAPORE)) {
            throw new NullPointerException("appRegion is null");
        }
        if (this.f564g == null) {
            this.f564g = new d(this.f558a).a();
        }
        if (this.f565h == null) {
            Context context = this.f558a;
            if (TextUtils.isEmpty(context.getFilesDir().getAbsolutePath() + File.separator + "Log")) {
                new File(context.getCacheDir(), "Log").getAbsolutePath();
            }
            this.f565h = new c(0);
        }
        return new b(this);
    }
}
