package y2;

import android.os.Environment;
import android.util.Log;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f39269a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f39270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f39271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ExecutorService f39272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r.k f39273e;

    static {
        String property = System.getProperty("file.separator");
        f39270b = System.getProperty("line.separator");
        f fVar = new f();
        fVar.f39257b = "util";
        fVar.f39258c = true;
        fVar.f39259d = true;
        fVar.f39260e = "";
        fVar.f39261f = true;
        fVar.f39262g = true;
        fVar.f39263h = true;
        fVar.f39264i = true;
        fVar.j = 2;
        fVar.k = 2;
        fVar.f39265l = 1;
        fVar.f39266m = -1;
        fVar.f39267n = AbstractC4667b.f();
        a2.f fVar2 = new a2.f(27, false);
        fVar2.f9077c = new LinkedHashMap();
        fVar2.f9078d = new LinkedHashMap();
        fVar2.f9076b = "Log";
        fVar.f39268o = fVar2;
        if (!"mounted".equals(Environment.getExternalStorageState()) || AbstractC4667b.d().getExternalFilesDir(null) == null) {
            fVar.f39256a = AbstractC4667b.d().getFilesDir() + property + "log" + property;
        } else {
            fVar.f39256a = AbstractC4667b.d().getExternalFilesDir(null) + property + "log" + property;
        }
        f39271c = fVar;
        f39272d = Executors.newSingleThreadExecutor();
        f39273e = new r.k();
    }

    public static void a(Object... objArr) {
        e(3, f39271c.a(), objArr);
    }

    public static void b(Object... objArr) {
        e(6, f39271c.a(), objArr);
    }

    public static String c(Object obj) {
        String string;
        if (obj == null) {
            return "null";
        }
        r.k kVar = f39273e;
        if (!kVar.isEmpty()) {
            Class<?> cls = obj.getClass();
            if (cls.isAnonymousClass() || cls.isSynthetic()) {
                Type[] genericInterfaces = cls.getGenericInterfaces();
                if (genericInterfaces.length == 1) {
                    Type rawType = genericInterfaces[0];
                    while (rawType instanceof ParameterizedType) {
                        rawType = ((ParameterizedType) rawType).getRawType();
                    }
                    string = rawType.toString();
                } else {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    while (genericSuperclass instanceof ParameterizedType) {
                        genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                    }
                    string = genericSuperclass.toString();
                }
                if (string.startsWith("class ")) {
                    string = string.substring(6);
                } else if (string.startsWith("interface ")) {
                    string = string.substring(10);
                }
                try {
                    cls = Class.forName(string);
                } catch (ClassNotFoundException e2) {
                    e2.printStackTrace();
                }
            }
            AbstractC4549a.o(kVar.getOrDefault(cls, null));
        }
        return AbstractC4667b.o(-1, obj);
    }

    public static String d(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        if (fileName != null) {
            return fileName;
        }
        String className = stackTraceElement.getClassName();
        String[] strArrSplit = className.split("\\.");
        if (strArrSplit.length > 0) {
            className = strArrSplit[strArrSplit.length - 1];
        }
        int iIndexOf = className.indexOf(36);
        if (iIndexOf != -1) {
            className = className.substring(0, iIndexOf);
        }
        return AbstractC3879d.m(className, ".java");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(int r16, java.lang.String r17, java.lang.Object... r18) {
        /*
            Method dump skipped, instruction units count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.g.e(int, java.lang.String, java.lang.Object[]):void");
    }

    public static void f(int i7, String str, String str2) {
        Log.println(i7, str, str2);
        f39271c.getClass();
    }

    public static void g(int i7, String str, String str2) {
        if (!f39271c.f39263h) {
            f(i7, str, str2);
            return;
        }
        for (String str3 : str2.split(f39270b)) {
            f(i7, str, "│ " + str3);
        }
    }

    public static void h(Object... objArr) {
        e(2, f39271c.a(), objArr);
    }
}
