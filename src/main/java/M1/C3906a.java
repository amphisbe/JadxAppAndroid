package m1;

import A0.A;
import A0.u;
import Za.J;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import i1.AbstractC3665a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import w1.AbstractC4549a;
import z0.C4737b;

/* JADX INFO: renamed from: m1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3906a extends AbstractC3665a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f34449r = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f34450m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C3907b f34451n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinkedHashMap f34452o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f34453p = -3.4028235E38f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f34454q = -3.4028235E38f;

    public C3906a(List list) {
        if (list == null || list.isEmpty()) {
            this.f34450m = false;
            this.f34451n = null;
            return;
        }
        this.f34450m = true;
        byte[] bArr = (byte[]) list.get(0);
        int i7 = A.f7a;
        String str = new String(bArr, g6.d.f32332c);
        A0.b.e(str.startsWith("Format:"));
        C3907b c3907bA = C3907b.a(str);
        c3907bA.getClass();
        this.f34451n = c3907bA;
        f(new u((byte[]) list.get(1)));
    }

    public static int e(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i7;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i7 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i7 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i7, Long.valueOf(j));
        arrayList2.add(i7, i7 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i7 - 1)));
        return i7;
    }

    public static long g(String str) {
        Matcher matcher = f34449r.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        int i7 = A.f7a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    @Override // i1.AbstractC3665a
    public final i1.b a(byte[] bArr, int i7, boolean z3) {
        u uVar;
        C3907b c3907b;
        long j;
        float f5;
        int i9;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i10;
        int i11;
        int i12;
        float f10;
        float f11;
        float f12;
        float f13;
        int i13;
        float f14;
        int i14;
        int i15;
        int iA;
        int i16;
        C3906a c3906a = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        u uVar2 = new u(bArr, i7);
        boolean z7 = c3906a.f34450m;
        if (!z7) {
            c3906a.f(uVar2);
        }
        C3907b c3907bA = z7 ? c3906a.f34451n : null;
        while (true) {
            String strE = uVar2.e();
            if (strE == null) {
                return new J(9, (Object) arrayList, (Object) arrayList2, false);
            }
            if (strE.startsWith("Format:")) {
                c3907bA = C3907b.a(strE);
            } else if (strE.startsWith("Dialogue:")) {
                if (c3907bA == null) {
                    Log.w("SsaDecoder", strE.length() != 0 ? "Skipping dialogue line before complete format: ".concat(strE) : new String("Skipping dialogue line before complete format: "));
                } else {
                    A0.b.e(strE.startsWith("Dialogue:"));
                    String strSubstring = strE.substring(9);
                    int i17 = c3907bA.f34459e;
                    String[] strArrSplit = strSubstring.split(",", i17);
                    if (strArrSplit.length != i17) {
                        Log.w("SsaDecoder", strE.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(strE) : new String("Skipping dialogue line with fewer columns than format: "));
                    } else {
                        long jG = g(strArrSplit[c3907bA.f34455a]);
                        if (jG == -9223372036854775807L) {
                            Log.w("SsaDecoder", strE.length() != 0 ? "Skipping invalid timing: ".concat(strE) : new String("Skipping invalid timing: "));
                        } else {
                            long jG2 = g(strArrSplit[c3907bA.f34456b]);
                            if (jG2 == -9223372036854775807L) {
                                Log.w("SsaDecoder", strE.length() != 0 ? "Skipping invalid timing: ".concat(strE) : new String("Skipping invalid timing: "));
                            } else {
                                LinkedHashMap linkedHashMap = c3906a.f34452o;
                                e eVar = (linkedHashMap == null || (i16 = c3907bA.f34457c) == -1) ? null : (e) linkedHashMap.get(strArrSplit[i16].trim());
                                String str = strArrSplit[c3907bA.f34458d];
                                Matcher matcher = d.f34469a.matcher(str);
                                int i18 = -1;
                                PointF pointF = null;
                                while (matcher.find()) {
                                    u uVar3 = uVar2;
                                    String strGroup = matcher.group(1);
                                    strGroup.getClass();
                                    try {
                                        PointF pointFA = d.a(strGroup);
                                        if (pointFA != null) {
                                            pointF = pointFA;
                                        }
                                    } catch (RuntimeException unused) {
                                    }
                                    try {
                                        Matcher matcher2 = d.f34472d.matcher(strGroup);
                                        if (matcher2.find()) {
                                            String strGroup2 = matcher2.group(1);
                                            strGroup2.getClass();
                                            iA = e.a(strGroup2);
                                        } else {
                                            iA = -1;
                                        }
                                        if (iA != -1) {
                                            i18 = iA;
                                        }
                                    } catch (RuntimeException unused2) {
                                    }
                                    uVar2 = uVar3;
                                }
                                uVar = uVar2;
                                String strReplace = d.f34469a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                float f15 = c3906a.f34453p;
                                float f16 = c3906a.f34454q;
                                SpannableString spannableString = new SpannableString(strReplace);
                                if (eVar != null) {
                                    Integer num = eVar.f34475c;
                                    if (num != null) {
                                        c3907b = c3907bA;
                                        j = jG2;
                                        spannableString.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                    } else {
                                        c3907b = c3907bA;
                                        j = jG2;
                                    }
                                    float f17 = eVar.f34476d;
                                    if (f17 == -3.4028235E38f || f16 == -3.4028235E38f) {
                                        f13 = -3.4028235E38f;
                                        i13 = Integer.MIN_VALUE;
                                    } else {
                                        f13 = f17 / f16;
                                        i13 = 1;
                                    }
                                    boolean z10 = eVar.f34478f;
                                    boolean z11 = eVar.f34477e;
                                    if (z11 && z10) {
                                        f14 = f13;
                                        i14 = 33;
                                        i15 = 0;
                                        spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                    } else {
                                        f14 = f13;
                                        i14 = 33;
                                        i15 = 0;
                                        if (z11) {
                                            spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                        } else if (z10) {
                                            spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                        }
                                    }
                                    if (eVar.f34479g) {
                                        spannableString.setSpan(new UnderlineSpan(), i15, spannableString.length(), i14);
                                    }
                                    if (eVar.f34480h) {
                                        spannableString.setSpan(new StrikethroughSpan(), i15, spannableString.length(), i14);
                                    }
                                    i9 = i13;
                                    f5 = f14;
                                } else {
                                    c3907b = c3907bA;
                                    j = jG2;
                                    f5 = -3.4028235E38f;
                                    i9 = Integer.MIN_VALUE;
                                }
                                int i19 = -1;
                                if (i18 != -1) {
                                    i19 = i18;
                                } else if (eVar != null) {
                                    i19 = eVar.f34474b;
                                }
                                switch (i19) {
                                    case 0:
                                    default:
                                        AbstractC4549a.m(30, i19, "Unknown alignment: ", "SsaDecoder");
                                    case -1:
                                        alignment2 = null;
                                        break;
                                    case 1:
                                    case 4:
                                    case 7:
                                        alignment = Layout.Alignment.ALIGN_NORMAL;
                                        alignment2 = alignment;
                                        break;
                                    case 2:
                                    case 5:
                                    case 8:
                                        alignment = Layout.Alignment.ALIGN_CENTER;
                                        alignment2 = alignment;
                                        break;
                                    case 3:
                                    case 6:
                                    case 9:
                                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                        alignment2 = alignment;
                                        break;
                                }
                                int i20 = Integer.MIN_VALUE;
                                switch (i19) {
                                    case 0:
                                    default:
                                        AbstractC4549a.m(30, i19, "Unknown alignment: ", "SsaDecoder");
                                    case -1:
                                        i10 = Integer.MIN_VALUE;
                                        break;
                                    case 1:
                                    case 4:
                                    case 7:
                                        i10 = 0;
                                        break;
                                    case 2:
                                    case 5:
                                    case 8:
                                        i10 = 1;
                                        break;
                                    case 3:
                                    case 6:
                                    case 9:
                                        i10 = 2;
                                        break;
                                }
                                switch (i19) {
                                    case -1:
                                        break;
                                    case 0:
                                    default:
                                        AbstractC4549a.m(30, i19, "Unknown alignment: ", "SsaDecoder");
                                        break;
                                    case 1:
                                    case 2:
                                    case 3:
                                        i20 = 2;
                                        break;
                                    case 4:
                                    case 5:
                                    case 6:
                                        i20 = 1;
                                        break;
                                    case 7:
                                    case 8:
                                    case 9:
                                        i20 = 0;
                                        break;
                                }
                                float f18 = -3.4028235E38f;
                                if (pointF == null || f16 == -3.4028235E38f || f15 == -3.4028235E38f) {
                                    if (i10 != 0) {
                                        i11 = 1;
                                        if (i10 != 1) {
                                            i12 = 2;
                                            f10 = i10 != 2 ? -3.4028235E38f : 0.95f;
                                        } else {
                                            i12 = 2;
                                            f10 = 0.5f;
                                        }
                                    } else {
                                        i11 = 1;
                                        i12 = 2;
                                        f10 = 0.05f;
                                    }
                                    if (i20 == 0) {
                                        f18 = 0.05f;
                                    } else if (i20 == i11) {
                                        f18 = 0.5f;
                                    } else if (i20 == i12) {
                                        f18 = 0.95f;
                                    }
                                    f11 = f18;
                                    f12 = f10;
                                } else {
                                    f12 = pointF.x / f15;
                                    f11 = pointF.y / f16;
                                }
                                C4737b c4737b = new C4737b(spannableString, alignment2, null, null, f11, 0, i20, f12, i10, i9, f5, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
                                int iE = e(j, arrayList2, arrayList);
                                for (int iE2 = e(jG, arrayList2, arrayList); iE2 < iE; iE2++) {
                                    ((List) arrayList.get(iE2)).add(c4737b);
                                }
                                c3906a = this;
                                uVar2 = uVar;
                                c3907bA = c3907b;
                            }
                        }
                    }
                }
                uVar = uVar2;
                c3907b = c3907bA;
                c3906a = this;
                uVar2 = uVar;
                c3907bA = c3907b;
            } else {
                uVar = uVar2;
                c3907b = c3907bA;
                c3906a = this;
                uVar2 = uVar;
                c3907bA = c3907b;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:149:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(A0.u r34) {
        /*
            Method dump skipped, instruction units count: 752
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.C3906a.f(A0.u):void");
    }
}
