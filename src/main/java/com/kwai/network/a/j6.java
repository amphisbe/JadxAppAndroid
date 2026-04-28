package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class j6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j6 f22418c = new j6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g6 f22416a = new f6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g6 f22417b = new h6();

    public final g6 a(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 32) {
                if (iHashCode == 48563 && str.equals("1.0")) {
                    return f22417b;
                }
            } else if (str.equals(" ")) {
                return f22416a;
            }
        }
        return null;
    }
}
