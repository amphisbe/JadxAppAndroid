package com.mbridge.msdk.playercommon.exoplayer2.util;

import Z1.a;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.video.bt.component.e;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class Util {
    private static final int[] CRC32_BYTES_MSBF;
    public static final String DEVICE;
    public static final String DEVICE_DEBUG_INFO;
    private static final Pattern ESCAPED_CHARACTER_PATTERN;
    public static final String MANUFACTURER;
    public static final String MODEL;
    public static final int SDK_INT;
    private static final String TAG = "Util";
    private static final Pattern XS_DATE_TIME_PATTERN;
    private static final Pattern XS_DURATION_PATTERN;

    static {
        int i7 = Build.VERSION.SDK_INT;
        SDK_INT = i7;
        String str = Build.DEVICE;
        DEVICE = str;
        String str2 = Build.MANUFACTURER;
        MANUFACTURER = str2;
        String str3 = Build.MODEL;
        MODEL = str3;
        DEVICE_DEBUG_INFO = str + ", " + str3 + ", " + str2 + ", " + i7;
        XS_DATE_TIME_PATTERN = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        XS_DURATION_PATTERN = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        ESCAPED_CHARACTER_PATTERN = Pattern.compile("%([A-Fa-f0-9]{2})");
        CRC32_BYTES_MSBF = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
    }

    private Util() {
    }

    public static long addWithOverflowDefault(long j, long j9, long j10) {
        long j11 = j + j9;
        return ((j ^ j11) & (j9 ^ j11)) < 0 ? j10 : j11;
    }

    public static boolean areEqual(@Nullable Object obj, @Nullable Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int binarySearchCeil(long[] jArr, long j, boolean z3, boolean z7) {
        int i7;
        int i9;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i9 = ~iBinarySearch;
        } else {
            while (true) {
                i7 = iBinarySearch + 1;
                if (i7 >= jArr.length || jArr[i7] != j) {
                    break;
                }
                iBinarySearch = i7;
            }
            i9 = z3 ? iBinarySearch : i7;
        }
        return z7 ? Math.min(jArr.length - 1, i9) : i9;
    }

    public static int binarySearchFloor(int[] iArr, int i7, boolean z3, boolean z7) {
        int i9;
        int i10;
        int iBinarySearch = Arrays.binarySearch(iArr, i7);
        if (iBinarySearch < 0) {
            i10 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i9 = iBinarySearch - 1;
                if (i9 < 0 || iArr[i9] != i7) {
                    break;
                }
                iBinarySearch = i9;
            }
            i10 = z3 ? iBinarySearch : i9;
        }
        return z7 ? Math.max(0, i10) : i10;
    }

    public static int ceilDivide(int i7, int i9) {
        return ((i7 + i9) - 1) / i9;
    }

    public static void closeQuietly(DataSource dataSource) {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int compareLong(long j, long j9) {
        if (j < j9) {
            return -1;
        }
        return j == j9 ? 0 : 1;
    }

    public static int constrainValue(int i7, int i9, int i10) {
        return Math.max(i9, Math.min(i7, i10));
    }

    public static boolean contains(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (areEqual(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static int crc(byte[] bArr, int i7, int i9, int i10) {
        while (i7 < i9) {
            i10 = CRC32_BYTES_MSBF[((i10 >>> 24) ^ (bArr[i7] & 255)) & 255] ^ (i10 << 8);
            i7++;
        }
        return i10;
    }

    public static File createTempDirectory(Context context, String str) throws IOException {
        File fileCreateTempFile = createTempFile(context, str);
        fileCreateTempFile.delete();
        fileCreateTempFile.mkdir();
        return fileCreateTempFile;
    }

    public static File createTempFile(Context context, String str) throws IOException {
        return File.createTempFile(str, null, context.getCacheDir());
    }

    public static String escapeFileName(String str) {
        int length = str.length();
        int i7 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            if (shouldEscapeCharacter(str.charAt(i10))) {
                i9++;
            }
        }
        if (i9 == 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder((i9 * 2) + length);
        while (i9 > 0) {
            int i11 = i7 + 1;
            char cCharAt = str.charAt(i7);
            if (shouldEscapeCharacter(cCharAt)) {
                sb2.append('%');
                sb2.append(Integer.toHexString(cCharAt));
                i9--;
            } else {
                sb2.append(cCharAt);
            }
            i7 = i11;
        }
        if (i7 < length) {
            sb2.append((CharSequence) str, i7, length);
        }
        return sb2.toString();
    }

    public static String formatInvariant(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String fromUtf8Bytes(byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }

    public static int getAudioContentTypeForStreamType(int i7) {
        if (i7 != 0) {
            return (i7 == 1 || i7 == 2 || i7 == 4 || i7 == 5 || i7 == 8) ? 4 : 2;
        }
        return 1;
    }

    public static int getAudioUsageForStreamType(int i7) {
        if (i7 == 0) {
            return 2;
        }
        if (i7 == 1) {
            return 13;
        }
        if (i7 == 2) {
            return 6;
        }
        int i9 = 4;
        if (i7 != 4) {
            i9 = 5;
            if (i7 != 5) {
                return i7 != 8 ? 1 : 3;
            }
        }
        return i9;
    }

    public static byte[] getBytesFromHexString(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i9 = i7 * 2;
            bArr[i7] = (byte) (Character.digit(str.charAt(i9 + 1), 16) + (Character.digit(str.charAt(i9), 16) << 4));
        }
        return bArr;
    }

    public static String getCodecsOfType(String str, int i7) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = split(str.trim(), "(\\s*,\\s*)");
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrSplit) {
            if (i7 == MimeTypes.getTrackTypeOfCodec(str2)) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    public static String getCommaDelimitedSimpleClassNames(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; i7 < objArr.length; i7++) {
            sb2.append(objArr[i7].getClass().getSimpleName());
            if (i7 < objArr.length - 1) {
                sb2.append(", ");
            }
        }
        return sb2.toString();
    }

    public static int getDefaultBufferSize(int i7) {
        if (i7 == 0) {
            return 16777216;
        }
        if (i7 == 1) {
            return C.DEFAULT_AUDIO_BUFFER_SIZE;
        }
        if (i7 == 2) {
            return C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        if (i7 == 3 || i7 == 4) {
            return 131072;
        }
        throw new IllegalStateException();
    }

    @TargetApi(16)
    private static void getDisplaySizeV16(Display display, Point point) {
        display.getSize(point);
    }

    @TargetApi(17)
    private static void getDisplaySizeV17(Display display, Point point) {
        display.getRealSize(point);
    }

    @TargetApi(23)
    private static void getDisplaySizeV23(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    private static void getDisplaySizeV9(Display display, Point point) {
        point.x = display.getWidth();
        point.y = display.getHeight();
    }

    public static UUID getDrmUuid(String str) {
        String lowerInvariant = toLowerInvariant(str);
        lowerInvariant.getClass();
        switch (lowerInvariant) {
            case "playready":
                return C.PLAYREADY_UUID;
            case "widevine":
                return C.WIDEVINE_UUID;
            case "clearkey":
                return C.CLEARKEY_UUID;
            default:
                try {
                    return UUID.fromString(str);
                } catch (RuntimeException unused) {
                    return null;
                }
        }
    }

    public static int getIntegerCodeForString(String str) {
        int length = str.length();
        Assertions.checkArgument(length <= 4);
        int iCharAt = 0;
        for (int i7 = 0; i7 < length; i7++) {
            iCharAt = (iCharAt << 8) | str.charAt(i7);
        }
        return iCharAt;
    }

    public static long getMediaDurationForPlayoutDuration(long j, float f5) {
        return f5 == 1.0f ? j : Math.round(j * ((double) f5));
    }

    public static int getPcmEncoding(int i7) {
        if (i7 == 8) {
            return 3;
        }
        if (i7 == 16) {
            return 2;
        }
        if (i7 != 24) {
            return i7 != 32 ? 0 : 1073741824;
        }
        return Integer.MIN_VALUE;
    }

    public static int getPcmFrameSize(int i7, int i9) {
        if (i7 == Integer.MIN_VALUE) {
            return i9 * 3;
        }
        if (i7 != 1073741824) {
            if (i7 == 2) {
                return i9 * 2;
            }
            if (i7 == 3) {
                return i9;
            }
            if (i7 != 4) {
                throw new IllegalArgumentException();
            }
        }
        return i9 * 4;
    }

    public static Point getPhysicalDisplaySize(Context context) {
        return getPhysicalDisplaySize(context, ((WindowManager) context.getSystemService("window")).getDefaultDisplay());
    }

    public static long getPlayoutDurationForMediaDuration(long j, float f5) {
        return f5 == 1.0f ? j : Math.round(j / ((double) f5));
    }

    public static int getStreamTypeForAudioUsage(int i7) {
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

    public static String getStringForTime(StringBuilder sb2, Formatter formatter, long j) {
        if (j == -9223372036854775807L) {
            j = 0;
        }
        long j9 = (j + 500) / 1000;
        long j10 = j9 % 60;
        long j11 = (j9 / 60) % 60;
        long j12 = j9 / 3600;
        sb2.setLength(0);
        return j12 > 0 ? formatter.format("%d:%02d:%02d", Long.valueOf(j12), Long.valueOf(j11), Long.valueOf(j10)).toString() : formatter.format("%02d:%02d", Long.valueOf(j11), Long.valueOf(j10)).toString();
    }

    public static String getUserAgent(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("/");
        sb2.append(str2);
        sb2.append(" (Linux;Android ");
        return e.i(sb2, Build.VERSION.RELEASE, ") ExoPlayerLib/2.8.4");
    }

    public static byte[] getUtf8Bytes(String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }

    public static int inferContentType(Uri uri, String str) {
        if (TextUtils.isEmpty(str)) {
            return inferContentType(uri);
        }
        return inferContentType("." + str);
    }

    public static boolean isEncodingHighResolutionIntegerPcm(int i7) {
        return i7 == Integer.MIN_VALUE || i7 == 1073741824;
    }

    public static boolean isEncodingPcm(int i7) {
        return i7 == 3 || i7 == 2 || i7 == Integer.MIN_VALUE || i7 == 1073741824 || i7 == 4;
    }

    public static boolean isLinebreak(int i7) {
        return i7 == 10 || i7 == 13;
    }

    public static boolean isLocalFileUri(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    @TargetApi(23)
    public static boolean maybeRequestReadExternalStoragePermission(Activity activity, Uri... uriArr) {
        return false;
    }

    public static ExecutorService newSingleThreadExecutor(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mbridge.msdk.playercommon.exoplayer2.util.Util.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@NonNull Runnable runnable) {
                return new Thread(runnable, str);
            }
        });
    }

    @Nullable
    public static String normalizeLanguageCode(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return new Locale(str).getISO3Language();
        } catch (MissingResourceException unused) {
            return toLowerInvariant(str);
        }
    }

    public static <T> T[] nullSafeArrayCopy(T[] tArr, int i7) {
        Assertions.checkArgument(i7 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i7);
    }

    public static long parseXsDateTime(String str) throws ParserException {
        int i7;
        Matcher matcher = XS_DATE_TIME_PATTERN.matcher(str);
        if (!matcher.matches()) {
            throw new ParserException(a.l("Invalid date/time format: ", str));
        }
        if (matcher.group(9) == null || matcher.group(9).equalsIgnoreCase("Z")) {
            i7 = 0;
        } else {
            i7 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
            if ("-".equals(matcher.group(11))) {
                i7 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i7 != 0 ? timeInMillis - ((long) (i7 * 60000)) : timeInMillis;
    }

    public static long parseXsDuration(String str) {
        Matcher matcher = XS_DURATION_PATTERN.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d9 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d10 = d9 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d11 = d10 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d12 = d11 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d13 = d12 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j = (long) ((d13 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j : j;
    }

    public static boolean readBoolean(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static void recursiveDelete(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                recursiveDelete(file2);
            }
        }
        file.delete();
    }

    public static <T> void removeRange(List<T> list, int i7, int i9) {
        list.subList(i7, i9).clear();
    }

    public static long resolveSeekPositionUs(long j, SeekParameters seekParameters, long j9, long j10) {
        if (SeekParameters.EXACT.equals(seekParameters)) {
            return j;
        }
        long jSubtractWithOverflowDefault = subtractWithOverflowDefault(j, seekParameters.toleranceBeforeUs, Long.MIN_VALUE);
        long jAddWithOverflowDefault = addWithOverflowDefault(j, seekParameters.toleranceAfterUs, Long.MAX_VALUE);
        boolean z3 = false;
        boolean z7 = jSubtractWithOverflowDefault <= j9 && j9 <= jAddWithOverflowDefault;
        if (jSubtractWithOverflowDefault <= j10 && j10 <= jAddWithOverflowDefault) {
            z3 = true;
        }
        return (z7 && z3) ? Math.abs(j9 - j) <= Math.abs(j10 - j) ? j9 : j10 : z7 ? j9 : z3 ? j10 : jSubtractWithOverflowDefault;
    }

    public static long scaleLargeTimestamp(long j, long j9, long j10) {
        if (j10 >= j9 && j10 % j9 == 0) {
            return j / (j10 / j9);
        }
        if (j10 < j9 && j9 % j10 == 0) {
            return (j9 / j10) * j;
        }
        return (long) (j * (j9 / j10));
    }

    public static long[] scaleLargeTimestamps(List<Long> list, long j, long j9) {
        int size = list.size();
        long[] jArr = new long[size];
        int i7 = 0;
        if (j9 >= j && j9 % j == 0) {
            long j10 = j9 / j;
            while (i7 < size) {
                jArr[i7] = list.get(i7).longValue() / j10;
                i7++;
            }
        } else if (j9 >= j || j % j9 != 0) {
            double d9 = j / j9;
            while (i7 < size) {
                jArr[i7] = (long) (list.get(i7).longValue() * d9);
                i7++;
            }
        } else {
            long j11 = j / j9;
            while (i7 < size) {
                jArr[i7] = list.get(i7).longValue() * j11;
                i7++;
            }
        }
        return jArr;
    }

    public static void scaleLargeTimestampsInPlace(long[] jArr, long j, long j9) {
        int i7 = 0;
        if (j9 >= j && j9 % j == 0) {
            long j10 = j9 / j;
            while (i7 < jArr.length) {
                jArr[i7] = jArr[i7] / j10;
                i7++;
            }
            return;
        }
        if (j9 >= j || j % j9 != 0) {
            double d9 = j / j9;
            while (i7 < jArr.length) {
                jArr[i7] = (long) (jArr[i7] * d9);
                i7++;
            }
            return;
        }
        long j11 = j / j9;
        while (i7 < jArr.length) {
            jArr[i7] = jArr[i7] * j11;
            i7++;
        }
    }

    private static boolean shouldEscapeCharacter(char c5) {
        return c5 == '\"' || c5 == '%' || c5 == '*' || c5 == '/' || c5 == ':' || c5 == '<' || c5 == '\\' || c5 == '|' || c5 == '>' || c5 == '?';
    }

    public static void sneakyThrow(Throwable th) throws Throwable {
        sneakyThrowInternal(th);
    }

    private static <T extends Throwable> void sneakyThrowInternal(Throwable th) throws Throwable {
        throw th;
    }

    public static String[] split(String str, String str2) {
        return str.split(str2, -1);
    }

    public static String[] splitAtFirst(String str, String str2) {
        return str.split(str2, 2);
    }

    public static ComponentName startForegroundService(Context context, Intent intent) {
        return SDK_INT >= 26 ? context.startForegroundService(intent) : context.startService(intent);
    }

    public static long subtractWithOverflowDefault(long j, long j9, long j10) {
        long j11 = j - j9;
        return ((j ^ j11) & (j9 ^ j)) < 0 ? j10 : j11;
    }

    public static int[] toArray(List<Integer> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            iArr[i7] = list.get(i7).intValue();
        }
        return iArr;
    }

    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i7 = inputStream.read(bArr);
            if (i7 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i7);
        }
    }

    public static String toLowerInvariant(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(Locale.US);
    }

    public static String toUpperInvariant(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase(Locale.US);
    }

    public static String unescapeFileName(String str) {
        int length = str.length();
        int iEnd = 0;
        int i7 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (str.charAt(i9) == '%') {
                i7++;
            }
        }
        if (i7 == 0) {
            return str;
        }
        int i10 = length - (i7 * 2);
        StringBuilder sb2 = new StringBuilder(i10);
        Matcher matcher = ESCAPED_CHARACTER_PATTERN.matcher(str);
        while (i7 > 0 && matcher.find()) {
            char c5 = (char) Integer.parseInt(matcher.group(1), 16);
            sb2.append((CharSequence) str, iEnd, matcher.start());
            sb2.append(c5);
            iEnd = matcher.end();
            i7--;
        }
        if (iEnd < length) {
            sb2.append((CharSequence) str, iEnd, length);
        }
        if (sb2.length() != i10) {
            return null;
        }
        return sb2.toString();
    }

    public static void writeBoolean(Parcel parcel, boolean z3) {
        parcel.writeInt(z3 ? 1 : 0);
    }

    public static long ceilDivide(long j, long j9) {
        return ((j + j9) - 1) / j9;
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static long constrainValue(long j, long j9, long j10) {
        return Math.max(j9, Math.min(j, j10));
    }

    public static String fromUtf8Bytes(byte[] bArr, int i7, int i9) {
        return new String(bArr, i7, i9, Charset.forName("UTF-8"));
    }

    public static float constrainValue(float f5, float f10, float f11) {
        return Math.max(f10, Math.min(f5, f11));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Point getPhysicalDisplaySize(android.content.Context r4, android.view.Display r5) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.util.Util.getPhysicalDisplaySize(android.content.Context, android.view.Display):android.graphics.Point");
    }

    public static <T> int binarySearchCeil(List<? extends Comparable<? super T>> list, T t10, boolean z3, boolean z7) {
        int i7;
        int i9;
        int iBinarySearch = Collections.binarySearch(list, t10);
        if (iBinarySearch < 0) {
            i9 = ~iBinarySearch;
        } else {
            int size = list.size();
            while (true) {
                i7 = iBinarySearch + 1;
                if (i7 >= size || list.get(i7).compareTo(t10) != 0) {
                    break;
                }
                iBinarySearch = i7;
            }
            i9 = z3 ? iBinarySearch : i7;
        }
        return z7 ? Math.min(list.size() - 1, i9) : i9;
    }

    public static int binarySearchFloor(long[] jArr, long j, boolean z3, boolean z7) {
        int i7;
        int i9;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i9 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i7 = iBinarySearch - 1;
                if (i7 < 0 || jArr[i7] != j) {
                    break;
                }
                iBinarySearch = i7;
            }
            i9 = z3 ? iBinarySearch : i7;
        }
        return z7 ? Math.max(0, i9) : i9;
    }

    public static int inferContentType(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return 3;
        }
        return inferContentType(path);
    }

    public static int inferContentType(String str) {
        String lowerInvariant = toLowerInvariant(str);
        if (lowerInvariant.endsWith(".mpd")) {
            return 0;
        }
        if (lowerInvariant.endsWith(".m3u8")) {
            return 2;
        }
        return lowerInvariant.matches(".*\\.ism(l)?(/manifest(\\(.+\\))?)?") ? 1 : 3;
    }

    public static <T> int binarySearchFloor(List<? extends Comparable<? super T>> list, T t10, boolean z3, boolean z7) {
        int i7;
        int i9;
        int iBinarySearch = Collections.binarySearch(list, t10);
        if (iBinarySearch < 0) {
            i9 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i7 = iBinarySearch - 1;
                if (i7 < 0 || list.get(i7).compareTo(t10) != 0) {
                    break;
                }
                iBinarySearch = i7;
            }
            i9 = z3 ? iBinarySearch : i7;
        }
        return z7 ? Math.max(0, i9) : i9;
    }
}
