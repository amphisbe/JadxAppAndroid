package R1;

import R0.G;
import android.net.Uri;
import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.reflect.Proxy;
import n3.C4015c;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static void a(WebMessagePort webMessagePort) {
        webMessagePort.close();
    }

    public static WebMessage b(Q1.d dVar) {
        WebMessagePort[] webMessagePortArr;
        String strA = dVar.a();
        C4015c[] c4015cArr = dVar.f6654a;
        if (c4015cArr == null) {
            webMessagePortArr = null;
        } else {
            int length = c4015cArr.length;
            WebMessagePort[] webMessagePortArr2 = new WebMessagePort[length];
            for (int i7 = 0; i7 < length; i7++) {
                C4015c c4015c = c4015cArr[i7];
                if (((WebMessagePort) c4015c.f34895b) == null) {
                    G g10 = v.f6953a;
                    c4015c.f34895b = (WebMessagePort) ((WebkitToCompatConverterBoundaryInterface) g10.f6803b).convertWebMessagePort(Proxy.getInvocationHandler((WebMessagePortBoundaryInterface) c4015c.f34896c));
                }
                webMessagePortArr2[i7] = (WebMessagePort) c4015c.f34895b;
            }
            webMessagePortArr = webMessagePortArr2;
        }
        return new WebMessage(strA, webMessagePortArr);
    }

    public static WebMessagePort[] c(WebView webView) {
        return webView.createWebMessageChannel();
    }

    public static Q1.d d(WebMessage webMessage) {
        C4015c[] c4015cArr;
        String data = webMessage.getData();
        WebMessagePort[] ports = webMessage.getPorts();
        if (ports == null) {
            c4015cArr = null;
        } else {
            C4015c[] c4015cArr2 = new C4015c[ports.length];
            for (int i7 = 0; i7 < ports.length; i7++) {
                c4015cArr2[i7] = new C4015c(ports[i7]);
            }
            c4015cArr = c4015cArr2;
        }
        return new Q1.d(data, c4015cArr);
    }

    public static CharSequence e(WebResourceError webResourceError) {
        return webResourceError.getDescription();
    }

    public static int f(WebResourceError webResourceError) {
        return webResourceError.getErrorCode();
    }

    public static boolean g(WebSettings webSettings) {
        return webSettings.getOffscreenPreRaster();
    }

    public static void h(WebMessagePort webMessagePort, WebMessage webMessage) {
        webMessagePort.postMessage(webMessage);
    }

    public static void i(WebView webView, long j, Q1.g gVar) {
        webView.postVisualStateCallback(j, new f());
    }

    public static void j(WebView webView, WebMessage webMessage, Uri uri) {
        webView.postWebMessage(webMessage, uri);
    }

    public static void k(WebSettings webSettings, boolean z3) {
        webSettings.setOffscreenPreRaster(z3);
    }

    public static void l(WebMessagePort webMessagePort, Q1.e eVar) {
        webMessagePort.setWebMessageCallback(new e(0));
    }

    public static void m(WebMessagePort webMessagePort, Q1.e eVar, Handler handler) {
        webMessagePort.setWebMessageCallback(new e(1), handler);
    }
}
