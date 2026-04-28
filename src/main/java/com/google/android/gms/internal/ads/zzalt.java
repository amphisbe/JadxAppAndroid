package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.bytedance.vodsetting.Module;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class zzalt implements zzakt {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzalr zzh = new zzalr(30.0f, 1, 1);

    public zzalt() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.zzi = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long zzc(java.lang.String r13, com.google.android.gms.internal.ads.zzalr r14) throws com.google.android.gms.internal.ads.zzakp {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalt.zzc(java.lang.String, com.google.android.gms.internal.ads.zzalr):long");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.text.Layout.Alignment zzd(java.lang.String r5) {
        /*
            java.lang.String r5 = com.google.android.gms.internal.ads.zzfuv.zza(r5)
            int r0 = r5.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1364013995: goto L38;
                case 100571: goto L2e;
                case 3317767: goto L24;
                case 108511772: goto L1a;
                case 109757538: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L42
        L10:
            java.lang.String r0 = "start"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = r4
            goto L43
        L1a:
            java.lang.String r0 = "right"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = r3
            goto L43
        L24:
            java.lang.String r0 = "left"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = 0
            goto L43
        L2e:
            java.lang.String r0 = "end"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = r2
            goto L43
        L38:
            java.lang.String r0 = "center"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = r1
            goto L43
        L42:
            r5 = -1
        L43:
            if (r5 == 0) goto L55
            if (r5 == r4) goto L55
            if (r5 == r3) goto L52
            if (r5 == r2) goto L52
            if (r5 == r1) goto L4f
            r5 = 0
            return r5
        L4f:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_CENTER
            return r5
        L52:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r5
        L55:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalt.zzd(java.lang.String):android.text.Layout$Alignment");
    }

    private static zzalw zze(@Nullable zzalw zzalwVar) {
        return zzalwVar == null ? new zzalw() : zzalwVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v9 */
    private static zzalw zzf(XmlPullParser xmlPullParser, zzalw zzalwVar) {
        ?? r7;
        Matcher matcher;
        int attributeCount = xmlPullParser.getAttributeCount();
        boolean z3 = false;
        zzalw zzalwVarZze = zzalwVar;
        int i7 = 0;
        while (i7 < attributeCount) {
            String attributeValue = xmlPullParser.getAttributeValue(i7);
            String attributeName = xmlPullParser.getAttributeName(i7);
            ?? r11 = -1;
             = -1;
             = -1;
             = -1;
             = -1;
            ?? r112 = -1;
             = -1;
             = -1;
            ?? r113 = -1;
             = -1;
             = -1;
             = -1;
             = -1;
             = -1;
             = -1;
            ?? r114 = -1;
             = -1;
             = -1;
            ?? r115 = -1;
            r11 = -1;
            r11 = -1;
            r11 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_FONT_STYLE) ? -1 : 6;
                    break;
                case -1289044182:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_EXTENT) ? -1 : 16;
                    break;
                case -1224696685:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_FONT_FAMILY) ? -1 : 3;
                    break;
                case -1065511464:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN) ? -1 : 7;
                    break;
                case -1008619738:
                    r7 = !attributeName.equals("origin") ? -1 : 15;
                    break;
                case -879295043:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION) ? -1 : 12;
                    break;
                case -734428249:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT) ? -1 : 5;
                    break;
                case 3355:
                    r7 = !attributeName.equals("id") ? -1 : z3;
                    break;
                case 3511770:
                    r7 = !attributeName.equals("ruby") ? -1 : 10;
                    break;
                case 94842723:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_COLOR) ? -1 : 2;
                    break;
                case 109403361:
                    r7 = !attributeName.equals("shear") ? -1 : 14;
                    break;
                case 110138194:
                    r7 = !attributeName.equals("textCombine") ? -1 : 9;
                    break;
                case 365601008:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_FONT_SIZE) ? -1 : 4;
                    break;
                case 921125321:
                    r7 = !attributeName.equals("textEmphasis") ? -1 : 13;
                    break;
                case 1115953443:
                    r7 = !attributeName.equals("rubyPosition") ? -1 : 11;
                    break;
                case 1287124693:
                    r7 = !attributeName.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) ? -1 : 1;
                    break;
                case 1754920356:
                    r7 = !attributeName.equals("multiRowAlign") ? -1 : 8;
                    break;
                default:
                    r7 = -1;
                    break;
            }
            switch (r7) {
                case 0:
                    if (TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzt(attributeValue);
                    }
                    break;
                case 1:
                    zzalwVarZze = zze(zzalwVarZze);
                    try {
                        zzalwVarZze.zzm(zzdl.zzb(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        N.v(attributeValue, "Failed parsing background value: ", "TtmlParser");
                    }
                    break;
                case 2:
                    zzalwVarZze = zze(zzalwVarZze);
                    try {
                        zzalwVarZze.zzp(zzdl.zzb(attributeValue));
                    } catch (IllegalArgumentException unused2) {
                        N.v(attributeValue, "Failed parsing color value: ", "TtmlParser");
                    }
                    break;
                case 3:
                    zzalwVarZze = zze(zzalwVarZze);
                    zzalwVarZze.zzq(attributeValue);
                    break;
                case 4:
                    try {
                        zzalwVarZze = zze(zzalwVarZze);
                        String str = zzex.zza;
                        String[] strArrSplit = attributeValue.split("\\s+", -1);
                        int length = strArrSplit.length;
                        if (length == 1) {
                            matcher = zze.matcher(attributeValue);
                        } else {
                            if (length != 2) {
                                throw new zzakp("Invalid number of entries for fontSize: " + length + ".");
                            }
                            matcher = zze.matcher(strArrSplit[1]);
                            zzea.zzf("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        }
                        if (!matcher.matches()) {
                            throw new zzakp("Invalid expression for fontSize: '" + attributeValue + "'.");
                        }
                        String strGroup = matcher.group(3);
                        if (strGroup == null) {
                            throw null;
                        }
                        int iHashCode = strGroup.hashCode();
                        if (iHashCode != 37) {
                            if (iHashCode != 3240) {
                                if (iHashCode == 3592 && strGroup.equals("px")) {
                                    r11 = 0;
                                }
                            } else if (strGroup.equals("em")) {
                                r11 = 1;
                            }
                        } else if (strGroup.equals("%")) {
                            r11 = 2;
                        }
                        if (r11 == 0) {
                            zzalwVarZze.zzs(1);
                        } else if (r11 == 1) {
                            zzalwVarZze.zzs(2);
                        } else {
                            if (r11 != 2) {
                                throw new zzakp("Invalid unit for fontSize: '" + strGroup + "'.");
                            }
                            zzalwVarZze.zzs(3);
                        }
                        String strGroup2 = matcher.group(1);
                        if (strGroup2 == null) {
                            throw null;
                        }
                        zzalwVarZze.zzr(Float.parseFloat(strGroup2));
                    } catch (zzakp unused3) {
                        N.v(attributeValue, "Failed parsing fontSize value: ", "TtmlParser");
                    }
                    break;
                case 5:
                    zzalwVarZze = zze(zzalwVarZze);
                    zzalwVarZze.zzn(TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    zzalwVarZze = zze(zzalwVarZze);
                    zzalwVarZze.zzu(TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    zzalwVarZze = zze(zzalwVarZze);
                    zzalwVarZze.zzB(zzd(attributeValue));
                    break;
                case 8:
                    zzalwVarZze = zze(zzalwVarZze);
                    zzalwVarZze.zzw(zzd(attributeValue));
                    break;
                case 9:
                    String strZza = zzfuv.zza(attributeValue);
                    int iHashCode2 = strZza.hashCode();
                    if (iHashCode2 != 96673) {
                        if (iHashCode2 == 3387192 && strZza.equals(DevicePublicKeyStringDef.NONE)) {
                            r115 = z3;
                        }
                    } else if (strZza.equals(Module.ALL)) {
                        r115 = 1;
                    }
                    if (r115 == 0) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzC(z3);
                    } else if (r115 == 1) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzC(true);
                    }
                    break;
                case 10:
                    String strZza2 = zzfuv.zza(attributeValue);
                    switch (strZza2.hashCode()) {
                        case -618561360:
                            if (strZza2.equals("baseContainer")) {
                                r114 = 2;
                            }
                            break;
                        case -410956671:
                            if (strZza2.equals("container")) {
                                r114 = z3;
                            }
                            break;
                        case -250518009:
                            if (strZza2.equals("delimiter")) {
                                r114 = 5;
                            }
                            break;
                        case -136074796:
                            if (strZza2.equals("textContainer")) {
                                r114 = 4;
                            }
                            break;
                        case 3016401:
                            if (strZza2.equals("base")) {
                                r114 = 1;
                            }
                            break;
                        case 3556653:
                            if (strZza2.equals(MimeTypes.BASE_TYPE_TEXT)) {
                                r114 = 3;
                            }
                            break;
                    }
                    if (r114 == 0) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzz(1);
                    } else if (r114 == 1 || r114 == 2) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzz(2);
                    } else if (r114 == 3 || r114 == 4) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzz(3);
                    } else if (r114 == 5) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzz(4);
                    }
                    break;
                case 11:
                    String strZza3 = zzfuv.zza(attributeValue);
                    int iHashCode3 = strZza3.hashCode();
                    if (iHashCode3 != -1392885889) {
                        if (iHashCode3 == 92734940 && strZza3.equals("after")) {
                            r113 = 1;
                        }
                    } else if (strZza3.equals("before")) {
                        r113 = z3;
                    }
                    if (r113 == 0) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzy(1);
                    } else if (r113 == 1) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzy(2);
                    }
                    break;
                case 12:
                    String strZza4 = zzfuv.zza(attributeValue);
                    switch (strZza4.hashCode()) {
                        case -1461280213:
                            if (strZza4.equals(TtmlNode.NO_UNDERLINE)) {
                                r112 = 3;
                            }
                            break;
                        case -1026963764:
                            if (strZza4.equals(TtmlNode.UNDERLINE)) {
                                r112 = 2;
                            }
                            break;
                        case 913457136:
                            if (strZza4.equals(TtmlNode.NO_LINETHROUGH)) {
                                r112 = 1;
                            }
                            break;
                        case 1679736913:
                            if (strZza4.equals(TtmlNode.LINETHROUGH)) {
                                r112 = z3;
                            }
                            break;
                    }
                    if (r112 == 0) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzv(true);
                    } else if (r112 == 1) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzv(z3);
                    } else if (r112 == 2) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzE(true);
                    } else if (r112 == 3) {
                        zzalwVarZze = zze(zzalwVarZze);
                        zzalwVarZze.zzE(z3);
                    }
                    break;
                case 13:
                    zzalwVarZze = zze(zzalwVarZze);
                    zzalwVarZze.zzD(zzalp.zza(attributeValue));
                    break;
                case 14:
                    zzalw zzalwVarZze2 = zze(zzalwVarZze);
                    Matcher matcher2 = zza.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher2.matches()) {
                        try {
                            String strGroup3 = matcher2.group(1);
                            if (strGroup3 == null) {
                                throw null;
                            }
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup3)));
                        } catch (NumberFormatException e2) {
                            zzea.zzg("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e2);
                        }
                    } else {
                        N.v(attributeValue, "Invalid value for shear: ", "TtmlParser");
                    }
                    zzalwVarZze2.zzA(fMin);
                    zzalwVarZze = zzalwVarZze2;
                    break;
                case 15:
                    zzalwVarZze = zze(zzalwVarZze);
                    zzalwVarZze.zzx(attributeValue);
                    break;
                case 16:
                    zzalwVarZze = zze(zzalwVarZze);
                    zzalwVarZze.zzo(attributeValue);
                    break;
            }
            i7++;
            z3 = false;
        }
        return zzalwVarZze;
    }

    private static String[] zzg(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        String str2 = zzex.zza;
        return strTrim.split("\\s+", -1);
    }

    @Override // com.google.android.gms.internal.ads.zzakt
    public final void zza(byte[] bArr, int i7, int i9, zzaks zzaksVar, zzdn zzdnVar) {
        zzakn.zza(zzb(bArr, i7, i9), zzaksVar, zzdnVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:263:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0590 A[Catch: IOException -> 0x00a3, XmlPullParserException -> 0x00a7, TRY_LEAVE, TryCatch #21 {IOException -> 0x00a3, XmlPullParserException -> 0x00a7, blocks: (B:3:0x0010, B:5:0x0071, B:7:0x0079, B:10:0x0086, B:13:0x0094, B:15:0x009c, B:22:0x00ae, B:25:0x00ba, B:29:0x00cd, B:31:0x00e9, B:33:0x00f3, B:34:0x00f7, B:36:0x0103, B:38:0x010e, B:72:0x01aa, B:92:0x020b, B:95:0x0219, B:97:0x021f, B:99:0x0227, B:101:0x022f, B:103:0x0237, B:105:0x023f, B:107:0x0247, B:109:0x024d, B:111:0x0255, B:113:0x025d, B:115:0x0263, B:117:0x0269, B:119:0x026f, B:121:0x0277, B:124:0x0280, B:444:0x0826, B:125:0x02b5, B:127:0x02bb, B:129:0x02c4, B:131:0x02d3, B:133:0x02de, B:135:0x02f2, B:137:0x02f8, B:303:0x05ee, B:140:0x030f, B:142:0x0317, B:144:0x031d, B:146:0x0326, B:148:0x032e, B:151:0x033f, B:155:0x0359, B:301:0x05e4, B:160:0x0376, B:162:0x037e, B:164:0x0384, B:166:0x038c, B:168:0x0392, B:171:0x03a9, B:173:0x03af, B:175:0x03bd, B:205:0x0464, B:207:0x046a, B:209:0x0470, B:211:0x0478, B:213:0x047e, B:216:0x0493, B:218:0x0499, B:220:0x04a7, B:249:0x053a, B:251:0x0542, B:271:0x0588, B:273:0x0590, B:299:0x05d7, B:222:0x04b9, B:224:0x04bb, B:225:0x04bc, B:228:0x04ce, B:231:0x04d8, B:234:0x04e5, B:236:0x04eb, B:238:0x04f2, B:240:0x04f8, B:242:0x050c, B:246:0x0514, B:245:0x0513, B:247:0x0520, B:178:0x03d5, B:180:0x03d7, B:181:0x03d8, B:182:0x03e9, B:185:0x03f5, B:189:0x040e, B:191:0x0414, B:193:0x041b, B:195:0x0421, B:197:0x0433, B:201:0x043b, B:200:0x043a, B:203:0x0445, B:308:0x0624, B:311:0x0646, B:345:0x06a2, B:347:0x06aa, B:420:0x07a6, B:353:0x06c1, B:356:0x06cb, B:360:0x06d9, B:363:0x06e5, B:364:0x06ed, B:372:0x0707, B:404:0x0774, B:406:0x0782, B:408:0x0787, B:395:0x075b, B:75:0x01b3, B:77:0x01bf, B:80:0x01ca, B:82:0x01d0, B:84:0x01db, B:86:0x01e8, B:88:0x01ea, B:89:0x01eb, B:42:0x0127, B:45:0x0135, B:48:0x013e, B:50:0x0144, B:52:0x014b, B:54:0x0151, B:60:0x0167, B:62:0x016e, B:71:0x01a1, B:67:0x0193, B:70:0x01a0, B:424:0x07d2, B:426:0x07df, B:429:0x07e3, B:431:0x07ed, B:433:0x07f7, B:437:0x0803, B:435:0x0800, B:440:0x081a, B:443:0x0823, B:448:0x0846), top: B:488:0x0010, inners: #7, #10, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05e4 A[Catch: IOException -> 0x00a3, XmlPullParserException -> 0x00a7, TryCatch #21 {IOException -> 0x00a3, XmlPullParserException -> 0x00a7, blocks: (B:3:0x0010, B:5:0x0071, B:7:0x0079, B:10:0x0086, B:13:0x0094, B:15:0x009c, B:22:0x00ae, B:25:0x00ba, B:29:0x00cd, B:31:0x00e9, B:33:0x00f3, B:34:0x00f7, B:36:0x0103, B:38:0x010e, B:72:0x01aa, B:92:0x020b, B:95:0x0219, B:97:0x021f, B:99:0x0227, B:101:0x022f, B:103:0x0237, B:105:0x023f, B:107:0x0247, B:109:0x024d, B:111:0x0255, B:113:0x025d, B:115:0x0263, B:117:0x0269, B:119:0x026f, B:121:0x0277, B:124:0x0280, B:444:0x0826, B:125:0x02b5, B:127:0x02bb, B:129:0x02c4, B:131:0x02d3, B:133:0x02de, B:135:0x02f2, B:137:0x02f8, B:303:0x05ee, B:140:0x030f, B:142:0x0317, B:144:0x031d, B:146:0x0326, B:148:0x032e, B:151:0x033f, B:155:0x0359, B:301:0x05e4, B:160:0x0376, B:162:0x037e, B:164:0x0384, B:166:0x038c, B:168:0x0392, B:171:0x03a9, B:173:0x03af, B:175:0x03bd, B:205:0x0464, B:207:0x046a, B:209:0x0470, B:211:0x0478, B:213:0x047e, B:216:0x0493, B:218:0x0499, B:220:0x04a7, B:249:0x053a, B:251:0x0542, B:271:0x0588, B:273:0x0590, B:299:0x05d7, B:222:0x04b9, B:224:0x04bb, B:225:0x04bc, B:228:0x04ce, B:231:0x04d8, B:234:0x04e5, B:236:0x04eb, B:238:0x04f2, B:240:0x04f8, B:242:0x050c, B:246:0x0514, B:245:0x0513, B:247:0x0520, B:178:0x03d5, B:180:0x03d7, B:181:0x03d8, B:182:0x03e9, B:185:0x03f5, B:189:0x040e, B:191:0x0414, B:193:0x041b, B:195:0x0421, B:197:0x0433, B:201:0x043b, B:200:0x043a, B:203:0x0445, B:308:0x0624, B:311:0x0646, B:345:0x06a2, B:347:0x06aa, B:420:0x07a6, B:353:0x06c1, B:356:0x06cb, B:360:0x06d9, B:363:0x06e5, B:364:0x06ed, B:372:0x0707, B:404:0x0774, B:406:0x0782, B:408:0x0787, B:395:0x075b, B:75:0x01b3, B:77:0x01bf, B:80:0x01ca, B:82:0x01d0, B:84:0x01db, B:86:0x01e8, B:88:0x01ea, B:89:0x01eb, B:42:0x0127, B:45:0x0135, B:48:0x013e, B:50:0x0144, B:52:0x014b, B:54:0x0151, B:60:0x0167, B:62:0x016e, B:71:0x01a1, B:67:0x0193, B:70:0x01a0, B:424:0x07d2, B:426:0x07df, B:429:0x07e3, B:431:0x07ed, B:433:0x07f7, B:437:0x0803, B:435:0x0800, B:440:0x081a, B:443:0x0823, B:448:0x0846), top: B:488:0x0010, inners: #7, #10, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05fe A[LOOP:1: B:127:0x02bb->B:306:0x05fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0787 A[Catch: IOException -> 0x00a3, XmlPullParserException -> 0x00a7, zzakp -> 0x078b, TRY_LEAVE, TryCatch #18 {zzakp -> 0x078b, blocks: (B:406:0x0782, B:408:0x0787), top: B:485:0x0782 }] */
    /* JADX WARN: Removed duplicated region for block: B:508:0x05f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b3 A[Catch: IOException -> 0x00a3, XmlPullParserException -> 0x00a7, TryCatch #21 {IOException -> 0x00a3, XmlPullParserException -> 0x00a7, blocks: (B:3:0x0010, B:5:0x0071, B:7:0x0079, B:10:0x0086, B:13:0x0094, B:15:0x009c, B:22:0x00ae, B:25:0x00ba, B:29:0x00cd, B:31:0x00e9, B:33:0x00f3, B:34:0x00f7, B:36:0x0103, B:38:0x010e, B:72:0x01aa, B:92:0x020b, B:95:0x0219, B:97:0x021f, B:99:0x0227, B:101:0x022f, B:103:0x0237, B:105:0x023f, B:107:0x0247, B:109:0x024d, B:111:0x0255, B:113:0x025d, B:115:0x0263, B:117:0x0269, B:119:0x026f, B:121:0x0277, B:124:0x0280, B:444:0x0826, B:125:0x02b5, B:127:0x02bb, B:129:0x02c4, B:131:0x02d3, B:133:0x02de, B:135:0x02f2, B:137:0x02f8, B:303:0x05ee, B:140:0x030f, B:142:0x0317, B:144:0x031d, B:146:0x0326, B:148:0x032e, B:151:0x033f, B:155:0x0359, B:301:0x05e4, B:160:0x0376, B:162:0x037e, B:164:0x0384, B:166:0x038c, B:168:0x0392, B:171:0x03a9, B:173:0x03af, B:175:0x03bd, B:205:0x0464, B:207:0x046a, B:209:0x0470, B:211:0x0478, B:213:0x047e, B:216:0x0493, B:218:0x0499, B:220:0x04a7, B:249:0x053a, B:251:0x0542, B:271:0x0588, B:273:0x0590, B:299:0x05d7, B:222:0x04b9, B:224:0x04bb, B:225:0x04bc, B:228:0x04ce, B:231:0x04d8, B:234:0x04e5, B:236:0x04eb, B:238:0x04f2, B:240:0x04f8, B:242:0x050c, B:246:0x0514, B:245:0x0513, B:247:0x0520, B:178:0x03d5, B:180:0x03d7, B:181:0x03d8, B:182:0x03e9, B:185:0x03f5, B:189:0x040e, B:191:0x0414, B:193:0x041b, B:195:0x0421, B:197:0x0433, B:201:0x043b, B:200:0x043a, B:203:0x0445, B:308:0x0624, B:311:0x0646, B:345:0x06a2, B:347:0x06aa, B:420:0x07a6, B:353:0x06c1, B:356:0x06cb, B:360:0x06d9, B:363:0x06e5, B:364:0x06ed, B:372:0x0707, B:404:0x0774, B:406:0x0782, B:408:0x0787, B:395:0x075b, B:75:0x01b3, B:77:0x01bf, B:80:0x01ca, B:82:0x01d0, B:84:0x01db, B:86:0x01e8, B:88:0x01ea, B:89:0x01eb, B:42:0x0127, B:45:0x0135, B:48:0x013e, B:50:0x0144, B:52:0x014b, B:54:0x0151, B:60:0x0167, B:62:0x016e, B:71:0x01a1, B:67:0x0193, B:70:0x01a0, B:424:0x07d2, B:426:0x07df, B:429:0x07e3, B:431:0x07ed, B:433:0x07f7, B:437:0x0803, B:435:0x0800, B:440:0x081a, B:443:0x0823, B:448:0x0846), top: B:488:0x0010, inners: #7, #10, #19 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzako zzb(byte[] r50, int r51, int r52) {
        /*
            Method dump skipped, instruction units count: 2162
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalt.zzb(byte[], int, int):com.google.android.gms.internal.ads.zzako");
    }
}
