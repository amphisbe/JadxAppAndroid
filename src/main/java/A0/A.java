package A0;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.ss.ttm.player.C;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f8b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f9c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f10d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f11e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f12f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f13g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f14h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static HashMap f15i;
    public static final String[] j;
    public static final String[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f16l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f17m;

    static {
        int i7 = Build.VERSION.SDK_INT;
        f7a = i7;
        String str = Build.DEVICE;
        f8b = str;
        String str2 = Build.MANUFACTURER;
        f9c = str2;
        String str3 = Build.MODEL;
        f10d = str3;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(AbstractC3879d.g(AbstractC3879d.g(17, str), str3), str2), str, ", ", str3, ", ");
        sbB.append(str2);
        sbB.append(", ");
        sbB.append(i7);
        f11e = sbB.toString();
        f12f = new byte[0];
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f13g = Pattern.compile("%([A-Fa-f0-9]{2})");
        f14h = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        j = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", SRStrategy.MEDIAINFO_KEY_CACHE_SIZE, "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", com.kuaishou.weapon.p0.t.f21495n, "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", ScarConstants.IN_SIGNAL_KEY, "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", IVideoEventLogger.FEATURE_KEY_SR, "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        k = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f16l = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f17m = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, 252, 251, 242, 245, 216, 223, 214, 209, MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266, VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS, VideoRef.VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 184, 173, 170, 163, 164, 249, 254, 247, 240, VideoRef.VALUE_VIDEO_REF_HAS_EMBEDED_SUBTITLE, 226, VideoRef.VALUE_VIDEO_REF_AI_BARRAGE_URL, VideoRef.VALUE_VIDEO_REF_CONST_DEPTH, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, 204, 203, 230, 225, VideoRef.VALUE_VIDEO_REF_CATEGORY, VideoRef.VALUE_VIDEO_REF_SUBTITLE_POSITION_X, 250, 253, 244, 243};
    }

    public static void A(long[] jArr, long j9) {
        int i7 = 0;
        if (j9 >= 1000000 && j9 % 1000000 == 0) {
            long j10 = j9 / 1000000;
            while (i7 < jArr.length) {
                jArr[i7] = jArr[i7] / j10;
                i7++;
            }
            return;
        }
        if (j9 >= 1000000 || 1000000 % j9 != 0) {
            double d9 = 1000000 / j9;
            while (i7 < jArr.length) {
                jArr[i7] = (long) (jArr[i7] * d9);
                i7++;
            }
            return;
        }
        long j11 = 1000000 / j9;
        while (i7 < jArr.length) {
            jArr[i7] = jArr[i7] * j11;
            i7++;
        }
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int b(long[] jArr, long j9, boolean z3) {
        int i7;
        int iBinarySearch = Arrays.binarySearch(jArr, j9);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        while (true) {
            i7 = iBinarySearch + 1;
            if (i7 >= jArr.length || jArr[i7] != j9) {
                break;
            }
            iBinarySearch = i7;
        }
        return z3 ? iBinarySearch : i7;
    }

    public static int c(int i7, int[] iArr) {
        int iBinarySearch = Arrays.binarySearch(iArr, i7);
        if (iBinarySearch < 0) {
            return -(iBinarySearch + 2);
        }
        do {
            iBinarySearch--;
            if (iBinarySearch < 0) {
                break;
            }
        } while (iArr[iBinarySearch] == i7);
        return iBinarySearch;
    }

    public static int d(o oVar, long j9) {
        int i7 = oVar.f52b - 1;
        int i9 = 0;
        while (i9 <= i7) {
            int i10 = (i9 + i7) >>> 1;
            if (oVar.m(i10) < j9) {
                i9 = i10 + 1;
            } else {
                i7 = i10 - 1;
            }
        }
        int i11 = i7 + 1;
        if (i11 < oVar.f52b && oVar.m(i11) == j9) {
            return i11;
        }
        if (i7 == -1) {
            return 0;
        }
        return i7;
    }

    public static int e(ArrayList arrayList, Long l9, boolean z3) {
        int i7;
        int iBinarySearch = Collections.binarySearch(arrayList, l9);
        if (iBinarySearch < 0) {
            i7 = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i9 = iBinarySearch - 1;
                if (i9 < 0 || ((Comparable) arrayList.get(i9)).compareTo(l9) != 0) {
                    break;
                }
                iBinarySearch = i9;
            }
            i7 = iBinarySearch;
        }
        return z3 ? Math.max(0, i7) : i7;
    }

    public static int f(long[] jArr, long j9, boolean z3) {
        int i7;
        int iBinarySearch = Arrays.binarySearch(jArr, j9);
        if (iBinarySearch < 0) {
            i7 = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i9 = iBinarySearch - 1;
                if (i9 < 0 || jArr[i9] != j9) {
                    break;
                }
                iBinarySearch = i9;
            }
            i7 = iBinarySearch;
        }
        return z3 ? Math.max(0, i7) : i7;
    }

    public static int g(int i7, int i9) {
        return ((i7 + i9) - 1) / i9;
    }

    public static void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static float i(float f5, float f10, float f11) {
        return Math.max(f10, Math.min(f5, f11));
    }

    public static int j(int i7, int i9, int i10) {
        return Math.max(i9, Math.min(i7, i10));
    }

    public static long k(long j9, long j10, long j11) {
        return Math.max(j10, Math.min(j9, j11));
    }

    public static Handler l(P0.g gVar) {
        Looper looperMyLooper = Looper.myLooper();
        b.h(looperMyLooper);
        return new Handler(looperMyLooper, gVar);
    }

    public static int m(int i7) {
        switch (i7) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i9 = f7a;
                return (i9 < 23 && i9 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    public static long n(long j9, float f5) {
        return f5 == 1.0f ? j9 : Math.round(j9 * ((double) f5));
    }

    public static int o(int i7) {
        if (i7 == 8) {
            return 3;
        }
        if (i7 != 16) {
            return i7 != 24 ? i7 != 32 ? 0 : 805306368 : C.ENCODING_PCM_A_LAW;
        }
        return 2;
    }

    public static int p(int i7, int i9) {
        if (i7 != 2) {
            if (i7 == 3) {
                return i9;
            }
            if (i7 != 4) {
                if (i7 != 268435456) {
                    if (i7 == 536870912) {
                        return i9 * 3;
                    }
                    if (i7 != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i9 * 4;
        }
        return i9 * 2;
    }

    public static int q(int i7) {
        if (i7 == 13) {
            return 1;
        }
        switch (i7) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static String[] r() {
        String[] strArrSplit;
        Configuration configuration = Resources.getSystem().getConfiguration();
        int i7 = f7a;
        if (i7 >= 24) {
            strArrSplit = configuration.getLocales().toLanguageTags().split(",", -1);
        } else {
            Locale locale = configuration.locale;
            strArrSplit = new String[]{i7 >= 21 ? locale.toLanguageTag() : locale.toString()};
        }
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            strArrSplit[i9] = w(strArrSplit[i9]);
        }
        return strArrSplit;
    }

    public static String s(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e2) {
            b.j("Util", str.length() != 0 ? "Failed to read system property ".concat(str) : new String("Failed to read system property "), e2);
            return null;
        }
    }

    public static boolean t(int i7) {
        return i7 == 3 || i7 == 2 || i7 == 268435456 || i7 == 536870912 || i7 == 805306368 || i7 == 4;
    }

    public static boolean u(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static long v(long j9) {
        return (j9 == -9223372036854775807L || j9 == Long.MIN_VALUE) ? j9 : j9 * 1000;
    }

    public static String w(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals(com.mbridge.msdk.playercommon.exoplayer2.C.LANGUAGE_UNDETERMINED)) {
            str = strReplace;
        }
        String strH = M4.l.H(str);
        int i7 = 0;
        String str2 = strH.split("-", 2)[0];
        if (f15i == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = j;
            HashMap map = new HashMap(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        map.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i9 = 0; i9 < strArr.length; i9 += 2) {
                map.put(strArr[i9], strArr[i9 + 1]);
            }
            f15i = map;
        }
        String str4 = (String) f15i.get(str2);
        if (str4 != null) {
            String strValueOf = String.valueOf(strH.substring(str2.length()));
            strH = strValueOf.length() != 0 ? str4.concat(strValueOf) : new String(str4);
            str2 = str4;
        }
        if (!"no".equals(str2) && !com.kuaishou.weapon.p0.t.f21488e.equals(str2) && !"zh".equals(str2)) {
            return strH;
        }
        while (true) {
            String[] strArr2 = k;
            if (i7 >= strArr2.length) {
                return strH;
            }
            if (strH.startsWith(strArr2[i7])) {
                String strValueOf2 = String.valueOf(strArr2[i7 + 1]);
                String strValueOf3 = String.valueOf(strH.substring(strArr2[i7].length()));
                return strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
            }
            i7 += 2;
        }
    }

    public static Object[] x(Object[] objArr, int i7) {
        b.e(i7 <= objArr.length);
        return Arrays.copyOf(objArr, i7);
    }

    public static void y(Handler handler, Runnable runnable) {
        if (handler.getLooper().getThread().isAlive()) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static long z(long j9, long j10, long j11) {
        if (j11 >= j10 && j11 % j10 == 0) {
            return j9 / (j11 / j10);
        }
        if (j11 < j10 && j10 % j11 == 0) {
            return (j10 / j11) * j9;
        }
        return (long) (j9 * (j10 / j11));
    }
}
