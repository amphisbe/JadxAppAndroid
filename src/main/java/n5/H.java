package n5;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f34918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ H[] f34919b;

    /* JADX INFO: Fake field, exist only in values array */
    H EF15;

    static {
        H h9 = new H("MOBILE", 0);
        H h10 = new H("WIFI", 1);
        H h11 = new H("MOBILE_MMS", 2);
        H h12 = new H("MOBILE_SUPL", 3);
        H h13 = new H("MOBILE_DUN", 4);
        H h14 = new H("MOBILE_HIPRI", 5);
        H h15 = new H("WIMAX", 6);
        H h16 = new H("BLUETOOTH", 7);
        H h17 = new H("DUMMY", 8);
        H h18 = new H("ETHERNET", 9);
        H h19 = new H("MOBILE_FOTA", 10);
        H h20 = new H("MOBILE_IMS", 11);
        H h21 = new H("MOBILE_CBS", 12);
        H h22 = new H("WIFI_P2P", 13);
        H h23 = new H("MOBILE_IA", 14);
        H h24 = new H("MOBILE_EMERGENCY", 15);
        H h25 = new H("PROXY", 16);
        H h26 = new H("VPN", 17);
        H h27 = new H("NONE", 18);
        f34919b = new H[]{h9, h10, h11, h12, h13, h14, h15, h16, h17, h18, h19, h20, h21, h22, h23, h24, h25, h26, h27};
        SparseArray sparseArray = new SparseArray();
        f34918a = sparseArray;
        sparseArray.put(0, h9);
        sparseArray.put(1, h10);
        sparseArray.put(2, h11);
        sparseArray.put(3, h12);
        sparseArray.put(4, h13);
        sparseArray.put(5, h14);
        sparseArray.put(6, h15);
        sparseArray.put(7, h16);
        sparseArray.put(8, h17);
        sparseArray.put(9, h18);
        sparseArray.put(10, h19);
        sparseArray.put(11, h20);
        sparseArray.put(12, h21);
        sparseArray.put(13, h22);
        sparseArray.put(14, h23);
        sparseArray.put(15, h24);
        sparseArray.put(16, h25);
        sparseArray.put(17, h26);
        sparseArray.put(-1, h27);
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f34919b.clone();
    }
}
