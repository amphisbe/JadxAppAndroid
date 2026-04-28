package Ba;

import Da.Q;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import androidx.exifinterface.media.ExifInterface;
import com.applovin.impl.N;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import ya.C4731h;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Va.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f604b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f605c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f606d = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f607e = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f608f = new g();

    public static String[] b(String... signatures) {
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static l c(String representation) {
        Qa.c cVar;
        l jVar;
        Intrinsics.checkNotNullParameter(representation, "representation");
        representation.getClass();
        char cCharAt = representation.charAt(0);
        Qa.c[] cVarArrValues = Qa.c.values();
        int length = cVarArrValues.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                cVar = null;
                break;
            }
            cVar = cVarArrValues[i7];
            if (cVar.c().charAt(0) == cCharAt) {
                break;
            }
            i7++;
        }
        if (cVar != null) {
            return new k(cVar);
        }
        if (cCharAt == 'V') {
            return new k(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            jVar = new i(c(strSubstring));
        } else {
            if (cCharAt == 'L') {
                u.I(representation, ';');
            }
            String strSubstring2 = representation.substring(1, representation.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            jVar = new j(strSubstring2);
        }
        return jVar;
    }

    public static j d(String internalName) {
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        return new j(internalName);
    }

    public static LinkedHashSet e(String internalName, String... signatures) {
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    public static LinkedHashSet f(String name, String... signatures) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        return e(i(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public static LinkedHashSet g(String name, String... signatures) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        return e(j(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public static String h(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/util/function/".concat(name);
    }

    public static String i(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/lang/" + name;
    }

    public static String j(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/util/".concat(name);
    }

    public static String k(l type) {
        String strC;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof i) {
            return "[" + k(((i) type).f612i);
        }
        if (type instanceof k) {
            Qa.c cVar = ((k) type).f614i;
            return (cVar == null || (strC = cVar.c()) == null) ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : strC;
        }
        if (type instanceof j) {
            return N.n(new StringBuilder("L"), ((j) type).f613i, ';');
        }
        throw new A0.f();
    }

    @Override // Va.n
    public AbstractC0685y a(Q proto, String flexibleId, B lowerBound, B upperBound) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(flexibleId, "flexibleId");
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        return !Intrinsics.areEqual(flexibleId, "kotlin.jvm.PlatformType") ? bb.l.c(bb.k.f11892m, flexibleId, lowerBound.toString(), upperBound.toString()) : proto.j(Ga.k.f3396g) ? new C4731h(lowerBound, upperBound) : AbstractC0664c.f(lowerBound, upperBound);
    }
}
