package n4;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import b4.E0;
import com.example.shortsky.modules.hd.HdActivity;

/* JADX INFO: renamed from: n4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4021f extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HdActivity f34903a;

    public C4021f(HdActivity hdActivity) {
        this.f34903a = hdActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i7) {
        super.onProgressChanged(webView, i7);
        C4019d c4019d = HdActivity.f19303w;
        ((E0) this.f34903a.j()).f10644u.setProgress(i7);
    }
}
