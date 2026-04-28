package X6;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Base64;
import com.google.android.gms.common.util.ProcessUtils;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: X6.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0656t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f8470b;

    static {
        String myProcessName;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            myProcessName = Process.myProcessName();
            Intrinsics.checkNotNullExpressionValue(myProcessName, "myProcessName()");
        } else if ((i7 < 28 || (myProcessName = Application.getProcessName()) == null) && (myProcessName = ProcessUtils.getMyProcessName()) == null) {
            myProcessName = "";
        }
        Intrinsics.checkNotNullParameter(myProcessName, "<this>");
        byte[] bytes = myProcessName.getBytes(AbstractC3930a.f34522a);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 10);
        f8469a = AbstractC4549a.g("firebase_session_", strEncodeToString, "_data");
        f8470b = AbstractC4549a.g("firebase_session_", strEncodeToString, "_settings");
    }
}
