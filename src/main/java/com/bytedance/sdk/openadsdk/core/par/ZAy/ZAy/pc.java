package com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.par.cMH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static Set<cMH> ZAy(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        cMH cmhZAy;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(ys.qQ, "vendor");
                    String strEd = null;
                    String strEd2 = null;
                    String strEd3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() != 3 || !"Verification".equals(xmlPullParser.getName())) {
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.getClass();
                                switch (name) {
                                    case "Tracking":
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(ys.qQ, NotificationCompat.CATEGORY_EVENT))) {
                                            break;
                                        } else {
                                            strEd3 = ys.ed(xmlPullParser, "Tracking");
                                            break;
                                        }
                                        break;
                                    case "JavaScriptResource":
                                        if (!CampaignEx.KEY_OMID.equals(xmlPullParser.getAttributeValue(ys.qQ, "apiFramework"))) {
                                            break;
                                        } else {
                                            strEd = ys.ed(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                        break;
                                    case "VerificationParameters":
                                        strEd2 = ys.ed(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        } else if (!TextUtils.isEmpty(strEd) && (cmhZAy = cMH.ZAy(strEd, attributeValue, strEd2, strEd3)) != null) {
                            hashSet.add(cmhZAy);
                        }
                    }
                } else {
                    ys.ZAy(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
