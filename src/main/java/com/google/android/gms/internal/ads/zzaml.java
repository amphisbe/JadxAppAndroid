package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaml {
    public static final Pattern zza = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*)?$");
    private static final Pattern zzb = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map zzc;
    private static final Map zzd;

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
        zzc = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        AbstractC3879d.t(255, 255, "bg_white", 255, map2);
        AbstractC3879d.t(0, 255, "bg_lime", 0, map2);
        AbstractC3879d.t(0, 255, "bg_cyan", 255, map2);
        AbstractC3879d.t(255, 0, "bg_red", 0, map2);
        AbstractC3879d.t(255, 255, "bg_yellow", 0, map2);
        AbstractC3879d.t(255, 0, "bg_magenta", 255, map2);
        AbstractC3879d.t(0, 0, "bg_blue", 255, map2);
        AbstractC3879d.t(0, 0, "bg_black", 0, map2);
        zzd = Collections.unmodifiableMap(map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.text.SpannedString zza(@androidx.annotation.Nullable java.lang.String r17, java.lang.String r18, java.util.List r19) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaml.zza(java.lang.String, java.lang.String, java.util.List):android.text.SpannedString");
    }

    public static zzcs zzb(String str) {
        zzamj zzamjVar = new zzamj();
        zzh(str, zzamjVar);
        return zzamjVar.zza();
    }

    @Nullable
    public static zzame zzc(zzen zzenVar, List list) {
        Charset charset = StandardCharsets.UTF_8;
        String strZzz = zzenVar.zzz(charset);
        if (strZzz != null) {
            Pattern pattern = zza;
            Matcher matcher = pattern.matcher(strZzz);
            if (matcher.matches()) {
                return zze(null, matcher, zzenVar, list);
            }
            String strZzz2 = zzenVar.zzz(charset);
            if (strZzz2 != null) {
                Matcher matcher2 = pattern.matcher(strZzz2);
                if (matcher2.matches()) {
                    return zze(strZzz.trim(), matcher2, zzenVar, list);
                }
            }
        }
        return null;
    }

    private static int zzd(List list, @Nullable String str, zzamh zzamhVar) {
        List listZzf = zzf(list, str, zzamhVar);
        for (int i7 = 0; i7 < listZzf.size(); i7++) {
            zzamd zzamdVar = ((zzami) listZzf.get(i7)).zzb;
            if (zzamdVar.zze() != -1) {
                return zzamdVar.zze();
            }
        }
        return -1;
    }

    @Nullable
    private static zzame zze(@Nullable String str, Matcher matcher, zzen zzenVar, List list) {
        zzamj zzamjVar = new zzamj();
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw null;
            }
            zzamjVar.zza = zzamn.zzb(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                throw null;
            }
            zzamjVar.zzb = zzamn.zzb(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            zzh(strGroup3, zzamjVar);
            StringBuilder sb2 = new StringBuilder();
            String strZzz = zzenVar.zzz(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strZzz)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strZzz.trim());
                strZzz = zzenVar.zzz(StandardCharsets.UTF_8);
            }
            zzamjVar.zzc = zza(str, sb2.toString(), list);
            return new zzame(zzamjVar.zza().zzq(), zzamjVar.zza, zzamjVar.zzb);
        } catch (IllegalArgumentException unused) {
            zzea.zzf("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    private static List zzf(List list, @Nullable String str, zzamh zzamhVar) {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            zzamd zzamdVar = (zzamd) list.get(i7);
            int iZzf = zzamdVar.zzf(str, zzamhVar.zza, zzamhVar.zzd, zzamhVar.zzc);
            if (iZzf > 0) {
                arrayList.add(new zzami(iZzf, zzamdVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void zzg(@androidx.annotation.Nullable java.lang.String r17, com.google.android.gms.internal.ads.zzamh r18, java.util.List r19, android.text.SpannableStringBuilder r20, java.util.List r21) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaml.zzg(java.lang.String, com.google.android.gms.internal.ads.zzamh, java.util.List, android.text.SpannableStringBuilder, java.util.List):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static void zzh(String str, zzamj zzamjVar) {
        Matcher matcher = zzb.matcher(str);
        while (matcher.find()) {
            int i7 = 1;
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i9 = 2;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                byte b8 = -1;
                if ("line".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        String strSubstring = strGroup2.substring(iIndexOf + 1);
                        switch (strSubstring.hashCode()) {
                            case -1364013995:
                                if (strSubstring.equals(TtmlNode.CENTER)) {
                                    b8 = 1;
                                }
                                break;
                            case -1074341483:
                                if (strSubstring.equals("middle")) {
                                    b8 = 2;
                                }
                                break;
                            case 100571:
                                if (strSubstring.equals("end")) {
                                    b8 = 3;
                                }
                                break;
                            case 109757538:
                                if (strSubstring.equals("start")) {
                                    b8 = 0;
                                }
                                break;
                        }
                        if (b8 == 0) {
                            i9 = 0;
                        } else if (b8 == 1 || b8 == 2) {
                            i9 = 1;
                        } else if (b8 != 3) {
                            zzea.zzf("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                            i9 = Integer.MIN_VALUE;
                        }
                        zzamjVar.zzg = i9;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    if (strGroup2.endsWith("%")) {
                        zzamjVar.zze = zzamn.zza(strGroup2);
                        zzamjVar.zzf = 0;
                    } else {
                        zzamjVar.zze = Integer.parseInt(strGroup2);
                        zzamjVar.zzf = 1;
                    }
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2.hashCode()) {
                        case -1364013995:
                            if (strGroup2.equals(TtmlNode.CENTER)) {
                                b8 = 2;
                            }
                            break;
                        case -1074341483:
                            if (strGroup2.equals("middle")) {
                                b8 = 3;
                            }
                            break;
                        case 100571:
                            if (strGroup2.equals("end")) {
                                b8 = 4;
                            }
                            break;
                        case 3317767:
                            if (strGroup2.equals(TtmlNode.LEFT)) {
                                b8 = 1;
                            }
                            break;
                        case 108511772:
                            if (strGroup2.equals(TtmlNode.RIGHT)) {
                                b8 = 5;
                            }
                            break;
                        case 109757538:
                            if (strGroup2.equals("start")) {
                                b8 = 0;
                            }
                            break;
                    }
                    if (b8 != 0) {
                        if (b8 == 1) {
                            i7 = 4;
                        } else if (b8 == 2 || b8 == 3) {
                            i7 = 2;
                        } else if (b8 == 4) {
                            i7 = 3;
                        } else if (b8 != 5) {
                            zzea.zzf("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                            i7 = 2;
                        } else {
                            i7 = 5;
                        }
                    }
                    zzamjVar.zzd = i7;
                } else if ("position".equals(strGroup)) {
                    int iIndexOf2 = strGroup2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        String strSubstring2 = strGroup2.substring(iIndexOf2 + 1);
                        switch (strSubstring2.hashCode()) {
                            case -1842484672:
                                if (strSubstring2.equals("line-left")) {
                                    b8 = 0;
                                }
                                break;
                            case -1364013995:
                                if (strSubstring2.equals(TtmlNode.CENTER)) {
                                    b8 = 2;
                                }
                                break;
                            case -1276788989:
                                if (strSubstring2.equals("line-right")) {
                                    b8 = 4;
                                }
                                break;
                            case -1074341483:
                                if (strSubstring2.equals("middle")) {
                                    b8 = 3;
                                }
                                break;
                            case 100571:
                                if (strSubstring2.equals("end")) {
                                    b8 = 5;
                                }
                                break;
                            case 109757538:
                                if (strSubstring2.equals("start")) {
                                    b8 = 1;
                                }
                                break;
                        }
                        if (b8 == 0 || b8 == 1) {
                            i7 = 0;
                        } else if (b8 != 2 && b8 != 3) {
                            if (b8 == 4 || b8 == 5) {
                                i7 = 2;
                            } else {
                                zzea.zzf("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring2));
                                i7 = Integer.MIN_VALUE;
                            }
                        }
                        zzamjVar.zzi = i7;
                        strGroup2 = strGroup2.substring(0, iIndexOf2);
                    }
                    zzamjVar.zzh = zzamn.zza(strGroup2);
                } else if ("size".equals(strGroup)) {
                    zzamjVar.zzj = zzamn.zza(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    int iHashCode = strGroup2.hashCode();
                    if (iHashCode != 3462) {
                        if (iHashCode == 3642 && strGroup2.equals("rl")) {
                            b8 = 0;
                        }
                    } else if (strGroup2.equals("lr")) {
                        b8 = 1;
                    }
                    if (b8 != 0) {
                        if (b8 != 1) {
                            zzea.zzf("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i7 = Integer.MIN_VALUE;
                        } else {
                            i7 = 2;
                        }
                    }
                    zzamjVar.zzk = i7;
                } else {
                    zzea.zzf("WebvttCueParser", "Unknown cue setting " + strGroup + ":" + strGroup2);
                }
            } catch (NumberFormatException unused) {
                zzea.zzf("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }
}
