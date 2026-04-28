package Z;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static U.b a(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1567968963) {
                if (iHashCode != -154594663) {
                    if (iHashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new U.a(str2, 5);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new U.a(str2, 2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new U.a(str2, 0);
            }
        }
        return new U.a(str2, 4);
    }
}
