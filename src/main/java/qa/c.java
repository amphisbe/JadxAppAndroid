package Qa;

import androidx.exifinterface.media.ExifInterface;
import com.adjust.sdk.Constants;
import ha.k;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public enum c {
    BOOLEAN(k.f32844f, "boolean", "Z", "java.lang.Boolean"),
    CHAR(k.f32845g, "char", "C", "java.lang.Character"),
    BYTE(k.f32846h, "byte", "B", "java.lang.Byte"),
    SHORT(k.f32847i, "short", ExifInterface.LATITUDE_SOUTH, "java.lang.Short"),
    INT(k.j, "int", "I", "java.lang.Integer"),
    FLOAT(k.k, "float", "F", "java.lang.Float"),
    LONG(k.f32848l, Constants.LONG, "J", "java.lang.Long"),
    DOUBLE(k.f32849m, "double", "D", "java.lang.Double");


    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap f6763m = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final EnumMap f6764n = new EnumMap(k.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap f6765o = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HashSet f6766p = new HashSet();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap f6767q = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f6769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ia.c f6772d;

    static {
        for (c cVar : values()) {
            f6763m.put(cVar.f6770b, cVar);
            f6764n.put(cVar.d(), cVar);
            f6765o.put(cVar.c(), cVar);
            String strReplace = cVar.f6772d.b().replace('.', '/');
            f6766p.add(strReplace);
            f6767q.put(strReplace, com.mbridge.msdk.video.bt.component.e.j(new StringBuilder("("), cVar.f6771c, ")L", strReplace, ";"));
        }
    }

    c(k kVar, String str, String str2, String str3) {
        if (kVar == null) {
            a(8);
            throw null;
        }
        this.f6769a = kVar;
        this.f6770b = str;
        this.f6771c = str2;
        this.f6772d = new Ia.c(str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r8) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Qa.c.a(int):void");
    }

    public static c b(String str) {
        c cVar = (c) f6763m.get(str);
        if (cVar != null) {
            return cVar;
        }
        throw new AssertionError("Non-primitive type name passed: ".concat(str));
    }

    public final String c() {
        String str = this.f6771c;
        if (str != null) {
            return str;
        }
        a(14);
        throw null;
    }

    public final k d() {
        k kVar = this.f6769a;
        if (kVar != null) {
            return kVar;
        }
        a(12);
        throw null;
    }
}
