package com.facebook.internal;

import B.RunnableC0324a;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.applog.util.WebViewJsUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.internal.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC3009p extends T {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f19703o = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19704n;

    public static void g(DialogC3009p this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.cancel();
    }

    @Override // com.facebook.internal.T
    public final Bundle c(String str) {
        Bundle bundleI = L.I(Uri.parse(str).getQuery());
        String string = bundleI.getString("bridge_args");
        bundleI.remove("bridge_args");
        if (!L.D(string)) {
            try {
                bundleI.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", AbstractC2999f.a(new JSONObject(string)));
            } catch (JSONException unused) {
                com.facebook.v vVar = com.facebook.v.f19952a;
            }
        }
        String string2 = bundleI.getString("method_results");
        bundleI.remove("method_results");
        if (!L.D(string2)) {
            try {
                bundleI.putBundle("com.facebook.platform.protocol.RESULT_ARGS", AbstractC2999f.a(new JSONObject(string2)));
            } catch (JSONException unused2) {
                com.facebook.v vVar2 = com.facebook.v.f19952a;
            }
        }
        bundleI.remove("version");
        G g10 = G.f19629a;
        int iIntValue = 0;
        if (!Y4.a.b(G.class)) {
            try {
                iIntValue = G.f19632d[0].intValue();
            } catch (Throwable th) {
                Y4.a.a(G.class, th);
            }
        }
        bundleI.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", iIntValue);
        return bundleI;
    }

    @Override // com.facebook.internal.T, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        S s3 = this.f19664d;
        if (!this.k || this.f19669i || s3 == null || !s3.isShown()) {
            super.cancel();
        } else {
            if (this.f19704n) {
                return;
            }
            this.f19704n = true;
            s3.loadUrl(Intrinsics.stringPlus(WebViewJsUtil.JS_URL_PREFIX, "(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();"));
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0324a(this, 25), 1500L);
        }
    }
}
