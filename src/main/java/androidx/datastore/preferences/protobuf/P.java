package androidx.datastore.preferences.protobuf;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f9753a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f9754b = new e0();

    public static void a(byte b8, byte b10, byte b11, byte b12, char[] cArr, int i7) throws C0748z {
        if (!i(b10)) {
            if ((((b10 + 112) + (b8 << 28)) >> 30) == 0 && !i(b11) && !i(b12)) {
                int i9 = ((b8 & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
                cArr[i7] = (char) ((i9 >>> 10) + 55232);
                cArr[i7 + 1] = (char) ((i9 & MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD) + 56320);
                return;
            }
        }
        throw C0748z.a();
    }

    public static boolean b(byte b8) {
        return b8 >= 0;
    }

    public static void c(byte b8, byte b10, char[] cArr, int i7) throws C0748z {
        if (b8 < -62 || i(b10)) {
            throw C0748z.a();
        }
        cArr[i7] = (char) (((b8 & 31) << 6) | (b10 & 63));
    }

    public static void d(byte b8, byte b10, byte b11, char[] cArr, int i7) throws C0748z {
        if (i(b10) || ((b8 == -32 && b10 < -96) || ((b8 == -19 && b10 >= -96) || i(b11)))) {
            throw C0748z.a();
        }
        cArr[i7] = (char) (((b8 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
    }

    public static final String e(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    public static String h(C0729f c0729f) {
        StringBuilder sb2 = new StringBuilder(c0729f.size());
        for (int i7 = 0; i7 < c0729f.size(); i7++) {
            byte b8 = c0729f.f9802b[i7];
            if (b8 == 34) {
                sb2.append("\\\"");
            } else if (b8 == 39) {
                sb2.append("\\'");
            } else if (b8 != 92) {
                switch (b8) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b8 < 32 || b8 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b8 >>> 6) & 3) + 48));
                            sb2.append((char) (((b8 >>> 3) & 7) + 48));
                            sb2.append((char) ((b8 & 7) + 48));
                        } else {
                            sb2.append((char) b8);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static boolean i(byte b8) {
        return b8 > -65;
    }

    public static final void k(StringBuilder sb2, int i7, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                k(sb2, i7, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                k(sb2, i7, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        int i9 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            sb2.append(' ');
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            C0729f c0729f = C0729f.f9799c;
            sb2.append(h(new C0729f(((String) obj).getBytes(AbstractC0746x.f9860a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof C0729f) {
            sb2.append(": \"");
            sb2.append(h((C0729f) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC0743u) {
            sb2.append(" {");
            l((AbstractC0743u) obj, sb2, i7 + 2);
            sb2.append("\n");
            while (i9 < i7) {
                sb2.append(' ');
                i9++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj.toString());
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i11 = i7 + 2;
        k(sb2, i11, "key", entry.getKey());
        k(sb2, i11, AppMeasurementSdk.ConditionalUserProperty.VALUE, entry.getValue());
        sb2.append("\n");
        while (i9 < i7) {
            sb2.append(' ');
            i9++;
        }
        sb2.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(androidx.datastore.preferences.protobuf.AbstractC0743u r18, java.lang.StringBuilder r19, int r20) {
        /*
            Method dump skipped, instruction units count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.P.l(androidx.datastore.preferences.protobuf.u, java.lang.StringBuilder, int):void");
    }

    public abstract String f(byte[] bArr, int i7, int i9);

    public abstract int g(String str, byte[] bArr, int i7, int i9);

    public abstract int j(byte[] bArr, int i7, int i9);

    public abstract void m(byte[] bArr, int i7, int i9);
}
