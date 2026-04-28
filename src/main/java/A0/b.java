package A0;

import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import h6.AbstractC3622t;
import h6.E;
import h6.I;
import h6.M;
import h6.l0;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import m.AbstractC3879d;
import org.xmlpull.v1.XmlPullParser;
import y0.AbstractC4653o;
import y0.InterfaceC4643e;
import y0.InterfaceC4644f;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f20a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f21b = {"", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C"};

    public static String a(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                    break;
                }
                if (cause instanceof UnknownHostException) {
                    strReplace = "UnknownHostException (no network)";
                    break;
                }
                cause = cause.getCause();
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        String strValueOf = String.valueOf(str);
        String strReplace2 = strReplace.replace("\n", "\n  ");
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(strValueOf.length() + 4, strReplace2));
        sb2.append(strValueOf);
        sb2.append("\n  ");
        sb2.append(strReplace2);
        sb2.append('\n');
        return sb2.toString();
    }

    public static void b(String str) {
        if (A.f7a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static String c(int i7, boolean z3, int i9, int i10, int[] iArr, int i11) {
        Object[] objArr = {f21b[i7], Integer.valueOf(i9), Integer.valueOf(i10), Character.valueOf(z3 ? 'H' : 'L'), Integer.valueOf(i11)};
        int i12 = A.f7a;
        StringBuilder sb2 = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i13 = 0; i13 < length; i13++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i13])));
        }
        return sb2.toString();
    }

    public static void d(String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void e(boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException();
        }
    }

    public static void f(int i7, int i9) {
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void g(boolean z3) {
        if (!z3) {
            throw new IllegalStateException();
        }
    }

    public static void h(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static void i(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void j(String str, String str2, Throwable th) {
        Log.e(str, a(str2, th));
    }

    public static void k() {
        if (A.f7a >= 18) {
            Trace.endSection();
        }
    }

    public static l0 l(InterfaceC4643e interfaceC4643e, ArrayList arrayList) {
        I i7 = M.f32673b;
        AbstractC3622t.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i9 = 0;
        int i10 = 0;
        boolean z3 = false;
        while (i9 < arrayList.size()) {
            Bundle bundle = (Bundle) arrayList.get(i9);
            bundle.getClass();
            InterfaceC4644f interfaceC4644fC = interfaceC4643e.c(bundle);
            interfaceC4644fC.getClass();
            int i11 = i10 + 1;
            if (objArrCopyOf.length < i11) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, E.d(objArrCopyOf.length, i11));
            } else if (z3) {
                objArrCopyOf = (Object[]) objArrCopyOf.clone();
            } else {
                objArrCopyOf[i10] = interfaceC4644fC;
                i9++;
                i10++;
            }
            z3 = false;
            objArrCopyOf[i10] = interfaceC4644fC;
            i9++;
            i10++;
        }
        return M.l(i10, objArrCopyOf);
    }

    public static List m(InterfaceC4643e interfaceC4643e, ArrayList arrayList, M m3) {
        return arrayList == null ? m3 : l(interfaceC4643e, arrayList);
    }

    public static String n(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i7 = 0; i7 < attributeCount; i7++) {
            if (xmlPullParser.getAttributeName(i7).equals(str)) {
                return xmlPullParser.getAttributeValue(i7);
            }
        }
        return null;
    }

    public static boolean o(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean p(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void q(MediaFormat mediaFormat, String str, int i7) {
        if (i7 != -1) {
            mediaFormat.setInteger(str, i7);
        }
    }

    public static void r(MediaFormat mediaFormat, List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            mediaFormat.setByteBuffer(AbstractC4653o.a(15, i7, "csd-"), ByteBuffer.wrap((byte[]) list.get(i7)));
        }
    }

    public static void s(String str, String str2, Exception exc) {
        Log.w(str, a(str2, exc));
    }
}
