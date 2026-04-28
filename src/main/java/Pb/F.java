package Pb;

import com.applovin.sdk.AppLovinEventParameters;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class F {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f6418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f6419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6421i;
    public final boolean j;

    public F(String scheme, String username, String password, String host, int i7, ArrayList pathSegments, ArrayList arrayList, String str, String url) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f6413a = scheme;
        this.f6414b = username;
        this.f6415c = password;
        this.f6416d = host;
        this.f6417e = i7;
        this.f6418f = pathSegments;
        this.f6419g = arrayList;
        this.f6420h = str;
        this.f6421i = url;
        this.j = Intrinsics.areEqual(scheme, "https");
    }

    public final String a() {
        if (this.f6415c.length() == 0) {
            return "";
        }
        int length = this.f6413a.length() + 3;
        String str = this.f6421i;
        String strSubstring = str.substring(mb.u.O(str, ':', length, false, 4) + 1, mb.u.O(str, '@', 0, false, 6));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int length = this.f6413a.length() + 3;
        String str = this.f6421i;
        int iO = mb.u.O(str, '/', length, false, 4);
        String strSubstring = str.substring(iO, Qb.c.e(iO, str.length(), str, "?#"));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList c() {
        int length = this.f6413a.length() + 3;
        String str = this.f6421i;
        int iO = mb.u.O(str, '/', length, false, 4);
        int iE = Qb.c.e(iO, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iO < iE) {
            int i7 = iO + 1;
            int iF = Qb.c.f(str, i7, iE, '/');
            String strSubstring = str.substring(i7, iF);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iO = iF;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f6419g == null) {
            return null;
        }
        String str = this.f6421i;
        int iO = mb.u.O(str, '?', 0, false, 6) + 1;
        String strSubstring = str.substring(iO, Qb.c.f(str, iO, str.length(), '#'));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.f6414b.length() == 0) {
            return "";
        }
        int length = this.f6413a.length() + 3;
        String str = this.f6421i;
        String strSubstring = str.substring(length, Qb.c.e(length, str.length(), str, ":@"));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof F) && Intrinsics.areEqual(((F) obj).f6421i, this.f6421i);
    }

    public final E f() {
        String strSubstring;
        E e2 = new E();
        String scheme = this.f6413a;
        e2.f6405a = scheme;
        String strE = e();
        Intrinsics.checkNotNullParameter(strE, "<set-?>");
        e2.f6406b = strE;
        String strA = a();
        Intrinsics.checkNotNullParameter(strA, "<set-?>");
        e2.f6407c = strA;
        e2.f6408d = this.f6416d;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        int i7 = Intrinsics.areEqual(scheme, "http") ? 80 : Intrinsics.areEqual(scheme, "https") ? 443 : -1;
        int i9 = this.f6417e;
        e2.f6409e = i9 != i7 ? i9 : -1;
        ArrayList arrayList = e2.f6410f;
        arrayList.clear();
        arrayList.addAll(c());
        e2.c(d());
        if (this.f6420h == null) {
            strSubstring = null;
        } else {
            String str = this.f6421i;
            strSubstring = str.substring(mb.u.O(str, '#', 0, false, 6) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        }
        e2.f6412h = strSubstring;
        return e2;
    }

    public final String g() {
        ArrayList arrayList = this.f6419g;
        if (arrayList == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        C0612u.j(arrayList, sb2);
        return sb2.toString();
    }

    public final String h() {
        E e2;
        Intrinsics.checkNotNullParameter("/...", "link");
        try {
            e2 = new E();
            e2.d("/...", this);
        } catch (IllegalArgumentException unused) {
            e2 = null;
        }
        Intrinsics.checkNotNull(e2);
        e2.getClass();
        Intrinsics.checkNotNullParameter("", AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        e2.f6406b = C0612u.d("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        Intrinsics.checkNotNullParameter("", "password");
        e2.f6407c = C0612u.d("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        return e2.a().f6421i;
    }

    public final int hashCode() {
        return this.f6421i.hashCode();
    }

    public final URI i() {
        String strReplaceAll;
        E eF = f();
        String input = eF.f6408d;
        if (input != null) {
            Pattern patternM = com.mbridge.msdk.video.bt.component.e.m("[\"<>^`{|}]", "pattern", "[\"<>^`{|}]", "compile(...)", "nativePattern");
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter("", "replacement");
            strReplaceAll = patternM.matcher(input).replaceAll("");
            Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        } else {
            strReplaceAll = null;
        }
        eF.f6408d = strReplaceAll;
        ArrayList arrayList = eF.f6410f;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.set(i7, C0612u.d((String) arrayList.get(i7), 0, 0, "[]", true, true, false, false, null, VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL));
        }
        ArrayList arrayList2 = eF.f6411g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                String str = (String) arrayList2.get(i9);
                arrayList2.set(i9, str != null ? C0612u.d(str, 0, 0, "\\^`{|}", true, true, true, false, null, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO) : null);
            }
        }
        String str2 = eF.f6412h;
        eF.f6412h = str2 != null ? C0612u.d(str2, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163) : null;
        String input2 = eF.toString();
        try {
            return new URI(input2);
        } catch (URISyntaxException e2) {
            try {
                Intrinsics.checkNotNullParameter("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", "pattern");
                Pattern nativePattern = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
                Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
                Intrinsics.checkNotNullParameter(input2, "input");
                Intrinsics.checkNotNullParameter("", "replacement");
                String strReplaceAll2 = nativePattern.matcher(input2).replaceAll("");
                Intrinsics.checkNotNullExpressionValue(strReplaceAll2, "replaceAll(...)");
                URI uriCreate = URI.create(strReplaceAll2);
                Intrinsics.checkNotNullExpressionValue(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final String toString() {
        return this.f6421i;
    }
}
