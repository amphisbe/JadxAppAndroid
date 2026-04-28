package m5;

import com.facebook.appevents.n;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import l5.C3845b;

/* JADX INFO: renamed from: m5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3920a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f34498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f34499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3920a f34500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3920a f34501f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34503b;

    static {
        String strR = n.r("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f34498c = strR;
        String strR2 = n.r("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strR3 = n.r("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f34499d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C3845b("proto"), new C3845b("json"))));
        f34500e = new C3920a(strR, null);
        f34501f = new C3920a(strR2, strR3);
    }

    public C3920a(String str, String str2) {
        this.f34502a = str;
        this.f34503b = str2;
    }

    public static C3920a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C3920a(str2, str3);
    }
}
