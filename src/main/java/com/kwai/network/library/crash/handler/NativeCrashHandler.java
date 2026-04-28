package com.kwai.network.library.crash.handler;

import androidx.annotation.Keep;
import com.kwai.network.a.b8;
import com.kwai.network.a.c8;
import com.kwai.network.a.g8;
import com.kwai.network.a.gc;
import com.kwai.network.a.p8;
import com.kwai.network.a.r8;
import com.kwai.network.a.z8;
import com.kwai.network.library.crash.model.message.NativeExceptionMessage;
import e8.c;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeCrashHandler extends g8 {
    public static final NativeExceptionMessage k = new NativeExceptionMessage();

    @Keep
    public static void onCallFromNative() throws Throwable {
        Throwable th;
        NativeExceptionMessage nativeExceptionMessage = k;
        gc.a("NativeCrashHandler", "onCallFromNative NativeCrashHandler.doCrash()");
        NativeCrashHandler nativeCrashHandler = c.f31470a;
        File file = nativeCrashHandler.f22149c;
        File file2 = nativeCrashHandler.f22152f;
        File file3 = nativeCrashHandler.f22153g;
        p8 p8Var = nativeCrashHandler.f22154h;
        File file4 = null;
        try {
            if (!file.exists() && !file.mkdirs()) {
                nativeExceptionMessage.f24060o += "create " + file.getPath() + " failed!\n";
                if (p8Var != null) {
                    nativeExceptionMessage.toJson().toString();
                }
            }
            StringBuilder sb2 = new StringBuilder();
            String str = g8.f22146i;
            sb2.append(str);
            sb2.append(".msg");
            File file5 = new File(file, sb2.toString());
            if (file2 == null) {
                try {
                    file2 = new File(file, str + ".jtrace");
                } catch (Throwable th2) {
                    th = th2;
                    file4 = file5;
                    try {
                        nativeExceptionMessage.f24060o += th;
                        gc.b(th);
                        if (file4 != null) {
                            try {
                                z8.a(file4, nativeExceptionMessage.toJson().toString());
                            } catch (Throwable th3) {
                                th = th3;
                                gc.b(th);
                                if (p8Var == null) {
                                    return;
                                }
                                z8.a(th);
                            }
                        }
                        z8.b(file2);
                        NativeCrashHandler nativeCrashHandler2 = c.f31470a;
                        nativeCrashHandler2.a(file);
                        z8.a(p8Var, "NativeCrashHandler", nativeCrashHandler2.f22150d);
                        nativeCrashHandler2.a();
                        z8.c(file3);
                        return;
                    } catch (Throwable th4) {
                        if (file4 != null) {
                            try {
                                z8.a(file4, nativeExceptionMessage.toJson().toString());
                            } catch (Throwable th5) {
                                gc.b(th5);
                                if (p8Var != null) {
                                    z8.a(th5);
                                }
                                throw th4;
                            }
                        }
                        z8.b(file2);
                        NativeCrashHandler nativeCrashHandler3 = c.f31470a;
                        nativeCrashHandler3.a(file);
                        z8.a(p8Var, "NativeCrashHandler", nativeCrashHandler3.f22150d);
                        nativeCrashHandler3.a();
                        z8.c(file3);
                        throw th4;
                    }
                }
            }
            if (file3 == null) {
                file3 = new File(file, str + ".minfo");
            }
            z8.a((Throwable) null, nativeExceptionMessage, b8.a.f21801a.f21799b.f23880i);
            z8.a(nativeExceptionMessage, 4);
            c8 c8Var = nativeCrashHandler.f22147a;
            if (c8Var != null) {
                c8Var.a(4, nativeExceptionMessage);
            }
            try {
                z8.a(file5, nativeExceptionMessage.toJson().toString());
                z8.b(file2);
                nativeCrashHandler.a(file);
                z8.a(p8Var, "NativeCrashHandler", nativeCrashHandler.f22150d);
                nativeCrashHandler.a();
                z8.c(file3);
            } catch (Throwable th6) {
                th = th6;
                gc.b(th);
                if (p8Var == null) {
                    return;
                }
                z8.a(th);
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // com.kwai.network.a.g8
    public final void a(File[] fileArr, CountDownLatch countDownLatch) {
        r8 r8Var = new r8();
        r8Var.f22904a = this.f22154h;
        for (File file : fileArr) {
            r8Var.a(file, countDownLatch);
        }
    }
}
