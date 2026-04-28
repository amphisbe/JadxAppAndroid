package s6;

import K9.q;
import K9.t;
import K9.w;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import y6.C4682a0;
import y6.D0;
import y6.Z;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f37253a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f37254b = new b();

    public static C4682a0 a(b bVar, String processName, int i7, int i9, int i10) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        bVar.getClass();
        Intrinsics.checkNotNullParameter(processName, "processName");
        Z z3 = new Z();
        if (processName == null) {
            throw new NullPointerException("Null processName");
        }
        z3.f39561a = processName;
        z3.f39562b = i7;
        byte b8 = (byte) (z3.f39565e | 1);
        z3.f39563c = i9;
        z3.f39564d = false;
        z3.f39565e = (byte) (((byte) (b8 | 2)) | 4);
        C4682a0 c4682a0A = z3.a();
        Intrinsics.checkNotNullExpressionValue(c4682a0A, "builder()\n      .setProc…ltProcess)\n      .build()");
        return c4682a0A;
    }

    public static ArrayList d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i7 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = w.f4882a;
        }
        ArrayList arrayListA0 = t.A0(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : arrayListA0) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i7) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            Z z3 = new Z();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                throw new NullPointerException("Null processName");
            }
            z3.f39561a = str2;
            z3.f39562b = runningAppProcessInfo.pid;
            byte b8 = (byte) (z3.f39565e | 1);
            z3.f39563c = runningAppProcessInfo.importance;
            z3.f39565e = (byte) (b8 | 2);
            z3.f39564d = Intrinsics.areEqual(str2, str);
            z3.f39565e = (byte) (z3.f39565e | 4);
            arrayList2.add(z3.a());
        }
        return arrayList2;
    }

    public boolean b(int i7) {
        return 4 <= i7 || Log.isLoggable("FirebaseCrashlytics", i7);
    }

    public void c(String str) {
        if (b(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public D0 e(Context context) {
        Object next;
        String processName;
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = d(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C4682a0) ((D0) next)).f39571b == iMyPid) {
                break;
            }
        }
        D0 d02 = (D0) next;
        if (d02 != null) {
            return d02;
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            processName = Process.myProcessName();
            Intrinsics.checkNotNullExpressionValue(processName, "{\n      Process.myProcessName()\n    }");
        } else if (i7 < 28 || (processName = Application.getProcessName()) == null) {
            processName = "";
        }
        return a(this, processName, iMyPid, 0, 12);
    }

    public void f(String str) {
        if (b(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public void g(String str, Exception exc) {
        if (b(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }
}
