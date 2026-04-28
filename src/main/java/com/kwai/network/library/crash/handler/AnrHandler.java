package com.kwai.network.library.crash.handler;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import androidx.annotation.Keep;
import com.kwai.network.a.b8;
import com.kwai.network.a.c8;
import com.kwai.network.a.d7;
import com.kwai.network.a.f8;
import com.kwai.network.a.g8;
import com.kwai.network.a.gc;
import com.kwai.network.a.m8;
import com.kwai.network.a.p8;
import com.kwai.network.a.r7;
import com.kwai.network.a.z8;
import com.kwai.network.library.crash.model.message.AnrExceptionMessage;
import com.kwai.network.library.crash.model.message.AnrReason;
import e8.AbstractC3377b;
import e8.C3376a;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class AnrHandler extends g8 {
    public static final int k = Process.myPid();

    static {
        Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
        r7.a(21);
    }

    public static void b(int i7, AnrExceptionMessage anrExceptionMessage, boolean z3) throws Throwable {
        gc.a("AnrHandler", "ANR dumpAnrReason tracePath=null index=" + i7 + " dirReady=" + z3);
        AnrHandler anrHandler = AbstractC3377b.f31469a;
        p8 p8Var = anrHandler.f22154h;
        try {
            File file = anrHandler.f22149c;
            StringBuilder sb2 = new StringBuilder();
            Looper.getMainLooper().dump(new C3376a(sb2), "");
            anrExceptionMessage.H = sb2.substring(0, sb2.length() - 1);
            String string = anrExceptionMessage.toJson().toString();
            StringBuilder sb3 = new StringBuilder();
            String str = g8.f22146i;
            sb3.append(str);
            sb3.append("-");
            sb3.append(i7);
            sb3.append(".dump");
            File file2 = new File(file, sb3.toString());
            if (z3) {
                File file3 = new File(file, str + "-" + i7 + ".msg");
                File file4 = new File(file, str + "-" + i7 + ".minfo");
                z8.a(file3, string);
                anrHandler.a(file);
                if (p8Var != null) {
                    anrExceptionMessage.toString();
                }
                z8.a(p8Var, "AnrHandler", file2);
                anrHandler.a();
                z8.c(file4);
            } else if (p8Var != null) {
                anrExceptionMessage.toString();
            }
            File file5 = new File(file, str + "-" + i7 + ".anr");
            gc.a("AnrHandler", "ANR getAnrReason");
            d7.a(new f8(file5), 0L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            gc.b(th);
            if (p8Var != null) {
                z8.a(th);
            }
        }
    }

    public static void c(File file) {
        gc.a("AnrHandler", "ANR getAnrReasonInner");
        p8 p8Var = AbstractC3377b.f31469a.f22154h;
        try {
            ActivityManager activityManager = (ActivityManager) b8.a.f21801a.f21799b.f23880i.getSystemService("activity");
            if (activityManager == null) {
                return;
            }
            ActivityManager.ProcessErrorStateInfo processErrorStateInfo = null;
            for (int i7 = 0; i7 < 20; i7++) {
                List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                if (processesInErrorState != null) {
                    Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ActivityManager.ProcessErrorStateInfo next = it.next();
                        if (next.condition == 2) {
                            processErrorStateInfo = next;
                            break;
                        }
                    }
                }
                if (processErrorStateInfo != null) {
                    break;
                }
                Thread.sleep(500L);
            }
            if (processErrorStateInfo != null && processErrorStateInfo.pid == k) {
                AnrReason anrReason = new AnrReason();
                anrReason.f24035a = processErrorStateInfo.tag;
                anrReason.f24036b = processErrorStateInfo.shortMsg;
                anrReason.f24037c = processErrorStateInfo.longMsg;
                z8.a(file, anrReason.toJson().toString());
            }
        } catch (Throwable th) {
            if (p8Var != null) {
                th.toString();
            }
        }
    }

    @Keep
    public static void onCallFromNative(int i7) {
        gc.a("AnrHandler", "ANR onCallFromNative index=" + i7);
        synchronized (AnrHandler.class) {
            gc.a("AnrHandler", "ANR dumpAnr tracePath=null index=" + i7);
            AnrExceptionMessage anrExceptionMessage = new AnrExceptionMessage();
            AnrHandler anrHandler = AbstractC3377b.f31469a;
            File file = anrHandler.f22149c;
            boolean z3 = true;
            try {
                if (!file.exists() && !file.mkdirs()) {
                    gc.a("AnrHandler", "ANR dumpAnr create dir failed.");
                    anrExceptionMessage.f24060o += "create " + file.getPath() + " failed!\n";
                    z3 = false;
                }
                z8.a((Throwable) null, anrExceptionMessage, b8.a.f21801a.f21799b.f23880i);
                z8.a(anrExceptionMessage, 3);
                c8 c8Var = anrHandler.f22147a;
                if (c8Var != null) {
                    c8Var.a(3, anrExceptionMessage);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    @Override // com.kwai.network.a.g8
    public final void a(File[] fileArr, CountDownLatch countDownLatch) {
        m8 m8Var = new m8();
        m8Var.f22904a = this.f22154h;
        for (File file : fileArr) {
            m8Var.a(file, countDownLatch);
        }
    }
}
