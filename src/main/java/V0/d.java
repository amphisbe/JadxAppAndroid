package V0;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import h6.AbstractC3622t;
import h6.E;
import h6.I;
import h6.M;
import h6.l0;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import y0.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f7914a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f7915b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f7916c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static M0.b a(String str) throws XmlPullParserException, IOException {
        long j;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!A0.b.p(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw H.a("Couldn't find xmp metadata", null);
        }
        I i7 = M.f32673b;
        l0 l0VarB = l0.f32726e;
        long j9 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (A0.b.p(xmlPullParserNewPullParser, "rdf:Description")) {
                String[] strArr = f7914a;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i10 >= 4) {
                        break loop0;
                    }
                    String strN = A0.b.n(xmlPullParserNewPullParser, strArr[i10]);
                    if (strN == null) {
                        i10++;
                    } else if (Integer.parseInt(strN) == 1) {
                        String[] strArr2 = f7915b;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= 4) {
                                break;
                            }
                            String strN2 = A0.b.n(xmlPullParserNewPullParser, strArr2[i11]);
                            if (strN2 != null) {
                                j = Long.parseLong(strN2);
                                if (j == -1) {
                                    break;
                                }
                            } else {
                                i11++;
                            }
                        }
                        j = -9223372036854775807L;
                        String[] strArr3 = f7916c;
                        while (true) {
                            if (i9 >= 2) {
                                I i12 = M.f32673b;
                                l0VarB = l0.f32726e;
                                break;
                            }
                            String strN3 = A0.b.n(xmlPullParserNewPullParser, strArr3[i9]);
                            if (strN3 != null) {
                                Object[] objArr = {new b("image/jpeg", 0L, 0L), new b(MimeTypes.VIDEO_MP4, Long.parseLong(strN3), 0L)};
                                AbstractC3622t.b(2, objArr);
                                l0VarB = M.l(2, objArr);
                                break;
                            }
                            i9++;
                        }
                        j9 = j;
                    }
                }
                return null;
            }
            if (A0.b.p(xmlPullParserNewPullParser, "Container:Directory")) {
                l0VarB = b(xmlPullParserNewPullParser, "Container", "Item");
            } else if (A0.b.p(xmlPullParserNewPullParser, "GContainer:Directory")) {
                l0VarB = b(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!A0.b.o(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (l0VarB.isEmpty()) {
            return null;
        }
        return new M0.b(j9, l0VarB);
    }

    public static l0 b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        I i7 = M.f32673b;
        AbstractC3622t.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        int i9 = 0;
        boolean z3 = false;
        do {
            xmlPullParser.next();
            if (A0.b.p(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strN = A0.b.n(xmlPullParser, strConcat3);
                String strN2 = A0.b.n(xmlPullParser, strConcat4);
                String strN3 = A0.b.n(xmlPullParser, strConcat5);
                String strN4 = A0.b.n(xmlPullParser, strConcat6);
                if (strN == null || strN2 == null) {
                    return l0.f32726e;
                }
                b bVar = new b(strN, strN3 != null ? Long.parseLong(strN3) : 0L, strN4 != null ? Long.parseLong(strN4) : 0L);
                int i10 = i9 + 1;
                if (objArrCopyOf.length < i10) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, E.d(objArrCopyOf.length, i10));
                } else {
                    if (z3) {
                        objArrCopyOf = (Object[]) objArrCopyOf.clone();
                    }
                    objArrCopyOf[i9] = bVar;
                    i9++;
                }
                z3 = false;
                objArrCopyOf[i9] = bVar;
                i9++;
            }
        } while (!A0.b.o(xmlPullParser, strConcat2));
        return M.l(i9, objArrCopyOf);
    }
}
