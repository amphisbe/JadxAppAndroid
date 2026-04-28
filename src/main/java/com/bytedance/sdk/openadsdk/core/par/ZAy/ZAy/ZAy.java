package com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.par.JXf.ZAy;
import com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ys;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static com.bytedance.sdk.openadsdk.core.par.JXf ZAy(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        int i7;
        int i9;
        int i10;
        XmlPullParser xmlPullParser2;
        Context context2;
        int i11;
        String str2;
        Context context3;
        String str3;
        ys.ZAy zAy;
        String str4;
        String str5;
        byte b8;
        int i12;
        int i13;
        Context context4 = context;
        XmlPullParser xmlPullParser3 = xmlPullParser;
        String str6 = "HTMLResource";
        String str7 = "IFrameResource";
        int i14 = 2;
        int i15 = 3;
        if (context4 == null) {
            ys.ZAy(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i16 = displayMetrics.widthPixels;
        int i17 = displayMetrics.heightPixels;
        float f5 = displayMetrics.density;
        int i18 = (int) (i16 / f5);
        int i19 = (int) (i17 / f5);
        float f10 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.par.JXf jXf = null;
        while (true) {
            if (xmlPullParser.getEventType() == i15 && xmlPullParser.getName().equals("CompanionAds")) {
                return jXf;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i14) {
                String str8 = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    String str9 = ys.qQ;
                    int iEd = ys.ed(xmlPullParser3.getAttributeValue(str9, "width"));
                    int iEd2 = ys.ed(xmlPullParser3.getAttributeValue(str9, "height"));
                    if (iEd < 300 || iEd2 < 250) {
                        str = str6;
                        i9 = i19;
                        i10 = i18;
                        i7 = 2;
                        xmlPullParser2 = xmlPullParser3;
                        context2 = context4;
                        i11 = i15;
                        str2 = str7;
                        ys.ZAy(xmlPullParser);
                        i14 = i7;
                        str7 = str2;
                        str6 = str;
                        i18 = i10;
                        i15 = i11;
                        context4 = context2;
                        xmlPullParser3 = xmlPullParser2;
                        i19 = i9;
                    } else {
                        ys.ZAy zAy2 = new ys.ZAy();
                        while (true) {
                            if (xmlPullParser.getEventType() == i15 && xmlPullParser.getName().equals(str8)) {
                                if (TextUtils.isEmpty(zAy2.ZAy) || zAy2.qQ < f10) {
                                    i12 = i19;
                                    i13 = i18;
                                } else {
                                    i12 = i19;
                                    i13 = i18;
                                    com.bytedance.sdk.openadsdk.core.par.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.par.JXf(iEd, iEd2, zAy2.ed, zAy2.JXf, zAy2.ZAy, zAy2.ys, zAy2.HFI, zAy2.f18577pc);
                                    f10 = zAy2.qQ;
                                    jXf = jXf2;
                                }
                                context4 = context;
                                xmlPullParser3 = xmlPullParser;
                                i19 = i12;
                                i18 = i13;
                                i14 = 2;
                                i15 = 3;
                            } else {
                                int i20 = i19;
                                int i21 = i18;
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2) {
                                    String name = xmlPullParser.getName();
                                    name.getClass();
                                    byte b10 = -1;
                                    switch (name.hashCode()) {
                                        case -375340334:
                                            if (name.equals(str7)) {
                                                b8 = 0;
                                                b10 = b8;
                                            }
                                            break;
                                        case -348198615:
                                            if (name.equals("CompanionClickThrough")) {
                                                b8 = 1;
                                                b10 = b8;
                                            }
                                            break;
                                        case 611554000:
                                            if (name.equals("TrackingEvents")) {
                                                b10 = 2;
                                            }
                                            break;
                                        case 676623548:
                                            if (name.equals("StaticResource")) {
                                                b10 = 3;
                                            }
                                            break;
                                        case 1877773523:
                                            if (name.equals("CompanionClickTracking")) {
                                                b8 = 4;
                                                b10 = b8;
                                            }
                                            break;
                                        case 1928285401:
                                            if (name.equals(str6)) {
                                                b8 = 5;
                                                b10 = b8;
                                            }
                                            break;
                                    }
                                    switch (b10) {
                                        case 0:
                                            str5 = str6;
                                            String str10 = str7;
                                            ys.ZAy zAy3 = zAy2;
                                            str4 = str8;
                                            Point pointZAy = com.bytedance.sdk.openadsdk.core.par.JXf.ZAy.ZAy(context, iEd, iEd2, ZAy.ed.HTML_RESOURCE);
                                            int i22 = pointZAy.x;
                                            int i23 = pointZAy.y;
                                            ZAy.ed edVar = ZAy.ed.IFRAME_RESOURCE;
                                            ZAy.EnumC0133ZAy enumC0133ZAy = ZAy.EnumC0133ZAy.NONE;
                                            float fZAy = com.bytedance.sdk.openadsdk.core.par.JXf.ZAy(i21, i20, i22, i23, edVar, enumC0133ZAy);
                                            String strEd = ys.ed(xmlPullParser, str10);
                                            if (!TextUtils.isEmpty(strEd) && fZAy > zAy3.qQ && fZAy > f10) {
                                                zAy3.qQ = fZAy;
                                                zAy3.ZAy(strEd, enumC0133ZAy, edVar);
                                                zAy2 = zAy3;
                                                str7 = str10;
                                                str8 = str4;
                                                str6 = str5;
                                            } else {
                                                ys.ZAy(xmlPullParser, str10, 3);
                                                zAy2 = zAy3;
                                                str7 = str10;
                                                str8 = str4;
                                                str6 = str5;
                                                i19 = i20;
                                                i18 = i21;
                                                i15 = 3;
                                            }
                                            break;
                                        case 1:
                                            str5 = str6;
                                            zAy2.f18577pc = ys.ed(xmlPullParser, "CompanionClickThrough");
                                            str7 = str7;
                                            str6 = str5;
                                            break;
                                        case 2:
                                            context3 = context;
                                            str5 = str6;
                                            str3 = str7;
                                            zAy = zAy2;
                                            str4 = str8;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    zAy2 = zAy;
                                                    str7 = str3;
                                                    str8 = str4;
                                                    str6 = str5;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    zAy.ed(ys.ed(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case 3:
                                            context3 = context;
                                            str3 = str7;
                                            zAy = zAy2;
                                            str4 = str8;
                                            ZAy.EnumC0133ZAy enumC0133ZAy2 = ZAy.EnumC0133ZAy.NONE;
                                            String lowerCase = xmlPullParser.getAttributeValue(ys.qQ, "creativeType").toLowerCase();
                                            Set<String> set = com.bytedance.sdk.openadsdk.core.par.JXf.ZAy.ZAy;
                                            ZAy.EnumC0133ZAy enumC0133ZAy3 = set.contains(lowerCase) ? ZAy.EnumC0133ZAy.IMAGE : ZAy.EnumC0133ZAy.JAVASCRIPT;
                                            ZAy.ed edVar2 = ZAy.ed.STATIC_RESOURCE;
                                            Point pointZAy2 = com.bytedance.sdk.openadsdk.core.par.JXf.ZAy.ZAy(context3, iEd, iEd2, edVar2);
                                            str5 = str6;
                                            float fZAy2 = com.bytedance.sdk.openadsdk.core.par.JXf.ZAy(i21, i20, pointZAy2.x, pointZAy2.y, edVar2, enumC0133ZAy3);
                                            String strEd2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.par.JXf.ZAy.ed.contains(lowerCase)) ? ys.ed(xmlPullParser, "StaticResource") : null;
                                            if (fZAy2 >= zAy.qQ && fZAy2 > f10 && !TextUtils.isEmpty(strEd2)) {
                                                zAy.qQ = fZAy2;
                                                zAy.ZAy(strEd2, enumC0133ZAy3, edVar2);
                                                zAy2 = zAy;
                                                str7 = str3;
                                                str8 = str4;
                                                str6 = str5;
                                            } else {
                                                ys.ZAy(xmlPullParser, "StaticResource", 3);
                                                i15 = 3;
                                                zAy2 = zAy;
                                                str7 = str3;
                                                str8 = str4;
                                                str6 = str5;
                                                i19 = i20;
                                                i18 = i21;
                                            }
                                            break;
                                        case 4:
                                            zAy2.ZAy(ys.ed(xmlPullParser, "CompanionClickTracking"));
                                            str7 = str7;
                                            break;
                                        case 5:
                                            ZAy.ed edVar3 = ZAy.ed.HTML_RESOURCE;
                                            Point pointZAy3 = com.bytedance.sdk.openadsdk.core.par.JXf.ZAy.ZAy(context, iEd, iEd2, edVar3);
                                            int i24 = pointZAy3.x;
                                            int i25 = pointZAy3.y;
                                            ZAy.EnumC0133ZAy enumC0133ZAy4 = ZAy.EnumC0133ZAy.NONE;
                                            String str11 = str7;
                                            ys.ZAy zAy4 = zAy2;
                                            String str12 = str8;
                                            float fZAy3 = com.bytedance.sdk.openadsdk.core.par.JXf.ZAy(i21, i20, i24, i25, edVar3, enumC0133ZAy4);
                                            String strEd3 = ys.ed(xmlPullParser, str6);
                                            if (!TextUtils.isEmpty(strEd3) && fZAy3 > zAy4.qQ && fZAy3 > f10) {
                                                zAy4.qQ = fZAy3;
                                                zAy4.ZAy(strEd3, enumC0133ZAy4, edVar3);
                                                zAy2 = zAy4;
                                                str7 = str11;
                                                str8 = str12;
                                            } else {
                                                ys.ZAy(xmlPullParser, str6, 3);
                                                i15 = 3;
                                                zAy2 = zAy4;
                                                str7 = str11;
                                                str8 = str12;
                                                i19 = i20;
                                                i18 = i21;
                                            }
                                            break;
                                        default:
                                            ys.ZAy(xmlPullParser);
                                            context3 = context;
                                            str5 = str6;
                                            str3 = str7;
                                            zAy = zAy2;
                                            str4 = str8;
                                            zAy2 = zAy;
                                            str7 = str3;
                                            str8 = str4;
                                            str6 = str5;
                                            break;
                                    }
                                }
                                i19 = i20;
                                i18 = i21;
                                i15 = 3;
                            }
                        }
                    }
                }
            }
            str = str6;
            i7 = i14;
            i9 = i19;
            i10 = i18;
            xmlPullParser2 = xmlPullParser3;
            context2 = context4;
            i11 = i15;
            str2 = str7;
            i14 = i7;
            str7 = str2;
            str6 = str;
            i18 = i10;
            i15 = i11;
            context4 = context2;
            xmlPullParser3 = xmlPullParser2;
            i19 = i9;
        }
    }
}
