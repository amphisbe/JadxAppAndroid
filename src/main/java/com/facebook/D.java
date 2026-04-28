package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f19407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Exception f19408b;

    public D(E requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.f19407a = requests;
    }

    public final void a(List result) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(result, "result");
            super.onPostExecute(result);
            Exception exc = this.f19408b;
            if (exc != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1)), "java.lang.String.format(format, *args)");
                v vVar = v.f19952a;
                return;
            }
            return;
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return;
        }
        Y4.a.a(this, th);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        ArrayList arrayListB = null;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            if (Y4.a.b(this)) {
                return null;
            }
            try {
                Void[] params = (Void[]) objArr;
                if (!Y4.a.b(this)) {
                    try {
                        if (!Y4.a.b(this)) {
                            try {
                                Intrinsics.checkNotNullParameter(params, "params");
                                try {
                                    E e2 = this.f19407a;
                                    e2.getClass();
                                    String str = C.j;
                                    arrayListB = Rb.c.B(e2);
                                } catch (Exception e10) {
                                    this.f19408b = e10;
                                }
                            } catch (Throwable th) {
                                Y4.a.a(this, th);
                            }
                        }
                    } catch (Throwable th2) {
                        Y4.a.a(this, th2);
                    }
                }
                return arrayListB;
            } catch (Throwable th3) {
                Y4.a.a(this, th3);
                return arrayListB;
            }
        } catch (Throwable th4) {
            Y4.a.a(this, th4);
            return arrayListB;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            if (Y4.a.b(this)) {
                return;
            }
            try {
                a((List) obj);
            } catch (Throwable th) {
                Y4.a.a(this, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        E e2 = this.f19407a;
        if (Y4.a.b(this)) {
            return;
        }
        try {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
        if (Y4.a.b(this)) {
            return;
        }
        try {
            super.onPreExecute();
            v vVar = v.f19952a;
            if (e2.f19410a == null) {
                e2.f19410a = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
                return;
            }
            return;
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return;
        }
        Y4.a.a(this, th);
    }

    public final String toString() {
        String str = "{RequestAsyncTask:  connection: null, requests: " + this.f19407a + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        .append(\"{RequestAsyncTask: \")\n        .append(\" connection: \")\n        .append(connection)\n        .append(\", requests: \")\n        .append(requests)\n        .append(\"}\")\n        .toString()");
        return str;
    }
}
