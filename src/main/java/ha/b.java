package Ha;

import K9.p;
import K9.t;
import androidx.exifinterface.media.ExifInterface;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f3851a = t.J0(p.f0('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f3852b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listF0 = p.f0("Boolean", "Z", "Char", "C", "Byte", "B", "Short", ExifInterface.LATITUDE_SOUTH, "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iL = I4.d.l(0, listF0.size() - 1, 2);
        if (iL >= 0) {
            int i7 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f3851a;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listF0.get(i7));
                int i9 = i7 + 1;
                linkedHashMap.put(sb2.toString(), listF0.get(i9));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('/');
                linkedHashMap.put(com.mbridge.msdk.video.bt.component.e.i(sb3, (String) listF0.get(i7), "Array"), "[" + ((String) listF0.get(i9)));
                if (i7 == iL) {
                    break;
                } else {
                    i7 += 2;
                }
            }
        }
        linkedHashMap.put(f3851a + "/Unit", ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : p.f0("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : p.f0("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(linkedHashMap, Z1.a.l("collections/", str3), "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i10 = 0; i10 < 23; i10++) {
            String strK = AbstractC3879d.k(i10, "Function");
            StringBuilder sb4 = new StringBuilder();
            String str4 = f3851a;
            sb4.append(str4);
            sb4.append("/jvm/functions/Function");
            sb4.append(i10);
            a(linkedHashMap, strK, sb4.toString());
            a(linkedHashMap, "reflect/KFunction" + i10, str4 + "/reflect/KFunction");
        }
        for (String str5 : p.f0("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(linkedHashMap, AbstractC3879d.m(str5, ".Companion"), com.mbridge.msdk.video.bt.component.e.j(new StringBuilder(), f3851a, "/jvm/internal/", str5, "CompanionObject"));
        }
        f3852b = linkedHashMap;
    }

    public static final void a(LinkedHashMap linkedHashMap, String str, String str2) {
        linkedHashMap.put(f3851a + '/' + str, "L" + str2 + ';');
    }

    public static final String b(String classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        String str = (String) f3852b.get(classId);
        if (str != null) {
            return str;
        }
        return "L" + u.Z(classId, '.', '$') + ';';
    }
}
