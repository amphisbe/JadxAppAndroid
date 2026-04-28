package n4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.webkit.JavascriptInterface;
import com.example.shortsky.modules.hd.HdActivity;
import com.just.agentweb.DefaultWebClient;
import com.ss.ttm.player.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: renamed from: n4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4020e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HdActivity f34902a;

    public C4020e(HdActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.f34902a = ctx;
    }

    public static String a() {
        ArrayList arrayList = new ArrayList();
        Context applicationContext = com.example.shortsky.b.a().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(DefaultWebClient.HTTPS_SCHEME));
        ResolveInfo resolveInfoResolveActivity = applicationContext.getPackageManager().resolveActivity(intent, 65536);
        String str = null;
        String str2 = (resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo : null) != null ? resolveInfoResolveActivity.activityInfo.packageName : null;
        if (str2 != null && !Intrinsics.areEqual(str2, "android")) {
            return str2;
        }
        List<ResolveInfo> listQueryIntentActivities = applicationContext.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        String str3 = null;
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if ((activityInfo.flags & 1) != 0) {
                str = activityInfo.packageName;
            } else {
                str3 = activityInfo.packageName;
                arrayList.add(str3);
            }
        }
        if (arrayList.contains("com.android.chrome")) {
            return "com.android.chrome";
        }
        if (str != null) {
            str2 = str;
        }
        return str3 != null ? str3 : str2;
    }

    @JavascriptInterface
    public final void close() {
        C4019d c4019d = HdActivity.f19303w;
        this.f34902a.v();
    }

    @JavascriptInterface
    public final void jsAction(String event_name, String params) {
        Intrinsics.checkNotNullParameter(event_name, "event_name");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (Intrinsics.areEqual("OPEN_URL", event_name)) {
                this.f34902a.startActivity(u.g0(params, "intent", false) ? Intent.parseUri(params, 1) : new Intent("android.intent.action.VIEW", Uri.parse(params)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @JavascriptInterface
    public final void openBrowser(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Intent uri = u.g0(url, "intent", false) ? Intent.parseUri(url, 1) : new Intent("android.intent.action.VIEW", Uri.parse(url));
            if (uri != null) {
                if ("huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
                    uri.setPackage(a());
                }
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setFlags(C.ENCODING_PCM_MU_LAW);
            }
            this.f34902a.startActivity(uri);
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public final void openWebview(String str) {
        y2.g.a(Z1.a.l("openWebview ", str));
    }
}
