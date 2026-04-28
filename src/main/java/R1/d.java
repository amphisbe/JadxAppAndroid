package R1;

import android.net.Uri;
import android.webkit.WebResourceRequest;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static Uri a(WebResourceRequest webResourceRequest) {
        return webResourceRequest.getUrl();
    }

    public static boolean b(WebResourceRequest webResourceRequest) {
        return webResourceRequest.isForMainFrame();
    }
}
