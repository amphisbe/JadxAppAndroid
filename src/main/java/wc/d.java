package wc;

import Pb.Q;
import Pb.W;
import Pb.X;
import Pb.b0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import c7.i;
import c7.j;
import c7.k;
import com.google.gson.o;
import com.google.gson.s;
import com.google.gson.u;
import com.google.gson.v;
import f7.C3471a;
import java.io.Reader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jc.e;
import jc.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38665a = new b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f38666b = new b(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f38667c = new b(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f38668d = new b(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f38669e = new b(4);

    public static Object a(X x3, Type type) {
        Object objC;
        boolean zH = x3.h();
        b0 b0Var = x3.f6534g;
        if (!zH) {
            try {
                b0 b0VarF = android.support.v4.media.session.a.f(b0Var);
                W wK = x3.k();
                wK.f6523g = b0VarF;
                throw new rc.a(wK.a());
            } finally {
            }
        }
        if (type == b0.class) {
            try {
                return android.support.v4.media.session.a.f(b0Var);
            } finally {
            }
        }
        e eVar = e.f33538a;
        eVar.getClass();
        if ((eVar instanceof jc.d) && type == Bitmap.class) {
            return BitmapFactory.decodeStream(b0Var.byteStream());
        }
        Q q10 = x3.f6528a;
        boolean zEquals = "false".equals(q10.b("data-decrypt"));
        q10.getClass();
        Intrinsics.checkNotNullParameter(nc.a.class, "type");
        o oVar = ((nc.a) nc.a.class.cast(q10.f6508e.get(nc.a.class))).f35219a;
        try {
            if (!zEquals || type == String.class) {
                String strString = b0Var.string();
                if (!zEquals) {
                    f.f33539g.getClass();
                }
                if (type == String.class) {
                    return strString;
                }
                objC = oVar.c(strString, type);
            } else {
                Reader readerCharStream = b0Var.charStream();
                oVar.getClass();
                objC = oVar.b(readerCharStream, new C3471a(type));
            }
            if (objC != null) {
                b0Var.close();
                return objC;
            }
            throw new IllegalStateException("GsonConverter Could not deserialize body as " + type);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static List b(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        List list = f.f33539g.f33543d;
        if (list.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof qc.b) {
                if (!list.contains(((qc.b) obj).f36526a)) {
                    arrayList2.add(obj);
                }
            } else if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map == null) {
                    map = null;
                } else {
                    List list2 = f.f33539g.f33543d;
                    if (!list2.isEmpty()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            String string = entry.getKey().toString();
                            if (!list2.contains(string)) {
                                linkedHashMap.put(string, entry.getValue());
                            }
                        }
                        map = linkedHashMap;
                    }
                }
                if (map != null && map.size() != 0) {
                    arrayList2.add(obj);
                }
            } else {
                if (obj instanceof v) {
                    v vVar = (v) obj;
                    if (vVar == null) {
                        vVar = null;
                    } else {
                        List list3 = f.f33539g.f33543d;
                        if (!list3.isEmpty()) {
                            v vVar2 = new v();
                            Iterator it = ((j) vVar.f20690a.entrySet()).iterator();
                            while (((i) it).hasNext()) {
                                k kVarB = ((i) it).b();
                                String str = (String) kVarB.getKey();
                                if (!list3.contains(str)) {
                                    Object obj2 = (s) kVarB.getValue();
                                    if (obj2 == null) {
                                        obj2 = u.f20689a;
                                    }
                                    vVar2.f20690a.put(str, obj2);
                                }
                            }
                            vVar = vVar2;
                        }
                    }
                    if (vVar == null || vVar.f20690a.f12207d == 0) {
                    }
                }
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static Type c(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getRawType() == qc.c.class) {
            return parameterizedType.getActualTypeArguments()[0];
        }
        return null;
    }

    public static boolean d(s sVar) {
        try {
            String strJ = sVar.j();
            if (!"".equals(strJ)) {
                if (!"null".equals(strJ)) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
