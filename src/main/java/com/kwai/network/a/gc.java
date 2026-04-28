package com.kwai.network.a;

import android.util.Log;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f22156a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fc f22157b = new hc();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List<fc> f22158c = new CopyOnWriteArrayList();

    public static void a(boolean z3) {
        f22156a = z3 || ec.b();
        List<fc> list = f22158c;
        list.clear();
        list.add(f22157b);
    }

    public static String b(String str) {
        return AbstractC3879d.m(str, " ");
    }

    public static void c(String str, String str2) {
        String strB = b(str2);
        for (fc fcVar : f22158c) {
            if (fcVar != null) {
                try {
                    fcVar.b(a(str), strB);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void d(String str, String str2) {
        String strB = b(str2);
        for (fc fcVar : f22158c) {
            if (fcVar != null) {
                try {
                    fcVar.a(a(str), strB);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void e(String str, String str2) {
        if (str2.length() <= 4000) {
            b(str, str2);
        } else {
            b(str, str2.substring(0, 4000));
            e(str, str2.substring(4000));
        }
    }

    public static void f(String str, String str2) {
        String strB = b(str2);
        for (fc fcVar : f22158c) {
            if (fcVar != null) {
                try {
                    fcVar.c(a(str), strB);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static /* synthetic */ String a(String str) {
        return AbstractC4549a.g("KwaiAdSdk[", str, "]: ");
    }

    public static void b(String str, String str2) {
        for (fc fcVar : f22158c) {
            if (fcVar != null) {
                try {
                    fcVar.d(str, str2);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void a(String str, String str2) {
        e(AbstractC4549a.g("KwaiAdSdk[", str, "]: "), b(str2));
    }

    public static void b(Throwable th) {
        if (th != null) {
            for (fc fcVar : f22158c) {
                if (fcVar != null) {
                    try {
                        fcVar.a(th);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static void a(String str, String str2, Throwable th) {
        String strB = b(str2 + '\n' + Log.getStackTraceString(th));
        for (fc fcVar : f22158c) {
            if (fcVar != null) {
                try {
                    fcVar.b(a(str), strB);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void a(Throwable th) {
        if (th != null) {
            for (fc fcVar : f22158c) {
                if (fcVar != null) {
                    try {
                        fcVar.a(th);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static void a(String str, Throwable th) {
        String strB = b(Log.getStackTraceString(th));
        for (fc fcVar : f22158c) {
            if (fcVar != null) {
                try {
                    fcVar.c(a(str), strB);
                } catch (Exception unused) {
                }
            }
        }
    }
}
