package J;

import A0.o;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import r.j;
import r.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f4173a = new j(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f4174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f4176d;

    static {
        i iVar = new i();
        iVar.f4183a = "fonts-androidx";
        iVar.f4184b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), iVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f4174b = threadPoolExecutor;
        f4175c = new Object();
        f4176d = new k();
    }

    public static e a(String str, Context context, A5.e eVar, int i7) {
        j jVar = f4173a;
        Typeface typeface = (Typeface) jVar.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            o oVarA = b.a(context, eVar);
            int i9 = 1;
            g[] gVarArr = (g[]) oVarA.f53c;
            int i10 = oVarA.f52b;
            if (i10 != 0) {
                i9 = i10 != 1 ? -3 : -2;
            } else if (gVarArr != null && gVarArr.length != 0) {
                int length = gVarArr.length;
                i9 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    int i12 = gVarArr[i11].f4181e;
                    if (i12 == 0) {
                        i11++;
                    } else if (i12 >= 0) {
                        i9 = i12;
                    }
                }
            }
            if (i9 != 0) {
                return new e(i9);
            }
            Typeface typefaceO = E.h.f2037a.o(context, gVarArr, i7);
            if (typefaceO == null) {
                return new e(-3);
            }
            jVar.put(str, typefaceO);
            return new e(typefaceO);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }
}
