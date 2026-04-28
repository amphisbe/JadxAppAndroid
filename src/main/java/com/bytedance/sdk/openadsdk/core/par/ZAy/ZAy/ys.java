package com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.JXf.ZAy;
import com.bytedance.sdk.openadsdk.core.par.ZAy.ed;
import com.bytedance.sdk.openadsdk.core.par.cMH;
import com.bytedance.sdk.openadsdk.core.par.ed.JXf;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ys extends com.bytedance.sdk.openadsdk.core.par.ZAy.ed {
    public static final String qQ = null;

    public ys(Context context, int i7, int i9) {
        super(context, i7, i9);
    }

    private void JXf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy((hjQ) null, (List<com.bytedance.sdk.openadsdk.core.par.ed.JXf>) Collections.singletonList(new JXf.ZAy(str).ZAy()), this.ZAy > 0 ? com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.NO_ADS_VAST_RESPONSE : com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.UNDEFINED_ERROR, -1L, (String) null, (String) null), (JXf.ed) null);
    }

    public static int ed(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.par.ZAy.ed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.openadsdk.core.par.ZAy ZAy(java.lang.String r5, java.io.File r6, java.util.List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            r4.ys = r0
            android.content.Context r1 = r4.ed
            r2 = 0
            if (r1 != 0) goto Lc
            r5 = -1
            r4.ys = r5
            return r2
        Lc:
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L18
            if (r6 != 0) goto L18
            r5 = -2
            r4.ys = r5
            return r2
        L18:
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            java.lang.String r3 = "UTF-8"
            if (r1 != 0) goto L2c
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            byte[] r5 = r5.getBytes(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            goto L32
        L2a:
            r5 = move-exception
            goto L5c
        L2c:
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r6 = r5
        L32:
            org.xmlpull.v1.XmlPullParser r5 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            java.lang.String r1 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r5.setFeature(r1, r0)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r5.setInput(r6, r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r5.nextTag()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            com.bytedance.sdk.openadsdk.core.par.ZAy r5 = r4.ZAy(r5, r7)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r4.ZAy(r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r6.close()     // Catch: java.io.IOException -> L4b
        L4b:
            return r5
        L4c:
            r5 = move-exception
            r2 = r6
            goto L5c
        L4f:
            r6 = r2
        L50:
            r5 = -3
            r4.ys = r5     // Catch: java.lang.Throwable -> L4c
            r4.ZAy(r2)     // Catch: java.lang.Throwable -> L4c
            if (r6 == 0) goto L5b
            r6.close()     // Catch: java.io.IOException -> L5b
        L5b:
            return r2
        L5c:
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L61
        L61:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ys.ZAy(java.lang.String, java.io.File, java.util.List):com.bytedance.sdk.openadsdk.core.par.ZAy");
    }

    public static class ZAy {
        ZAy.ed JXf;
        String ZAy;
        ZAy.EnumC0133ZAy ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        String f18577pc;
        final List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ys = new ArrayList();
        final List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> HFI = new ArrayList();
        float qQ = Float.MIN_VALUE;

        public ZAy() {
        }

        public void ZAy(String str, ZAy.EnumC0133ZAy enumC0133ZAy, ZAy.ed edVar) {
            this.ZAy = str;
            this.ed = enumC0133ZAy;
            this.JXf = edVar;
        }

        public void ed(String str) {
            this.HFI.add(new JXf.ZAy(str).ZAy());
        }

        public void ZAy(String str) {
            this.ys.add(new JXf.ZAy(str).ZAy());
        }

        public ZAy(String str, ZAy.EnumC0133ZAy enumC0133ZAy, ZAy.ed edVar) {
            ZAy(str, enumC0133ZAy, edVar);
        }
    }

    public static String ed(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strTrim;
        String str2 = qQ;
        xmlPullParser.require(2, str2, str);
        if (xmlPullParser.next() == 4) {
            strTrim = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            strTrim = "";
        }
        xmlPullParser.require(3, str2, str);
        return strTrim;
    }

    private com.bytedance.sdk.openadsdk.core.par.ZAy ed(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) throws Throwable {
        File file;
        String name;
        File file2 = null;
        if (this.ZAy >= 5) {
            ZAy(xmlPullParser);
            return null;
        }
        com.bytedance.sdk.openadsdk.core.par.pc pcVar = new com.bytedance.sdk.openadsdk.core.par.pc();
        String str = null;
        com.bytedance.sdk.openadsdk.core.par.JXf jXfZAy = null;
        Set<cMH> setZAy = null;
        while (true) {
            if (xmlPullParser.getEventType() == 3 && "Wrapper".equals(xmlPullParser.getName())) {
                com.bytedance.sdk.openadsdk.core.par.ZAy ZAy2 = ZAy(str, file2, list);
                if (ZAy2 != null) {
                    if (ZAy2.JXf() == null) {
                        ZAy2.ZAy(jXfZAy);
                    }
                    ZAy2.ZAy().ZAy(pcVar);
                    if (setZAy != null) {
                        ZAy2.ZAy(setZAy);
                    }
                }
                return ZAy2;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 2) {
                name = xmlPullParser.getName();
                name.getClass();
                switch (name) {
                    case "VASTAdTagURI":
                        String strZAy = ZAy(ed(xmlPullParser, "VASTAdTagURI"), list);
                        if (!TextUtils.isEmpty(strZAy)) {
                            file = null;
                            str = strZAy;
                            break;
                        } else {
                            ZAy(xmlPullParser, "Wrapper", 3);
                            this.ys = -2;
                            return null;
                        }
                        break;
                    case "Error":
                        list.add(new JXf.ZAy(ed(xmlPullParser, "Error")).ZAy());
                        file = null;
                        break;
                    case "Extensions":
                        while (true) {
                            if (xmlPullParser.getEventType() == 3 && "Extensions".equals(xmlPullParser.getName())) {
                                file = null;
                                break;
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    setZAy = pc.ZAy(xmlPullParser);
                                }
                            }
                        }
                        break;
                    case "TrackingEvents":
                        JXf.ZAy(xmlPullParser, pcVar);
                        file = null;
                        break;
                    case "CompanionAds":
                        jXfZAy = com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ZAy.ZAy(this.ed, xmlPullParser);
                        file2 = null;
                        break;
                    case "ClickTracking":
                        pcVar.qQ(ZAy(xmlPullParser, "ClickTracking"));
                        file = null;
                        break;
                    case "Impression":
                        pcVar.ZAy(ZAy(xmlPullParser, name));
                        file = null;
                        break;
                    default:
                        file = null;
                        break;
                }
            } else {
                file = file2;
            }
            file2 = file;
        }
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.par.ZAy zAy) {
        if (this.HFI == null) {
            this.HFI = new ed.ZAy();
        }
        ed.ZAy zAy2 = this.HFI;
        zAy2.ZAy = this.ys;
        zAy2.ed = this.ZAy;
        if (zAy != null) {
            zAy2.JXf = zAy.ZAy().ed.size() <= 0;
        }
    }

    private com.bytedance.sdk.openadsdk.core.par.ZAy ZAy(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) throws Throwable {
        xmlPullParser.require(2, qQ, "VAST");
        boolean z3 = false;
        String strEd = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    strEd = ed(xmlPullParser, name);
                } else if ("Ad".equals(name)) {
                    if (ZAy(xmlPullParser.getAttributeValue(qQ, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                break;
                            }
                            if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.par.ZAy ZAy2 = ed.ZAy(this.ed, xmlPullParser, list, this.JXf, this.f18578pc);
                                    if (ZAy2 != null) {
                                        if (!TextUtils.isEmpty(ZAy2.qQ())) {
                                            return ZAy2;
                                        }
                                        this.ys = -6;
                                        return null;
                                    }
                                } else if ("Wrapper".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.par.ZAy zAyEd = ed(xmlPullParser, list);
                                    if (zAyEd != null) {
                                        return zAyEd;
                                    }
                                } else {
                                    ZAy(xmlPullParser);
                                }
                            }
                        }
                    } else {
                        ZAy(xmlPullParser);
                    }
                    z3 = true;
                } else {
                    ZAy(xmlPullParser);
                }
            }
        }
        if (!z3) {
            this.ys = -4;
            JXf(strEd);
        }
        if (this.ys == 0) {
            this.ys = -5;
        }
        return null;
    }

    public static List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ZAy(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return ZAy(xmlPullParser, str, false);
    }

    public static List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ZAy(XmlPullParser xmlPullParser, String str, boolean z3) throws XmlPullParserException, IOException {
        return ZAy(ed(xmlPullParser, str), z3);
    }

    public static void ZAy(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i7 = 1;
        while (i7 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i7++;
            } else if (next == 3) {
                i7--;
            }
        }
    }

    public static void ZAy(XmlPullParser xmlPullParser, String str, int i7) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i7) {
                return;
            } else {
                xmlPullParser.next();
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ZAy(String str, boolean z3) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new JXf.ZAy(str).ZAy(z3).ZAy());
    }
}
