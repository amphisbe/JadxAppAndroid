package y0;

import java.util.HashSet;

/* JADX INFO: renamed from: y0.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4638A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f38906a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f38907b = "media3.common";

    public static synchronized void a(String str) {
        if (f38906a.add(str)) {
            String str2 = f38907b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 2 + str.length());
            sb2.append(str2);
            sb2.append(", ");
            sb2.append(str);
            f38907b = sb2.toString();
        }
    }
}
