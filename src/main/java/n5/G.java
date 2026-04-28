package n5;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f34916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ G[] f34917b;

    /* JADX INFO: Fake field, exist only in values array */
    G EF15;

    static {
        G g10 = new G("UNKNOWN_MOBILE_SUBTYPE", 0);
        G g11 = new G("GPRS", 1);
        G g12 = new G("EDGE", 2);
        G g13 = new G("UMTS", 3);
        G g14 = new G("CDMA", 4);
        G g15 = new G("EVDO_0", 5);
        G g16 = new G("EVDO_A", 6);
        G g17 = new G("RTT", 7);
        G g18 = new G("HSDPA", 8);
        G g19 = new G("HSUPA", 9);
        G g20 = new G("HSPA", 10);
        G g21 = new G("IDEN", 11);
        G g22 = new G("EVDO_B", 12);
        G g23 = new G("LTE", 13);
        G g24 = new G("EHRPD", 14);
        G g25 = new G("HSPAP", 15);
        G g26 = new G("GSM", 16);
        G g27 = new G("TD_SCDMA", 17);
        G g28 = new G("IWLAN", 18);
        G g29 = new G("LTE_CA", 19);
        f34917b = new G[]{g10, g11, g12, g13, g14, g15, g16, g17, g18, g19, g20, g21, g22, g23, g24, g25, g26, g27, g28, g29, new G("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f34916a = sparseArray;
        sparseArray.put(0, g10);
        sparseArray.put(1, g11);
        sparseArray.put(2, g12);
        sparseArray.put(3, g13);
        sparseArray.put(4, g14);
        sparseArray.put(5, g15);
        sparseArray.put(6, g16);
        sparseArray.put(7, g17);
        sparseArray.put(8, g18);
        sparseArray.put(9, g19);
        sparseArray.put(10, g20);
        sparseArray.put(11, g21);
        sparseArray.put(12, g22);
        sparseArray.put(13, g23);
        sparseArray.put(14, g24);
        sparseArray.put(15, g25);
        sparseArray.put(16, g26);
        sparseArray.put(17, g27);
        sparseArray.put(18, g28);
        sparseArray.put(19, g29);
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f34917b.clone();
    }
}
