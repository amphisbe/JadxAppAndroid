package X6;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import com.google.android.gms.common.util.ProcessUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f8343a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final R1.q f8344b;

    static {
        K6.d dVar = new K6.d();
        dVar.a(G.class, C0644g.f8425a);
        dVar.a(O.class, C0645h.f8429a);
        dVar.a(C0647j.class, C0642e.f8416a);
        dVar.a(C0639b.class, C0641d.f8409a);
        dVar.a(C0638a.class, C0640c.f8402a);
        dVar.a(C0655s.class, C0643f.f8420a);
        dVar.f4724d = true;
        R1.q qVar = new R1.q(dVar, 22);
        Intrinsics.checkNotNullExpressionValue(qVar, "JsonDataEncoderBuilder()…lues(true)\n      .build()");
        f8344b = qVar;
    }

    public static C0639b a(k6.g firebaseApp) {
        Object next;
        String myProcessName;
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        firebaseApp.a();
        Context context = firebaseApp.f33934a;
        Intrinsics.checkNotNullExpressionValue(context, "firebaseApp.applicationContext");
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        firebaseApp.a();
        String str = firebaseApp.f33936c.f33944b;
        Intrinsics.checkNotNullExpressionValue(str, "firebaseApp.options.applicationId");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        String str2 = packageInfo.versionName;
        String str3 = str2 == null ? strValueOf : str2;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        firebaseApp.a();
        Intrinsics.checkNotNullExpressionValue(context, "firebaseApp.applicationContext");
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = J4.i.h(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C0655s) next).f8466b == iMyPid) {
                break;
            }
        }
        C0655s c0655s = (C0655s) next;
        if (c0655s == null) {
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33) {
                myProcessName = Process.myProcessName();
                Intrinsics.checkNotNullExpressionValue(myProcessName, "myProcessName()");
            } else if ((i7 < 28 || (myProcessName = Application.getProcessName()) == null) && (myProcessName = ProcessUtils.getMyProcessName()) == null) {
                myProcessName = "";
            }
            c0655s = new C0655s(iMyPid, 0, myProcessName, false);
        }
        firebaseApp.a();
        Intrinsics.checkNotNullExpressionValue(context, "firebaseApp.applicationContext");
        return new C0639b(str, MODEL, RELEASE, new C0638a(packageName, str3, strValueOf, MANUFACTURER, c0655s, J4.i.h(context)));
    }
}
