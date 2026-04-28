package o1;

import android.text.SpannableStringBuilder;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import z0.C4736a;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f35328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f35329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f35330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f35331i;
    public final e j;
    public final HashMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f35332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f35333m;

    public e(String str, String str2, long j, long j9, g gVar, String[] strArr, String str3, String str4, e eVar) {
        this.f35323a = str;
        this.f35324b = str2;
        this.f35331i = str4;
        this.f35328f = gVar;
        this.f35329g = strArr;
        this.f35325c = str2 != null;
        this.f35326d = j;
        this.f35327e = j9;
        str3.getClass();
        this.f35330h = str3;
        this.j = eVar;
        this.k = new HashMap();
        this.f35332l = new HashMap();
    }

    public static e a(String str) {
        return new e(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C4736a c4736a = new C4736a();
            c4736a.f39847a = new SpannableStringBuilder();
            treeMap.put(str, c4736a);
        }
        CharSequence charSequence = ((C4736a) treeMap.get(str)).f39847a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final e b(int i7) {
        ArrayList arrayList = this.f35333m;
        if (arrayList != null) {
            return (e) arrayList.get(i7);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f35333m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z3) {
        String str = this.f35323a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = TtmlNode.TAG_DIV.equals(str);
        if (z3 || zEquals || (zEquals2 && this.f35331i != null)) {
            long j = this.f35326d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j9 = this.f35327e;
            if (j9 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j9));
            }
        }
        if (this.f35333m == null) {
            return;
        }
        for (int i7 = 0; i7 < this.f35333m.size(); i7++) {
            ((e) this.f35333m.get(i7)).d(treeSet, z3 || zEquals);
        }
    }

    public final boolean f(long j) {
        long j9 = this.f35326d;
        long j10 = this.f35327e;
        return (j9 == -9223372036854775807L && j10 == -9223372036854775807L) || (j9 <= j && j10 == -9223372036854775807L) || ((j9 == -9223372036854775807L && j < j10) || (j9 <= j && j < j10));
    }

    public final void g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f35330h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j) && TtmlNode.TAG_DIV.equals(this.f35323a) && (str2 = this.f35331i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i7 = 0; i7 < c(); i7++) {
            b(i7).g(j, str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(long r18, java.util.Map r20, java.util.HashMap r21, java.lang.String r22, java.util.TreeMap r23) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.e.h(long, java.util.Map, java.util.HashMap, java.lang.String, java.util.TreeMap):void");
    }

    public final void i(long j, boolean z3, String str, TreeMap treeMap) {
        HashMap map = this.k;
        map.clear();
        HashMap map2 = this.f35332l;
        map2.clear();
        String str2 = this.f35323a;
        if (TtmlNode.TAG_METADATA.equals(str2)) {
            return;
        }
        String str3 = this.f35330h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f35325c && z3) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.f35324b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z3) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((C4736a) entry.getValue()).f39847a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i7 = 0; i7 < c(); i7++) {
                b(i7).i(j, z3 || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((C4736a) entry2.getValue()).f39847a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
