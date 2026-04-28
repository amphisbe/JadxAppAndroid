package v6;

import Za.J;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import m.AbstractC3879d;
import n4.C4019d;
import r6.C4349a;
import w6.AbstractC4566a;
import x6.C4595d;
import x6.C4596e;
import x6.C4603l;
import x6.InterfaceC4594c;
import y6.C4676A;
import y6.C4677B;
import y6.C4698i0;
import y6.C4704l0;
import y6.C4706m0;
import y6.C4708n0;
import y6.C4710o0;
import y6.I;
import y6.K;
import y6.M;
import y6.O0;
import z6.C4745a;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final B6.b f38238r = new B6.b(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f38240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.viewpager.widget.b f38241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B6.e f38242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w6.e f38243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f38244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final B6.e f38245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D9.d f38246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C4596e f38247i;
    public final s6.a j;
    public final C4349a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f38248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ba.d f38249m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r f38250n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TaskCompletionSource f38251o = new TaskCompletionSource();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TaskCompletionSource f38252p = new TaskCompletionSource();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TaskCompletionSource f38253q = new TaskCompletionSource();

    public l(Context context, w wVar, s sVar, B6.e eVar, androidx.viewpager.widget.b bVar, D9.d dVar, B6.e eVar2, C4596e c4596e, Ba.d dVar2, s6.a aVar, C4349a c4349a, i iVar, w6.e eVar3) {
        new AtomicBoolean(false);
        this.f38239a = context;
        this.f38244f = wVar;
        this.f38240b = sVar;
        this.f38245g = eVar;
        this.f38241c = bVar;
        this.f38246h = dVar;
        this.f38242d = eVar2;
        this.f38247i = c4596e;
        this.j = aVar;
        this.k = c4349a;
        this.f38248l = iVar;
        this.f38249m = dVar2;
        this.f38243e = eVar3;
    }

    public static Task a(l lVar) {
        Task taskCall;
        lVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : B6.e.e(((File) lVar.f38245g.f548c).listFiles(f38238r))) {
            try {
                long j = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    taskCall = Tasks.forResult(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    taskCall = Tasks.call(new ScheduledThreadPoolExecutor(1), new k(lVar, j));
                }
                arrayList.add(taskCall);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e() throws java.io.IOException {
        /*
            java.lang.Class<v6.l> r0 = v6.l.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1 = 0
            java.lang.String r2 = "FirebaseCrashlytics"
            if (r0 != 0) goto L12
            java.lang.String r0 = "Couldn't get Class Loader"
            android.util.Log.w(r2, r0, r1)
        L10:
            r0 = r1
            goto L20
        L12:
            java.lang.String r3 = "META-INF/version-control-info.textproto"
            java.io.InputStream r0 = r0.getResourceAsStream(r3)
            if (r0 != 0) goto L20
            java.lang.String r0 = "No version control information found"
            android.util.Log.i(r2, r0, r1)
            goto L10
        L20:
            if (r0 != 0) goto L23
            return r1
        L23:
            r3 = 3
            boolean r3 = android.util.Log.isLoggable(r2, r3)
            if (r3 == 0) goto L2f
            java.lang.String r3 = "Read version control info"
            android.util.Log.d(r2, r3, r1)
        L2f:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]
        L38:
            int r3 = r0.read(r2)
            r4 = -1
            r5 = 0
            if (r3 == r4) goto L44
            r1.write(r2, r5, r3)
            goto L38
        L44:
            byte[] r0 = r1.toByteArray()
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v6.l.e():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05f4  */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [int] */
    /* JADX WARN: Type inference failed for: r30v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r30, D6.e r31, boolean r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1977
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v6.l.b(boolean, D6.e, boolean):void");
    }

    public final void c(String str, Boolean bool) {
        String str2;
        String str3;
        String str4;
        String str5;
        int i7;
        Integer num;
        Map mapUnmodifiableMap;
        List listUnmodifiableList;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strL = Z1.a.l("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strL, null);
        }
        Locale locale = Locale.US;
        w wVar = this.f38244f;
        D9.d dVar = this.f38246h;
        C4706m0 c4706m0 = new C4706m0(wVar.f38302c, (String) dVar.f1541f, (String) dVar.f1542g, wVar.c().f38211a, AbstractC3879d.a(((String) dVar.f1539d) != null ? 4 : 1), (androidx.viewpager.widget.b) dVar.f1543h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        C4710o0 c4710o0 = new C4710o0(str6, str7, g.g());
        Context context = this.f38239a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        f fVar = f.f38220a;
        String str8 = Build.CPU_ABI;
        boolean zIsEmpty = TextUtils.isEmpty(str8);
        f fVar2 = f.f38220a;
        if (!zIsEmpty) {
            f fVar3 = (f) f.f38221b.get(str8.toLowerCase(locale));
            if (fVar3 != null) {
                fVar2 = fVar3;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int iOrdinal = fVar2.ordinal();
        String str9 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jA = g.a(context);
        boolean zF = g.f();
        int iC = g.c();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, jCurrentTimeMillis, new C4704l0(c4706m0, c4710o0, new C4708n0(iOrdinal, str9, iAvailableProcessors, jA, blockCount, zF, iC, str10, str11)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str11;
            str4 = str9;
            str5 = str10;
            i7 = 4;
        } else {
            B6.e eVar = this.f38242d;
            synchronized (((String) eVar.f546a)) {
                eVar.f546a = str;
                C4595d c4595d = (C4595d) ((AtomicMarkableReference) ((G1.b) eVar.f549d).f3228c).getReference();
                synchronized (c4595d) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(c4595d.f38751a));
                }
                Tb.o oVar = (Tb.o) eVar.f551f;
                synchronized (oVar) {
                    listUnmodifiableList = Collections.unmodifiableList(new ArrayList(oVar.f7684a));
                }
                str5 = str10;
                str2 = str7;
                str3 = str11;
                str4 = str9;
                i7 = 4;
                ((w6.e) eVar.f548c).f38556b.a(new S4.f(21, eVar, str, mapUnmodifiableMap, listUnmodifiableList));
            }
        }
        C4596e c4596e = this.f38247i;
        ((InterfaceC4594c) c4596e.f38756b).a();
        c4596e.f38756b = C4596e.f38754c;
        if (str != null) {
            c4596e.f38756b = new C4603l(((B6.e) c4596e.f38755a).b(str, "userlog"));
        }
        this.f38248l.a(str);
        Ba.d dVar2 = this.f38249m;
        q qVar = (q) dVar2.f592a;
        Charset charset = O0.f39516a;
        C4676A c4676a = new C4676A();
        c4676a.f39416a = "19.3.0";
        D9.d dVar3 = qVar.f38279c;
        String str12 = (String) dVar3.f1536a;
        if (str12 == null) {
            throw new NullPointerException("Null gmpAppId");
        }
        c4676a.f39417b = str12;
        w wVar2 = qVar.f38278b;
        String str13 = wVar2.c().f38211a;
        if (str13 == null) {
            throw new NullPointerException("Null installationUuid");
        }
        c4676a.f39419d = str13;
        c4676a.f39420e = wVar2.c().f38212b;
        c4676a.f39421f = wVar2.c().f38213c;
        String str14 = (String) dVar3.f1541f;
        if (str14 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        c4676a.f39423h = str14;
        String str15 = (String) dVar3.f1542g;
        if (str15 == null) {
            throw new NullPointerException("Null displayVersion");
        }
        c4676a.f39424i = str15;
        c4676a.f39418c = i7;
        c4676a.f39426m = (byte) (c4676a.f39426m | 1);
        I i9 = new I();
        i9.f39469f = false;
        byte b8 = (byte) (i9.f39474m | 2);
        i9.f39467d = jCurrentTimeMillis;
        i9.f39474m = (byte) (b8 | 1);
        if (str == null) {
            throw new NullPointerException("Null identifier");
        }
        i9.f39465b = str;
        String str16 = q.f38276g;
        if (str16 == null) {
            throw new NullPointerException("Null generator");
        }
        i9.f39464a = str16;
        String str17 = wVar2.f38302c;
        if (str17 == null) {
            throw new NullPointerException("Null identifier");
        }
        String str18 = wVar2.c().f38211a;
        androidx.viewpager.widget.b bVar = (androidx.viewpager.widget.b) dVar3.f1543h;
        if (((J) bVar.f10327c) == null) {
            bVar.f10327c = new J(bVar);
        }
        J j = (J) bVar.f10327c;
        String str19 = (String) j.f8936b;
        if (j == null) {
            bVar.f10327c = new J(bVar);
        }
        i9.f39470g = new K(str17, str14, str15, str18, str19, (String) ((J) bVar.f10327c).f8937c);
        C4698i0 c4698i0 = new C4698i0();
        c4698i0.f39647a = 3;
        c4698i0.f39651e = (byte) (c4698i0.f39651e | 1);
        c4698i0.f39648b = str6;
        c4698i0.f39649c = str2;
        c4698i0.f39650d = g.g();
        c4698i0.f39651e = (byte) (c4698i0.f39651e | 2);
        i9.f39472i = c4698i0.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) q.f38275f.get(str8.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jA2 = g.a(qVar.f38277a);
        long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
        boolean zF2 = g.f();
        int iC2 = g.c();
        M m3 = new M();
        m3.f39491a = iIntValue;
        byte b10 = (byte) (m3.j | 1);
        m3.f39492b = str4;
        m3.f39493c = iAvailableProcessors2;
        m3.f39494d = jA2;
        m3.f39495e = blockCount2;
        m3.f39496f = zF2;
        m3.f39497g = iC2;
        m3.j = (byte) (((byte) (((byte) (((byte) (((byte) (2 | b10)) | 4)) | 8)) | 16)) | 32);
        m3.f39498h = str5;
        m3.f39499i = str3;
        i9.j = m3.a();
        i9.f39473l = 3;
        i9.f39474m = (byte) (i9.f39474m | 4);
        c4676a.j = i9.a();
        C4677B c4677bA = c4676a.a();
        B6.e eVar2 = ((B6.c) dVar2.f593b).f542b;
        y6.J j9 = c4677bA.k;
        if (j9 == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str20 = j9.f39476b;
        try {
            B6.c.f538g.getClass();
            B6.c.f(eVar2.b(str20, "report"), C4745a.f39938a.B(c4677bA));
            File fileB = eVar2.b(str20, "start-time");
            long j10 = j9.f39478d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileB), B6.c.f536e);
            try {
                outputStreamWriter.write("");
                fileB.setLastModified(j10 * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e2) {
            String strL2 = Z1.a.l("Could not persist report for session ", str20);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strL2, e2);
            }
        }
    }

    public final boolean d(D6.e eVar) throws Throwable {
        w6.e.a();
        r rVar = this.f38250n;
        if (rVar != null && rVar.f38286e.get()) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Finalizing previously open sessions.", null);
        }
        try {
            b(true, eVar, true);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Closed all previously open sessions.", null);
            }
            return true;
        } catch (Exception e2) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e2);
            return false;
        }
    }

    public final void f() {
        try {
            String strE = e();
            if (strE != null) {
                try {
                    this.f38242d.f(strE);
                } catch (IllegalArgumentException e2) {
                    Context context = this.f38239a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e2;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e10) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e10);
        }
    }

    public final void g(Task task) {
        Task task2;
        Task taskA;
        B6.e eVar = ((B6.c) this.f38249m.f593b).f542b;
        boolean zIsEmpty = B6.e.e(((File) eVar.f550e).listFiles()).isEmpty();
        TaskCompletionSource taskCompletionSource = this.f38251o;
        if (zIsEmpty && B6.e.e(((File) eVar.f551f).listFiles()).isEmpty() && B6.e.e(((File) eVar.f552g).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        s6.b bVar = s6.b.f37253a;
        bVar.f("Crash reports are available to be sent.");
        s sVar = this.f38240b;
        if (sVar.a()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Automatic data collection is enabled. Allowing upload.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            taskA = Tasks.forResult(Boolean.TRUE);
        } else {
            bVar.c("Automatic data collection is disabled.");
            bVar.f("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (sVar.f38288b) {
                task2 = sVar.f38289c.getTask();
            }
            Task taskOnSuccessTask = task2.onSuccessTask(new C4019d());
            bVar.c("Waiting for send/deleteUnsentReports to be called.");
            taskA = AbstractC4566a.a(taskOnSuccessTask, this.f38252p.getTask());
        }
        taskA.onSuccessTask(this.f38243e.f38555a, new J(22, this, task));
    }
}
