package q1;

import A0.u;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m.AbstractC3879d;
import n4.C4019d;
import n6.C4034b;

/* JADX INFO: renamed from: q1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4242h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f36161a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f36162b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f36163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f36164d;

    static {
        HashMap map = new HashMap();
        AbstractC3879d.t(255, 255, "white", 255, map);
        AbstractC3879d.t(0, 255, "lime", 0, map);
        AbstractC3879d.t(0, 255, "cyan", 255, map);
        AbstractC3879d.t(255, 0, "red", 0, map);
        AbstractC3879d.t(255, 255, "yellow", 0, map);
        AbstractC3879d.t(255, 0, "magenta", 255, map);
        AbstractC3879d.t(0, 0, "blue", 255, map);
        AbstractC3879d.t(0, 0, "black", 0, map);
        f36163c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        AbstractC3879d.t(255, 255, "bg_white", 255, map2);
        AbstractC3879d.t(0, 255, "bg_lime", 0, map2);
        AbstractC3879d.t(0, 255, "bg_cyan", 255, map2);
        AbstractC3879d.t(255, 0, "bg_red", 0, map2);
        AbstractC3879d.t(255, 255, "bg_yellow", 0, map2);
        AbstractC3879d.t(255, 0, "bg_magenta", 255, map2);
        AbstractC3879d.t(0, 0, "bg_blue", 255, map2);
        AbstractC3879d.t(0, 0, "bg_black", 0, map2);
        f36164d = Collections.unmodifiableMap(map2);
    }

    public static void a(String str, C4239e c4239e, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i7;
        int length;
        i7 = c4239e.f36147b;
        length = spannableStringBuilder.length();
        String str2 = c4239e.f36146a;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                com.mbridge.msdk.video.bt.component.e.n(1, i7, length, 33, spannableStringBuilder);
                break;
            case "c":
                for (String str3 : c4239e.f36149d) {
                    Map map = f36163c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i7, length, 33);
                    } else {
                        Map map2 = f36164d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i7, length, 33);
                        }
                    }
                }
                break;
            case "i":
                com.mbridge.msdk.video.bt.component.e.n(2, i7, length, 33, spannableStringBuilder);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i7, length, 33);
                break;
            case "ruby":
                c(list2, str, c4239e);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, C4238d.f36143c);
                int i9 = c4239e.f36147b;
                int length2 = 0;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if ("rt".equals(((C4238d) arrayList.get(i10)).f36144a.f36146a)) {
                        C4238d c4238d = (C4238d) arrayList.get(i10);
                        c(list2, str, c4238d.f36144a);
                        int i11 = c4238d.f36144a.f36147b - length2;
                        int i12 = c4238d.f36145b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i11, i12);
                        spannableStringBuilder.delete(i11, i12);
                        charSequenceSubSequence.toString();
                        spannableStringBuilder.setSpan(new C4034b(), i9, i11, 33);
                        length2 += charSequenceSubSequence.length();
                        i9 = i11;
                    }
                }
                break;
            default:
                return;
        }
        ArrayList arrayListB = b(list2, str, c4239e);
        for (int i13 = 0; i13 < arrayListB.size(); i13++) {
            C4236b c4236b = ((C4240f) arrayListB.get(i13)).f36151b;
            int i14 = c4236b.f36134l;
            if (((i14 == -1 && c4236b.f36135m == -1) ? -1 : (i14 == 1 ? (char) 1 : (char) 0) | (c4236b.f36135m == 1 ? (char) 2 : (char) 0)) != -1) {
                int i15 = c4236b.f36134l;
                P4.f.e(spannableStringBuilder, new StyleSpan((i15 == -1 && c4236b.f36135m == -1) ? -1 : (i15 == 1 ? 1 : 0) | (c4236b.f36135m == 1 ? 2 : 0)), i7, length);
            }
            if (c4236b.j == 1) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i7, length, 33);
            }
            if (c4236b.k == 1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i7, length, 33);
            }
            if (c4236b.f36131g) {
                if (!c4236b.f36131g) {
                    throw new IllegalStateException("Font color not defined");
                }
                P4.f.e(spannableStringBuilder, new ForegroundColorSpan(c4236b.f36130f), i7, length);
            }
            if (c4236b.f36133i) {
                if (!c4236b.f36133i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                P4.f.e(spannableStringBuilder, new BackgroundColorSpan(c4236b.f36132h), i7, length);
            }
            if (c4236b.f36129e != null) {
                P4.f.e(spannableStringBuilder, new TypefaceSpan(c4236b.f36129e), i7, length);
            }
            int i16 = c4236b.f36136n;
            if (i16 == 1) {
                P4.f.e(spannableStringBuilder, new AbsoluteSizeSpan((int) c4236b.f36137o, true), i7, length);
            } else if (i16 == 2) {
                P4.f.e(spannableStringBuilder, new RelativeSizeSpan(c4236b.f36137o), i7, length);
            } else if (i16 == 3) {
                P4.f.e(spannableStringBuilder, new RelativeSizeSpan(c4236b.f36137o / 100.0f), i7, length);
            }
            if (c4236b.f36139q) {
                spannableStringBuilder.setSpan(new C4019d(), i7, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList b(java.util.List r8, java.lang.String r9, q1.C4239e r10) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
        L7:
            int r3 = r8.size()
            if (r2 >= r3) goto L77
            java.lang.Object r3 = r8.get(r2)
            q1.b r3 = (q1.C4236b) r3
            java.lang.String r4 = r10.f36146a
            java.lang.String r5 = r3.f36125a
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3a
            java.lang.String r5 = r3.f36126b
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3a
            java.util.Set r5 = r3.f36127c
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3a
            java.lang.String r5 = r3.f36128d
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3a
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            goto L6a
        L3a:
            java.lang.String r5 = r3.f36125a
            r6 = 1073741824(0x40000000, float:2.0)
            int r5 = q1.C4236b.a(r1, r5, r9, r6)
            java.lang.String r6 = r3.f36126b
            r7 = 2
            int r4 = q1.C4236b.a(r5, r6, r4, r7)
            java.lang.String r5 = r3.f36128d
            java.lang.String r6 = r10.f36148c
            r7 = 4
            int r4 = q1.C4236b.a(r4, r5, r6, r7)
            r5 = -1
            if (r4 == r5) goto L69
            java.util.Set r5 = r3.f36127c
            java.util.Set r6 = r10.f36149d
            boolean r5 = r6.containsAll(r5)
            if (r5 != 0) goto L60
            goto L69
        L60:
            java.util.Set r5 = r3.f36127c
            int r5 = r5.size()
            int r5 = r5 * r7
            int r4 = r4 + r5
            goto L6a
        L69:
            r4 = r1
        L6a:
            if (r4 <= 0) goto L74
            q1.f r5 = new q1.f
            r5.<init>(r4, r3)
            r0.add(r5)
        L74:
            int r2 = r2 + 1
            goto L7
        L77:
            java.util.Collections.sort(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.AbstractC4242h.b(java.util.List, java.lang.String, q1.e):java.util.ArrayList");
    }

    public static void c(List list, String str, C4239e c4239e) {
        ArrayList arrayListB = b(list, str, c4239e);
        for (int i7 = 0; i7 < arrayListB.size() && ((C4240f) arrayListB.get(i7)).f36151b.f36138p == -1; i7++) {
        }
    }

    public static C4237c d(String str, Matcher matcher, u uVar, ArrayList arrayList) {
        C4241g c4241g = new C4241g();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            c4241g.f36152a = j.b(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            c4241g.f36153b = j.b(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, c4241g);
            StringBuilder sb2 = new StringBuilder();
            String strE = uVar.e();
            while (!TextUtils.isEmpty(strE)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strE.trim());
                strE = uVar.e();
            }
            c4241g.f36154c = f(str, sb2.toString(), arrayList);
            return new C4237c(c4241g.a().a(), c4241g.f36152a, c4241g.f36153b);
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(matcher.group());
            Log.w("WebvttCueParser", strValueOf.length() != 0 ? "Skipping cue with bad header: ".concat(strValueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, C4241g c4241g) {
        int i7;
        String strSubstring;
        int i9;
        int i10;
        Matcher matcher = f36162b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, c4241g);
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2) {
                        case "center":
                        case "middle":
                            i7 = 2;
                            break;
                        case "end":
                            i7 = 3;
                            break;
                        case "left":
                            i7 = 4;
                            break;
                        case "right":
                            i7 = 5;
                            break;
                        case "start":
                            i7 = 1;
                            break;
                        default:
                            Log.w("WebvttCueParser", strGroup2.length() != 0 ? "Invalid alignment value: ".concat(strGroup2) : new String("Invalid alignment value: "));
                            i7 = 2;
                            break;
                    }
                    c4241g.f36155d = i7;
                } else if ("position".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        strSubstring = strGroup2.substring(iIndexOf + 1);
                        strSubstring.getClass();
                        switch (strSubstring) {
                            case "line-left":
                            case "start":
                                i9 = 0;
                                break;
                            case "center":
                            case "middle":
                                i9 = 1;
                                break;
                            case "line-right":
                            case "end":
                                i9 = 2;
                                break;
                            default:
                                Log.w("WebvttCueParser", strSubstring.length() != 0 ? "Invalid anchor value: ".concat(strSubstring) : new String("Invalid anchor value: "));
                                i9 = Integer.MIN_VALUE;
                                break;
                        }
                        c4241g.f36160i = i9;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    c4241g.f36159h = j.a(strGroup2);
                } else if ("size".equals(strGroup)) {
                    c4241g.j = j.a(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    if (strGroup2.equals("lr")) {
                        i10 = 2;
                    } else if (strGroup2.equals("rl")) {
                        i10 = 1;
                    } else {
                        Log.w("WebvttCueParser", strGroup2.length() != 0 ? "Invalid 'vertical' value: ".concat(strGroup2) : new String("Invalid 'vertical' value: "));
                        i10 = Integer.MIN_VALUE;
                    }
                    c4241g.k = i10;
                } else {
                    StringBuilder sb2 = new StringBuilder(strGroup.length() + 21 + strGroup2.length());
                    sb2.append("Unknown cue setting ");
                    sb2.append(strGroup);
                    sb2.append(":");
                    sb2.append(strGroup2);
                    Log.w("WebvttCueParser", sb2.toString());
                }
            } catch (NumberFormatException unused) {
                String strValueOf = String.valueOf(matcher.group());
                Log.w("WebvttCueParser", strValueOf.length() != 0 ? "Skipping bad cue setting: ".concat(strValueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:70:0x00fb. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.text.SpannedString f(java.lang.String r16, java.lang.String r17, java.util.List r18) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.AbstractC4242h.f(java.lang.String, java.lang.String, java.util.List):android.text.SpannedString");
    }

    public static void g(String str, C4241g c4241g) {
        String strSubstring;
        int i7 = 2;
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            strSubstring = str.substring(iIndexOf + 1);
            strSubstring.getClass();
            switch (strSubstring) {
                case "center":
                case "middle":
                    i7 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i7 = 0;
                    break;
                default:
                    Log.w("WebvttCueParser", strSubstring.length() != 0 ? "Invalid anchor value: ".concat(strSubstring) : new String("Invalid anchor value: "));
                    i7 = Integer.MIN_VALUE;
                    break;
            }
            c4241g.f36158g = i7;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            c4241g.f36156e = j.a(str);
            c4241g.f36157f = 0;
        } else {
            c4241g.f36156e = Integer.parseInt(str);
            c4241g.f36157f = 1;
        }
    }
}
