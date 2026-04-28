package Ca;

import K9.F;
import com.facebook.appevents.n;
import java.util.LinkedHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Rb.c f1029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f1030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f1031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f1032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f1033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f1034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f1035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f1036i;
    public static final /* synthetic */ a[] j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1037a;

    static {
        a aVar = new a("UNKNOWN", 0, 0);
        f1031d = aVar;
        a aVar2 = new a("CLASS", 1, 1);
        f1032e = aVar2;
        a aVar3 = new a("FILE_FACADE", 2, 2);
        f1033f = aVar3;
        a aVar4 = new a("SYNTHETIC_CLASS", 3, 3);
        f1034g = aVar4;
        a aVar5 = new a("MULTIFILE_CLASS", 4, 4);
        f1035h = aVar5;
        a aVar6 = new a("MULTIFILE_CLASS_PART", 5, 5);
        f1036i = aVar6;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
        j = aVarArr;
        n.m(aVarArr);
        f1029b = new Rb.c(3);
        a[] aVarArrValues = values();
        int iA = F.A(aVarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (a aVar7 : aVarArrValues) {
            linkedHashMap.put(Integer.valueOf(aVar7.f1037a), aVar7);
        }
        f1030c = linkedHashMap;
    }

    public a(String str, int i7, int i9) {
        this.f1037a = i9;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) j.clone();
    }
}
