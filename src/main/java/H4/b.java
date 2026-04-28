package H4;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f3830a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f3831b;

    public static final String a(String str, String input) {
        HashMap map = e.f3837e;
        if (!Intrinsics.areEqual("r2", str)) {
            return input;
        }
        Pattern patternM = com.mbridge.msdk.video.bt.component.e.m("[^\\d.]", "pattern", "[^\\d.]", "compile(...)", "nativePattern");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter("", "replacement");
        String strReplaceAll = patternM.matcher(input).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(java.util.HashMap r7, java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H4.b.b(java.util.HashMap, java.lang.String, java.lang.String):void");
    }

    public static void c(Activity activity) {
        View viewB;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iHashCode = activity.hashCode();
        HashMap map = null;
        if (!Y4.a.b(e.class)) {
            try {
                map = e.f3837e;
            } catch (Throwable th) {
                Y4.a.a(e.class, th);
            }
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        Object eVar = map.get(numValueOf);
        if (eVar == null) {
            eVar = new e(activity);
            map.put(numValueOf, eVar);
        }
        e eVar2 = (e) eVar;
        if (Y4.a.b(e.class)) {
            return;
        }
        try {
        } catch (Throwable th2) {
            Y4.a.a(e.class, th2);
        }
        if (Y4.a.b(eVar2)) {
            return;
        }
        try {
            if (!eVar2.f3841d.getAndSet(true) && (viewB = O4.e.b((Activity) eVar2.f3840c.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewB.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalFocusChangeListener(eVar2);
                    return;
                }
                return;
                Y4.a.a(e.class, th2);
            }
        } catch (Throwable th3) {
            Y4.a.a(eVar2, th3);
        }
    }
}
