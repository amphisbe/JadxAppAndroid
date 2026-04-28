package M;

import C0.AbstractC0352d;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* JADX INFO: renamed from: M.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class OnReceiveContentListenerC0555b0 implements OnReceiveContentListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f5503a;

    public OnReceiveContentListenerC0555b0(A a3) {
        this.f5503a = a3;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        C0562f c0562f = new C0562f(new R1.q(contentInfo));
        C0562f c0562fA = ((S.q) this.f5503a).a(view, c0562f);
        if (c0562fA == null) {
            return null;
        }
        if (c0562fA == c0562f) {
            return contentInfo;
        }
        ContentInfo contentInfoE = c0562fA.f5520a.e();
        Objects.requireNonNull(contentInfoE);
        return AbstractC0352d.o(contentInfoE);
    }
}
