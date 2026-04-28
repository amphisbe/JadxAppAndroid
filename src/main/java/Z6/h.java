package Z6;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.common.util.ProcessUtils;
import k0.C3735a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import n0.C4005b;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends Lambda implements W9.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f8888e = new h(1);

    @Override // W9.l
    public final Object invoke(Object obj) {
        String myProcessName;
        C3735a ex = (C3735a) obj;
        Intrinsics.checkNotNullParameter(ex, "ex");
        StringBuilder sb2 = new StringBuilder("CorruptionException in settings DataStore in ");
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            myProcessName = Process.myProcessName();
            Intrinsics.checkNotNullExpressionValue(myProcessName, "myProcessName()");
        } else if ((i7 < 28 || (myProcessName = Application.getProcessName()) == null) && (myProcessName = ProcessUtils.getMyProcessName()) == null) {
            myProcessName = "";
        }
        sb2.append(myProcessName);
        sb2.append('.');
        Log.w("SessionsSettings", sb2.toString(), ex);
        return new C4005b(true);
    }
}
