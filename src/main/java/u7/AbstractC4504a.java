package u7;

import A0.e;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: u7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4504a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f37845a = new e();

    public static String a(String str, String str2) {
        Pattern pattern = AbstractC4505b.f37846a;
        String str3 = "<script type=\"text/javascript\">" + str + "</script>";
        android.support.v4.media.session.a.b(str2, "HTML is null or empty");
        ArrayList arrayList = new ArrayList();
        int length = str2.length();
        int i7 = 0;
        while (i7 < length) {
            int iIndexOf = str2.indexOf("<!--", i7);
            if (iIndexOf >= 0) {
                int iIndexOf2 = str2.indexOf("-->", iIndexOf);
                if (iIndexOf2 >= 0) {
                    arrayList.add(new int[]{iIndexOf, iIndexOf2});
                    i7 = iIndexOf2 + 3;
                } else {
                    arrayList.add(new int[]{iIndexOf, length});
                }
            }
            i7 = length;
        }
        int[][] iArr = (int[][]) arrayList.toArray((int[][]) Array.newInstance((Class<?>) Integer.TYPE, 0, 2));
        StringBuilder sb2 = new StringBuilder(str3.length() + str2.length() + 16);
        return (AbstractC4505b.b(str2, sb2, AbstractC4505b.f37847b, str3, iArr) || AbstractC4505b.a(str2, sb2, AbstractC4505b.f37846a, str3, iArr) || AbstractC4505b.b(str2, sb2, AbstractC4505b.f37849d, str3, iArr) || AbstractC4505b.a(str2, sb2, AbstractC4505b.f37848c, str3, iArr) || AbstractC4505b.b(str2, sb2, AbstractC4505b.f37851f, str3, iArr) || AbstractC4505b.a(str2, sb2, AbstractC4505b.f37850e, str3, iArr) || AbstractC4505b.a(str2, sb2, AbstractC4505b.f37852g, str3, iArr)) ? sb2.toString() : str3.concat(str2);
    }
}
