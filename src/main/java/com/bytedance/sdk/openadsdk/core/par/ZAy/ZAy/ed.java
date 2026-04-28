package com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static com.bytedance.sdk.openadsdk.core.par.ZAy ZAy(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list, int i7, double d9) throws XmlPullParserException, IOException {
        String name;
        xmlPullParser.require(2, ys.qQ, "InLine");
        com.bytedance.sdk.openadsdk.core.par.ZAy zAy = new com.bytedance.sdk.openadsdk.core.par.ZAy();
        while (true) {
            if (xmlPullParser.next() == 3 && "InLine".equals(xmlPullParser.getName())) {
                zAy.ZAy().cMH(list);
                return zAy;
            }
            if (xmlPullParser.getEventType() == 2) {
                name = xmlPullParser.getName();
                name.getClass();
                switch (name) {
                    case "AdVerifications":
                        zAy.ZAy(pc.ZAy(xmlPullParser));
                        continue;
                        break;
                    case "Creatives":
                        if (!TextUtils.isEmpty(zAy.qQ()) && zAy.JXf() != null) {
                            break;
                        } else {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if ("Creative".equals(xmlPullParser.getName())) {
                                        ZAy(context, xmlPullParser, zAy, i7, d9);
                                    } else {
                                        ys.ZAy(xmlPullParser);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case "Description":
                        zAy.ed(ys.ed(xmlPullParser, name));
                        continue;
                        break;
                    case "Error":
                        list.addAll(ys.ZAy(xmlPullParser, name));
                        continue;
                        break;
                    case "Extensions":
                        while (true) {
                            if (xmlPullParser.getEventType() == 3 && "Extensions".equals(xmlPullParser.getName())) {
                                continue;
                                break;
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    zAy.ZAy(pc.ZAy(xmlPullParser));
                                }
                            }
                        }
                        break;
                    case "AdTitle":
                        zAy.ZAy(ys.ed(xmlPullParser, name));
                        continue;
                        break;
                    case "Impression":
                        zAy.ZAy().ZAy(ys.ZAy(xmlPullParser, name));
                        continue;
                        break;
                }
                ys.ZAy(xmlPullParser);
            }
        }
    }

    public static void ZAy(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.par.ZAy zAy, int i7, double d9) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(zAy.qQ())) {
                    JXf.ZAy(xmlPullParser, zAy, i7, d9);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && zAy.JXf() == null) {
                    zAy.ZAy(ZAy.ZAy(context, xmlPullParser));
                } else {
                    ys.ZAy(xmlPullParser);
                }
            }
        }
    }
}
