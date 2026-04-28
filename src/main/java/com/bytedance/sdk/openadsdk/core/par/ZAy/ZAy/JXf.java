package com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> JXf(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return ZAy(xmlPullParser, false);
    }

    public static void ZAy(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.par.ZAy zAy, int i7, double d9) throws XmlPullParserException, IOException {
        boolean z3 = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z3 && TextUtils.isEmpty(zAy.qQ())) {
                        ys.ZAy(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.getClass();
                    switch (name) {
                        case "VideoClicks":
                            ZAy(xmlPullParser, zAy);
                            break;
                        case "Duration":
                            zAy.ZAy(ed(xmlPullParser));
                            break;
                        case "MediaFiles":
                            ZAy(xmlPullParser, i7, d9, zAy);
                            z3 = true;
                            break;
                        case "Icons":
                            com.bytedance.sdk.openadsdk.core.par.ed edVarZAy = ZAy(xmlPullParser);
                            if (edVarZAy != null && zAy.ed() == null) {
                                zAy.ZAy(edVarZAy);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "TrackingEvents":
                            ZAy(xmlPullParser, zAy.ZAy());
                            break;
                        default:
                            ys.ZAy(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static double ed(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (ys.ed(xmlPullParser, "Duration").split(":").length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(r2[1].trim()) * 60) + (Integer.parseInt(r2[0].trim()) * 3600) + Float.parseFloat(r2[2].trim());
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private static String ZAy(XmlPullParser xmlPullParser, int i7, double d9, com.bytedance.sdk.openadsdk.core.par.ZAy zAy) throws XmlPullParserException, IOException {
        double d10 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i9 = Integer.MIN_VALUE;
        int i10 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = ys.qQ;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int iEd = ys.ed(xmlPullParser.getAttributeValue(str2, "width"));
                int iEd2 = ys.ed(xmlPullParser.getAttributeValue(str2, "height"));
                int iEd3 = ys.ed(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String strEd = ys.ed(xmlPullParser, "MediaFile");
                if (iEd > 0 && iEd2 > 0 && com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy.contains(attributeValue) && !TextUtils.isEmpty(strEd)) {
                    double dZAy = com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy(i7, d9, iEd, iEd2, iEd3, attributeValue);
                    if (dZAy > d10) {
                        str = strEd;
                        d10 = dZAy;
                        i9 = iEd;
                        i10 = iEd2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            zAy.pc(str);
            zAy.ZAy(i9);
            zAy.ed(i10);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff A[PHI: r3 r4 r7 r8 r18
  0x00ff: PHI (r3v13 java.lang.String) = (r3v7 java.lang.String), (r3v8 java.lang.String), (r3v9 java.lang.String), (r3v14 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r4v18 java.lang.String) = (r4v11 java.lang.String), (r4v12 java.lang.String), (r4v13 java.lang.String), (r4v19 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r7v19 java.lang.String) = (r7v11 java.lang.String), (r7v12 java.lang.String), (r7v13 java.lang.String), (r7v20 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r8v19 java.lang.String) = (r8v10 java.lang.String), (r8v12 java.lang.String), (r8v13 java.lang.String), (r8v20 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r18v11 int) = (r18v2 int), (r18v4 int), (r18v5 int), (r18v12 int) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.openadsdk.core.par.ed ZAy(org.xmlpull.v1.XmlPullParser r31) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.JXf.ZAy(org.xmlpull.v1.XmlPullParser):com.bytedance.sdk.openadsdk.core.par.ed");
    }

    public static void ZAy(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.par.pc pcVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(ys.qQ, NotificationCompat.CATEGORY_EVENT);
                    if (TextUtils.isEmpty(attributeValue)) {
                        ys.ZAy(xmlPullParser, "Tracking", 3);
                    } else {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "midpoint":
                                pcVar.ZAy(ys.ed(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case "thirdQuartile":
                                pcVar.ZAy(ys.ed(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case "resume":
                                pcVar.JXf(ZAy(xmlPullParser, true));
                                break;
                            case "unmute":
                                pcVar.QgL(ZAy(xmlPullParser, true));
                                break;
                            case "complete":
                                pcVar.pc(JXf(xmlPullParser));
                                break;
                            case "mute":
                                pcVar.par(ZAy(xmlPullParser, true));
                                break;
                            case "skip":
                                pcVar.HFI(JXf(xmlPullParser));
                                break;
                            case "close":
                                pcVar.ys(JXf(xmlPullParser));
                                break;
                            case "pause":
                                pcVar.ed(ZAy(xmlPullParser, true));
                                break;
                            case "start":
                            case "creativeView":
                                pcVar.ZAy(ys.ed(xmlPullParser, "Tracking"), 0L);
                                break;
                            case "firstQuartile":
                                pcVar.ZAy(ys.ed(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    ys.ZAy(xmlPullParser);
                }
            }
        }
    }

    private static void ZAy(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.par.ZAy zAy) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (!name.equals("ClickThrough")) {
                    if (name.equals("ClickTracking")) {
                        zAy.ZAy().qQ(ys.ZAy(xmlPullParser, "ClickTracking"));
                    } else {
                        ys.ZAy(xmlPullParser);
                    }
                } else {
                    zAy.JXf(ys.ed(xmlPullParser, "ClickThrough"));
                }
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ZAy(XmlPullParser xmlPullParser, boolean z3) throws XmlPullParserException, IOException {
        return ys.ZAy(xmlPullParser, "Tracking", z3);
    }
}
