package M;

import C0.AbstractC0352d;
import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: renamed from: M.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0553a0 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0562f b(View view, C0562f c0562f) {
        ContentInfo contentInfoE = c0562f.f5520a.e();
        Objects.requireNonNull(contentInfoE);
        ContentInfo contentInfoO = AbstractC0352d.o(contentInfoE);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoO);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoO ? c0562f : new C0562f(new R1.q(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, A a3) {
        if (a3 == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new OnReceiveContentListenerC0555b0(a3));
        }
    }
}
