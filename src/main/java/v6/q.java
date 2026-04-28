package v6;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import m.AbstractC3879d;
import w1.AbstractC4549a;
import y6.C4684b0;
import y6.C4686c0;
import y6.T;
import y6.U;
import y6.V;
import y6.X;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f38275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f38276g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f38278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D9.d f38279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qc.c f38280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D6.e f38281e;

    static {
        HashMap map = new HashMap();
        f38275f = map;
        AbstractC4549a.n(5, 6, "armeabi", "armeabi-v7a", map);
        AbstractC4549a.n(9, 0, "arm64-v8a", "x86", map);
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        f38276g = "Crashlytics Android SDK/19.3.0";
    }

    public q(Context context, w wVar, D9.d dVar, qc.c cVar, D6.e eVar) {
        this.f38277a = context;
        this.f38278b = wVar;
        this.f38279c = dVar;
        this.f38280d = cVar;
        this.f38281e = eVar;
    }

    public static U c(Y1.h hVar, int i7) {
        String str = (String) hVar.f8619c;
        int i9 = 0;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) hVar.f8620d;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        Y1.h hVar2 = (Y1.h) hVar.f8621e;
        if (i7 >= 8) {
            for (Y1.h hVar3 = hVar2; hVar3 != null; hVar3 = (Y1.h) hVar3.f8621e) {
                i9++;
            }
        }
        int i10 = i9;
        List listD = d(stackTraceElementArr, 4);
        if (listD == null) {
            throw new NullPointerException("Null frames");
        }
        byte b8 = (byte) (0 | 1);
        U uC = null;
        if (hVar2 != null && i10 == 0) {
            uC = c(hVar2, i7 + 1);
        }
        if (b8 == 1) {
            return new U(str, (String) hVar.f8618b, listD, uC, i10);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b8 & 1) == 0) {
            sb2.append(" overflowCount");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i7) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            X x3 = new X();
            x3.f39554e = i7;
            x3.f39555f = (byte) (x3.f39555f | 4);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            x3.f39550a = jMax;
            byte b8 = (byte) (x3.f39555f | 1);
            x3.f39555f = b8;
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            x3.f39551b = str;
            x3.f39552c = fileName;
            x3.f39553d = lineNumber;
            x3.f39555f = (byte) (b8 | 2);
            arrayList.add(x3.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static V e() {
        byte b8 = (byte) 1;
        if (b8 == 1) {
            return new V("0", "0", 0L);
        }
        StringBuilder sb2 = new StringBuilder();
        if (b8 == 0) {
            sb2.append(" address");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }

    public final List a() {
        byte b8 = (byte) (((byte) (0 | 1)) | 2);
        D9.d dVar = this.f38279c;
        String str = (String) dVar.f1540e;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        if (b8 == 3) {
            return Collections.singletonList(new T(0L, 0L, str, (String) dVar.f1538c));
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b8 & 1) == 0) {
            sb2.append(" baseAddress");
        }
        if ((b8 & 2) == 0) {
            sb2.append(" size");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }

    public final C4686c0 b(int i7) {
        boolean z3;
        Float fValueOf;
        Intent intentRegisterReceiver;
        int intExtra;
        int intExtra2;
        Context context = this.f38277a;
        boolean z7 = false;
        try {
            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (IllegalStateException e2) {
            e = e2;
            z3 = false;
        }
        if (intentRegisterReceiver != null) {
            int intExtra3 = intentRegisterReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
            z3 = intExtra3 != -1 && (intExtra3 == 2 || intExtra3 == 5);
            try {
                intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                intExtra2 = intentRegisterReceiver.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1);
            } catch (IllegalStateException e10) {
                e = e10;
                Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
            }
            fValueOf = (intExtra == -1 || intExtra2 == -1) ? null : Float.valueOf(intExtra / intExtra2);
        } else {
            fValueOf = null;
            z3 = false;
        }
        Double dValueOf = fValueOf != null ? Double.valueOf(fValueOf.doubleValue()) : null;
        int i9 = (!z3 || fValueOf == null) ? 1 : ((double) fValueOf.floatValue()) < 0.99d ? 2 : 3;
        if (!g.f() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
            z7 = true;
        }
        long jA = g.a(context);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j = jA - memoryInfo.availMem;
        if (j <= 0) {
            j = 0;
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
        C4684b0 c4684b0 = new C4684b0();
        c4684b0.f39583a = dValueOf;
        c4684b0.f39584b = i9;
        byte b8 = (byte) (c4684b0.f39589g | 1);
        c4684b0.f39585c = z7;
        c4684b0.f39586d = i7;
        c4684b0.f39587e = j;
        c4684b0.f39588f = blockCount;
        c4684b0.f39589g = (byte) (((byte) (((byte) (((byte) (b8 | 2)) | 4)) | 8)) | 16);
        return c4684b0.a();
    }
}
