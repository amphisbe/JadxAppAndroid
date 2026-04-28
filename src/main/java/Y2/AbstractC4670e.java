package y2;

import f7.C3471a;
import java.io.StringReader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: y2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4670e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f39255a = new ConcurrentHashMap();

    public static Object a(Class cls, String str) {
        Object objB = str == null ? null : b().b(new StringReader(str), new C3471a(cls));
        if (cls == Integer.TYPE) {
            cls = Integer.class;
        } else if (cls == Float.TYPE) {
            cls = Float.class;
        } else if (cls == Byte.TYPE) {
            cls = Byte.class;
        } else if (cls == Double.TYPE) {
            cls = Double.class;
        } else if (cls == Long.TYPE) {
            cls = Long.class;
        } else if (cls == Character.TYPE) {
            cls = Character.class;
        } else if (cls == Boolean.TYPE) {
            cls = Boolean.class;
        } else if (cls == Short.TYPE) {
            cls = Short.class;
        } else if (cls == Void.TYPE) {
            cls = Void.class;
        }
        return cls.cast(objB);
    }

    public static com.google.gson.o b() {
        ConcurrentHashMap concurrentHashMap = f39255a;
        com.google.gson.o oVar = (com.google.gson.o) concurrentHashMap.get("delegateGson");
        if (oVar != null) {
            return oVar;
        }
        com.google.gson.o oVar2 = (com.google.gson.o) concurrentHashMap.get("defaultGson");
        if (oVar2 != null) {
            return oVar2;
        }
        com.google.gson.p pVar = new com.google.gson.p();
        pVar.f20681g = true;
        pVar.j = false;
        com.google.gson.o oVarA = pVar.a();
        concurrentHashMap.put("defaultGson", oVarA);
        return oVarA;
    }
}
