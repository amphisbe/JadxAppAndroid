package Q1;

import R1.q;
import R1.u;
import R1.w;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6657a = 0;

    static {
        Uri.parse("*");
        Uri.parse("");
    }

    public static void a(WebView webView, String str, Set set, h hVar) {
        if (!u.f6949f.b()) {
            throw u.a();
        }
        V6.c cVarB = b(webView);
        String[] strArr = (String[]) set.toArray(new String[0]);
        q qVar = new q(0, false);
        qVar.f6940b = hVar;
        ((WebViewProviderBoundaryInterface) cVarB.f7952b).addWebMessageListener(str, strArr, new com.facebook.ads.internal.dynamicloading.f(qVar, 1));
    }

    public static V6.c b(WebView webView) {
        WebViewProviderBoundaryInterface webViewProviderBoundaryInterfaceCreateWebView = w.f6954a.createWebView(webView);
        V6.c cVar = new V6.c(18);
        cVar.f7952b = webViewProviderBoundaryInterfaceCreateWebView;
        return cVar;
    }

    public static String c() {
        if (u.f6951h.b()) {
            return w.f6954a.getStatics().getVariationsHeader();
        }
        throw u.a();
    }

    public static void d(WebView webView, String str) {
        if (!u.f6949f.b()) {
            throw u.a();
        }
        ((WebViewProviderBoundaryInterface) b(webView).f7952b).removeWebMessageListener(str);
    }
}
