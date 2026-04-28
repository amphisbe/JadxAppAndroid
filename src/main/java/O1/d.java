package o1;

import A0.A;
import M.C0591y;
import android.util.Log;
import androidx.work.r;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import i1.AbstractC3665a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m.AbstractC3879d;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC3665a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f35313n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f35314o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f35315p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f35316q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f35317r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f35318s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Pattern f35319t = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f35320u = new c(30.0f, 1, 1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final r f35321v = new r(15);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final XmlPullParserFactory f35322m;

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f35322m = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    public static g e(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    public static boolean f(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals(TtmlNode.TAG_BODY) || str.equals(TtmlNode.TAG_DIV) || str.equals("p") || str.equals(TtmlNode.TAG_SPAN) || str.equals("br") || str.equals(TtmlNode.TAG_STYLE) || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals(TtmlNode.TAG_REGION) || str.equals(TtmlNode.TAG_METADATA) || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static r g(XmlPullParser xmlPullParser, r rVar) throws i1.d {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return rVar;
        }
        Matcher matcher = f35319t.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return rVar;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i7 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i9 = Integer.parseInt(strGroup2);
            if (i7 != 0 && i9 != 0) {
                return new r(i9);
            }
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Invalid cell resolution ");
            sb2.append(i7);
            sb2.append(" ");
            sb2.append(i9);
            throw new i1.d(sb2.toString());
        } catch (NumberFormatException unused) {
            Log.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return rVar;
        }
    }

    public static void h(String str, g gVar) throws i1.d {
        Matcher matcher;
        String strGroup;
        int i7 = A.f7a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = f35315p;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                int length2 = strArrSplit.length;
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Invalid number of entries for fontSize: ");
                sb2.append(length2);
                sb2.append(".");
                throw new i1.d(sb2.toString());
            }
            matcher = pattern.matcher(strArrSplit[1]);
            Log.w("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new i1.d(AbstractC3879d.l(str.length() + 36, "Invalid expression for fontSize: '", str, "'."));
        }
        strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                gVar.j = 3;
                break;
            case "em":
                gVar.j = 2;
                break;
            case "px":
                gVar.j = 1;
                break;
            default:
                throw new i1.d(AbstractC3879d.l(strGroup.length() + 30, "Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        gVar.k = Float.parseFloat(strGroup2);
    }

    public static c i(XmlPullParser xmlPullParser) throws i1.d {
        float f5;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i7 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i9 = A.f7a;
            if (attributeValue2.split(" ", -1).length != 2) {
                throw new i1.d("frameRateMultiplier doesn't have 2 parts");
            }
            f5 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f5 = 1.0f;
        }
        c cVar = f35320u;
        int i10 = cVar.f35311b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i10 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new c(i7 * f5, i10, attributeValue4 != null ? Integer.parseInt(attributeValue4) : cVar.f35312c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c6 A[LOOP:0: B:3:0x000a->B:137:0x02c6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void j(org.xmlpull.v1.XmlPullParser r20, java.util.HashMap r21, androidx.work.r r22, M.C0591y r23, java.util.HashMap r24, java.util.HashMap r25) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 738
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.d.j(org.xmlpull.v1.XmlPullParser, java.util.HashMap, androidx.work.r, M.y, java.util.HashMap, java.util.HashMap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static o1.e k(org.xmlpull.v1.XmlPullParser r21, o1.e r22, java.util.HashMap r23, o1.c r24) throws i1.d {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.d.k(org.xmlpull.v1.XmlPullParser, o1.e, java.util.HashMap, o1.c):o1.e");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:67:0x00eb. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0103  */
    /* JADX WARN: Type inference failed for: r11v127, types: [android.text.Layout$Alignment] */
    /* JADX WARN: Type inference failed for: r12v14, types: [android.text.Layout$Alignment] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [android.text.Layout$Alignment] */
    /* JADX WARN: Type inference failed for: r16v10, types: [android.text.Layout$Alignment] */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v2, types: [android.text.Layout$Alignment] */
    /* JADX WARN: Type inference failed for: r16v3, types: [android.text.Layout$Alignment] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8, types: [android.text.Layout$Alignment] */
    /* JADX WARN: Type inference failed for: r16v9, types: [android.text.Layout$Alignment] */
    /* JADX WARN: Type inference failed for: r1v55, types: [o1.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static o1.g l(org.xmlpull.v1.XmlPullParser r19, o1.g r20) {
        /*
            Method dump skipped, instruction units count: 1682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.d.l(org.xmlpull.v1.XmlPullParser, o1.g):o1.g");
    }

    public static long m(String str, c cVar) throws i1.d {
        double d9;
        double d10;
        double d11;
        Matcher matcher = f35313n.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d12 = Long.parseLong(strGroup) * 3600;
            matcher.group(2).getClass();
            double d13 = d12 + (Long.parseLong(r13) * 60);
            matcher.group(3).getClass();
            double d14 = d13 + Long.parseLong(r13);
            String strGroup2 = matcher.group(4);
            return (long) ((d14 + (strGroup2 != null ? Double.parseDouble(strGroup2) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / cVar.f35310a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / ((double) cVar.f35311b)) / ((double) cVar.f35310a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f35314o.matcher(str);
        if (!matcher2.matches()) {
            String strValueOf = String.valueOf(str);
            throw new i1.d(strValueOf.length() != 0 ? "Malformed time expression: ".concat(strValueOf) : new String("Malformed time expression: "));
        }
        String strGroup3 = matcher2.group(1);
        strGroup3.getClass();
        d9 = Double.parseDouble(strGroup3);
        String strGroup4 = matcher2.group(2);
        strGroup4.getClass();
        switch (strGroup4) {
            case "f":
                d10 = cVar.f35310a;
                d9 /= d10;
                return (long) (d9 * 1000000.0d);
            case "h":
                d11 = 3600.0d;
                break;
            case "m":
                d11 = 60.0d;
                break;
            case "t":
                d10 = cVar.f35312c;
                d9 /= d10;
                return (long) (d9 * 1000000.0d);
            case "ms":
                d10 = 1000.0d;
                d9 /= d10;
                return (long) (d9 * 1000000.0d);
            default:
                return (long) (d9 * 1000000.0d);
        }
        d9 *= d11;
        return (long) (d9 * 1000000.0d);
    }

    public static C0591y n(XmlPullParser xmlPullParser) {
        String strN = A0.b.n(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (strN == null) {
            return null;
        }
        Matcher matcher = f35318s.matcher(strN);
        if (!matcher.matches()) {
            Log.w("TtmlDecoder", strN.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(strN) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i7 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new C0591y(i7, Integer.parseInt(strGroup2));
        } catch (NumberFormatException unused) {
            Log.w("TtmlDecoder", strN.length() != 0 ? "Ignoring malformed tts extent: ".concat(strN) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // i1.AbstractC3665a
    public final i1.b a(byte[] bArr, int i7, boolean z3) throws i1.d {
        r rVar;
        c cVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f35322m.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new f("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            C0591y c0591yN = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i7), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            c cVarI = f35320u;
            r rVar2 = f35321v;
            int i9 = 0;
            A5.e eVar = null;
            r rVarG = rVar2;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                e eVar2 = (e) arrayDeque.peek();
                if (i9 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            cVarI = i(xmlPullParserNewPullParser);
                            rVarG = g(xmlPullParserNewPullParser, rVar2);
                            c0591yN = n(xmlPullParserNewPullParser);
                        }
                        r rVar3 = rVarG;
                        C0591y c0591y = c0591yN;
                        c cVar2 = cVarI;
                        if (f(name)) {
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                rVar = rVar3;
                                cVar = cVar2;
                                j(xmlPullParserNewPullParser, map, rVar3, c0591y, map2, map3);
                            } else {
                                rVar = rVar3;
                                cVar = cVar2;
                                try {
                                    e eVarK = k(xmlPullParserNewPullParser, eVar2, map2, cVar);
                                    arrayDeque.push(eVarK);
                                    if (eVar2 != null) {
                                        if (eVar2.f35333m == null) {
                                            eVar2.f35333m = new ArrayList();
                                        }
                                        eVar2.f35333m.add(eVarK);
                                    }
                                } catch (i1.d e2) {
                                    A0.b.s("TtmlDecoder", "Suppressing parser error", e2);
                                    i9++;
                                }
                            }
                            rVarG = rVar;
                            cVarI = cVar;
                        } else {
                            String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                            Log.i("TtmlDecoder", strValueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(strValueOf) : new String("Ignoring unsupported tag: "));
                            i9++;
                            rVarG = rVar3;
                            cVarI = cVar2;
                        }
                        c0591yN = c0591y;
                    } else if (eventType == 4) {
                        eVar2.getClass();
                        e eVarA = e.a(xmlPullParserNewPullParser.getText());
                        if (eVar2.f35333m == null) {
                            eVar2.f35333m = new ArrayList();
                        }
                        eVar2.f35333m.add(eVarA);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            e eVar3 = (e) arrayDeque.peek();
                            eVar3.getClass();
                            eVar = new A5.e(eVar3, map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i9++;
                } else if (eventType == 3) {
                    i9--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (eVar != null) {
                return eVar;
            }
            throw new i1.d("No TTML subtitles found");
        } catch (IOException e10) {
            throw new IllegalStateException("Unexpected error when reading input.", e10);
        } catch (XmlPullParserException e11) {
            throw new i1.d("Unable to decode source", e11);
        }
    }
}
