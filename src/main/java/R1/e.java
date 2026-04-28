package R1;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;

/* JADX INFO: loaded from: classes.dex */
public final class e extends WebMessagePort.WebMessageCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6933a;

    @Override // android.webkit.WebMessagePort.WebMessageCallback
    public final void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
        switch (this.f6933a) {
            case 0:
                g.d(webMessage);
                throw null;
            default:
                g.d(webMessage);
                throw null;
        }
    }
}
