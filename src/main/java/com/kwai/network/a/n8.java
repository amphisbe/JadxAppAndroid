package com.kwai.network.a;

import androidx.annotation.Nullable;
import com.kwai.network.a.b8;
import com.kwai.network.library.crash.CrashUploadRateConfig;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n8 implements p8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<a> f22824a = new ArrayList<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ExceptionMessage f22825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22826b;

        public a(ExceptionMessage exceptionMessage, int i7) {
            this.f22825a = exceptionMessage;
            this.f22826b = i7;
        }
    }

    public final void a(ExceptionMessage exceptionMessage, int i7, @Nullable CountDownLatch countDownLatch) {
        if (exceptionMessage != null) {
            try {
                b8 b8Var = b8.a.f21801a;
                z7 z7Var = b8Var.f21799b;
                if (z7Var != null && z7Var.f23872a.f22492d != 2) {
                    List<CrashUploadRateConfig> list = z7Var.f23881l;
                    double d9 = z7Var.f23882m;
                    String str = z7Var.f23873b.f22422a;
                    String strA = b8Var.a();
                    for (CrashUploadRateConfig crashUploadRateConfig : list) {
                        if (crashUploadRateConfig != null && (C3139f.a(crashUploadRateConfig.f23999a) || crashUploadRateConfig.f23999a.contains(str))) {
                            if (C3139f.a(crashUploadRateConfig.f24000b) || crashUploadRateConfig.f24000b.contains(strA)) {
                                if (!C3139f.a(crashUploadRateConfig.f24001c)) {
                                    String str2 = exceptionMessage.f24048a;
                                    Iterator it = crashUploadRateConfig.f24001c.iterator();
                                    while (it.hasNext()) {
                                        if (str2.contains((String) it.next())) {
                                        }
                                    }
                                }
                                d9 = crashUploadRateConfig.f24002d;
                                break;
                            }
                        }
                    }
                    if (Math.random() >= d9) {
                        return;
                    }
                }
            } catch (Exception e2) {
                gc.a("BaseExceptionUploader", e2);
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(C3139f.a(exceptionMessage));
            C3139f.a(arrayList, countDownLatch);
        }
    }
}
