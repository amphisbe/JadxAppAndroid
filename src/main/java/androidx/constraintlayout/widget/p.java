package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;
import t.AbstractC4428f;
import u.AbstractC4479a;
import x.AbstractC4582a;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f9638d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f9639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SparseIntArray f9640f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9641a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9642b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f9643c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9639e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f9640f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(Barrier barrier, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i7 = 0;
        int i9 = 0;
        while (i7 < strArrSplit.length) {
            String strTrim = strArrSplit[i7].trim();
            try {
                iIntValue = r.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i9] = iIntValue;
            i7++;
            i9++;
        }
        return i9 != strArrSplit.length ? Arrays.copyOf(iArr, i9) : iArr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:125:0x0600. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0088. Please report as an issue. */
    public static k d(Context context, AttributeSet attributeSet, boolean z3) {
        int i7;
        String str;
        String str2;
        String str3;
        int i9;
        String str4;
        int i10;
        k kVar = new k();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3 ? s.f9646c : s.f9644a);
        int[] iArr = f9638d;
        SparseIntArray sparseIntArray = f9639e;
        n nVar = kVar.f9544b;
        String[] strArr = AbstractC4479a.f37710a;
        o oVar = kVar.f9547e;
        m mVar = kVar.f9545c;
        l lVar = kVar.f9546d;
        String str5 = "Unknown attribute 0x";
        String str6 = "ConstraintSet";
        if (z3) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            j jVar = new j();
            jVar.f9533a = new int[10];
            jVar.f9534b = new int[10];
            jVar.f9535c = 0;
            jVar.f9536d = new int[10];
            jVar.f9537e = new float[10];
            jVar.f9538f = 0;
            jVar.f9539g = new int[5];
            jVar.f9540h = new String[5];
            jVar.f9541i = 0;
            jVar.j = new int[4];
            jVar.k = new boolean[4];
            jVar.f9542l = 0;
            mVar.getClass();
            lVar.getClass();
            oVar.getClass();
            int i11 = 0;
            while (i11 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = indexCount;
                switch (f9640f.get(index)) {
                    case 2:
                        str4 = str5;
                        jVar.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9557I));
                        i10 = 1;
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb2 = new StringBuilder(str5);
                        str4 = str5;
                        sb2.append(Integer.toHexString(index));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb2.toString());
                        i10 = 1;
                        break;
                    case 5:
                        str4 = str5;
                        jVar.c(5, typedArrayObtainStyledAttributes.getString(index));
                        i10 = 1;
                        break;
                    case 6:
                        str4 = str5;
                        jVar.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, lVar.f9552C));
                        i10 = 1;
                        break;
                    case 7:
                        str4 = str5;
                        jVar.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, lVar.f9553D));
                        i10 = 1;
                        break;
                    case 8:
                        str4 = str5;
                        jVar.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9558J));
                        i10 = 1;
                        break;
                    case 11:
                        str4 = str5;
                        jVar.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9564P));
                        i10 = 1;
                        break;
                    case 12:
                        str4 = str5;
                        jVar.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9565Q));
                        i10 = 1;
                        break;
                    case 13:
                        str4 = str5;
                        jVar.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9561M));
                        i10 = 1;
                        break;
                    case 14:
                        str4 = str5;
                        jVar.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9563O));
                        i10 = 1;
                        break;
                    case 15:
                        str4 = str5;
                        jVar.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9566R));
                        i10 = 1;
                        break;
                    case 16:
                        str4 = str5;
                        jVar.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9562N));
                        i10 = 1;
                        break;
                    case 17:
                        str4 = str5;
                        jVar.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, lVar.f9581d));
                        i10 = 1;
                        break;
                    case 18:
                        str4 = str5;
                        jVar.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, lVar.f9583e));
                        i10 = 1;
                        break;
                    case 19:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, lVar.f9585f), 19);
                        i10 = 1;
                        break;
                    case 20:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, lVar.f9609w), 20);
                        i10 = 1;
                        break;
                    case 21:
                        str4 = str5;
                        jVar.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, lVar.f9579c));
                        i10 = 1;
                        break;
                    case 22:
                        str4 = str5;
                        jVar.b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, nVar.f9622a)]);
                        i10 = 1;
                        break;
                    case 23:
                        str4 = str5;
                        jVar.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, lVar.f9577b));
                        i10 = 1;
                        break;
                    case 24:
                        str4 = str5;
                        jVar.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9555F));
                        i10 = 1;
                        break;
                    case 27:
                        str4 = str5;
                        jVar.b(27, typedArrayObtainStyledAttributes.getInt(index, lVar.f9554E));
                        i10 = 1;
                        break;
                    case 28:
                        str4 = str5;
                        jVar.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9556G));
                        i10 = 1;
                        break;
                    case 31:
                        str4 = str5;
                        jVar.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9559K));
                        i10 = 1;
                        break;
                    case 34:
                        str4 = str5;
                        jVar.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.H));
                        i10 = 1;
                        break;
                    case 37:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, lVar.f9610x), 37);
                        i10 = 1;
                        break;
                    case 38:
                        str4 = str5;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, kVar.f9543a);
                        kVar.f9543a = resourceId;
                        jVar.b(38, resourceId);
                        i10 = 1;
                        break;
                    case 39:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, lVar.f9569U), 39);
                        i10 = 1;
                        break;
                    case 40:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, lVar.f9568T), 40);
                        i10 = 1;
                        break;
                    case 41:
                        str4 = str5;
                        jVar.b(41, typedArrayObtainStyledAttributes.getInt(index, lVar.f9570V));
                        i10 = 1;
                        break;
                    case 42:
                        str4 = str5;
                        jVar.b(42, typedArrayObtainStyledAttributes.getInt(index, lVar.f9571W));
                        i10 = 1;
                        break;
                    case 43:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, nVar.f9624c), 43);
                        i10 = 1;
                        break;
                    case 44:
                        str4 = str5;
                        jVar.d(44, true);
                        jVar.a(typedArrayObtainStyledAttributes.getDimension(index, oVar.f9637m), 44);
                        i10 = 1;
                        break;
                    case 45:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, oVar.f9628b), 45);
                        i10 = 1;
                        break;
                    case 46:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, oVar.f9629c), 46);
                        i10 = 1;
                        break;
                    case 47:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, oVar.f9630d), 47);
                        i10 = 1;
                        break;
                    case 48:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, oVar.f9631e), 48);
                        i10 = 1;
                        break;
                    case 49:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getDimension(index, oVar.f9632f), 49);
                        i10 = 1;
                        break;
                    case 50:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getDimension(index, oVar.f9633g), 50);
                        i10 = 1;
                        break;
                    case 51:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getDimension(index, oVar.f9635i), 51);
                        i10 = 1;
                        break;
                    case 52:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getDimension(index, oVar.j), 52);
                        i10 = 1;
                        break;
                    case 53:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getDimension(index, oVar.k), 53);
                        i10 = 1;
                        break;
                    case 54:
                        str4 = str5;
                        jVar.b(54, typedArrayObtainStyledAttributes.getInt(index, lVar.f9572X));
                        i10 = 1;
                        break;
                    case 55:
                        str4 = str5;
                        jVar.b(55, typedArrayObtainStyledAttributes.getInt(index, lVar.f9573Y));
                        i10 = 1;
                        break;
                    case 56:
                        str4 = str5;
                        jVar.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9574Z));
                        i10 = 1;
                        break;
                    case 57:
                        str4 = str5;
                        jVar.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9576a0));
                        i10 = 1;
                        break;
                    case 58:
                        str4 = str5;
                        jVar.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9578b0));
                        i10 = 1;
                        break;
                    case 59:
                        str4 = str5;
                        jVar.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9580c0));
                        i10 = 1;
                        break;
                    case 60:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, oVar.f9627a), 60);
                        i10 = 1;
                        break;
                    case 62:
                        str4 = str5;
                        jVar.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9550A));
                        i10 = 1;
                        break;
                    case 63:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, lVar.f9551B), 63);
                        i10 = 1;
                        break;
                    case 64:
                        str4 = str5;
                        jVar.b(64, f(typedArrayObtainStyledAttributes, index, mVar.f9613a));
                        i10 = 1;
                        break;
                    case 65:
                        str4 = str5;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            jVar.c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            jVar.c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        }
                        i10 = 1;
                        break;
                    case 66:
                        str4 = str5;
                        jVar.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        i10 = 1;
                        break;
                    case 67:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, mVar.f9617e), 67);
                        i10 = 1;
                        break;
                    case 68:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, nVar.f9625d), 68);
                        i10 = 1;
                        break;
                    case 69:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 69);
                        i10 = 1;
                        break;
                    case 70:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 70);
                        i10 = 1;
                        break;
                    case 71:
                        str4 = str5;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        i10 = 1;
                        break;
                    case 72:
                        str4 = str5;
                        jVar.b(72, typedArrayObtainStyledAttributes.getInt(index, lVar.f9586f0));
                        i10 = 1;
                        break;
                    case 73:
                        str4 = str5;
                        jVar.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9588g0));
                        i10 = 1;
                        break;
                    case 74:
                        str4 = str5;
                        jVar.c(74, typedArrayObtainStyledAttributes.getString(index));
                        i10 = 1;
                        break;
                    case 75:
                        str4 = str5;
                        jVar.d(75, typedArrayObtainStyledAttributes.getBoolean(index, lVar.f9599n0));
                        i10 = 1;
                        break;
                    case 76:
                        str4 = str5;
                        jVar.b(76, typedArrayObtainStyledAttributes.getInt(index, mVar.f9615c));
                        i10 = 1;
                        break;
                    case 77:
                        str4 = str5;
                        jVar.c(77, typedArrayObtainStyledAttributes.getString(index));
                        i10 = 1;
                        break;
                    case 78:
                        str4 = str5;
                        jVar.b(78, typedArrayObtainStyledAttributes.getInt(index, nVar.f9623b));
                        i10 = 1;
                        break;
                    case 79:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, mVar.f9616d), 79);
                        i10 = 1;
                        break;
                    case 80:
                        str4 = str5;
                        jVar.d(80, typedArrayObtainStyledAttributes.getBoolean(index, lVar.l0));
                        i10 = 1;
                        break;
                    case 81:
                        str4 = str5;
                        jVar.d(81, typedArrayObtainStyledAttributes.getBoolean(index, lVar.f9597m0));
                        i10 = 1;
                        break;
                    case 82:
                        str4 = str5;
                        jVar.b(82, typedArrayObtainStyledAttributes.getInteger(index, mVar.f9614b));
                        i10 = 1;
                        break;
                    case 83:
                        str4 = str5;
                        jVar.b(83, f(typedArrayObtainStyledAttributes, index, oVar.f9634h));
                        i10 = 1;
                        break;
                    case 84:
                        str4 = str5;
                        jVar.b(84, typedArrayObtainStyledAttributes.getInteger(index, mVar.f9619g));
                        i10 = 1;
                        break;
                    case 85:
                        str4 = str5;
                        jVar.a(typedArrayObtainStyledAttributes.getFloat(index, mVar.f9618f), 85);
                        i10 = 1;
                        break;
                    case 86:
                        str4 = str5;
                        int i13 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i13 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            mVar.f9621i = resourceId2;
                            jVar.b(89, resourceId2);
                            if (mVar.f9621i != -1) {
                                jVar.b(88, -2);
                            }
                        } else if (i13 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            mVar.f9620h = string;
                            jVar.c(90, string);
                            if (mVar.f9620h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                mVar.f9621i = resourceId3;
                                jVar.b(89, resourceId3);
                                jVar.b(88, -2);
                            } else {
                                jVar.b(88, -1);
                            }
                        } else {
                            jVar.b(88, typedArrayObtainStyledAttributes.getInteger(index, mVar.f9621i));
                        }
                        i10 = 1;
                        break;
                    case 87:
                        str4 = str5;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        i10 = 1;
                        break;
                    case 93:
                        str4 = str5;
                        jVar.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9560L));
                        i10 = 1;
                        break;
                    case 94:
                        str4 = str5;
                        jVar.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, lVar.f9567S));
                        i10 = 1;
                        break;
                    case 95:
                        str4 = str5;
                        g(jVar, typedArrayObtainStyledAttributes, index, 0);
                        i10 = 1;
                        break;
                    case 96:
                        str4 = str5;
                        i10 = 1;
                        g(jVar, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        str4 = str5;
                        jVar.b(97, typedArrayObtainStyledAttributes.getInt(index, lVar.f9601o0));
                        i10 = 1;
                        break;
                    case 98:
                        str4 = str5;
                        int i14 = AbstractC4582a.f38670a;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            kVar.f9543a = typedArrayObtainStyledAttributes.getResourceId(index, kVar.f9543a);
                        }
                        i10 = 1;
                        break;
                    case 99:
                        str4 = str5;
                        jVar.d(99, typedArrayObtainStyledAttributes.getBoolean(index, lVar.f9587g));
                        i10 = 1;
                        break;
                }
                i11 += i10;
                indexCount = i12;
                str5 = str4;
            }
        } else {
            String str7 = "CURRENTLY UNSUPPORTED";
            String str8 = "Unknown attribute 0x";
            int i15 = 1;
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            int i16 = 0;
            while (i16 < indexCount2) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i16);
                if (index2 != i15 && 23 != index2 && 24 != index2) {
                    mVar.getClass();
                    lVar.getClass();
                    oVar.getClass();
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9602p = f(typedArrayObtainStyledAttributes, index2, lVar.f9602p);
                        i9 = 1;
                        break;
                    case 2:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9557I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9557I);
                        i9 = 1;
                        break;
                    case 3:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9600o = f(typedArrayObtainStyledAttributes, index2, lVar.f9600o);
                        i9 = 1;
                        break;
                    case 4:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9598n = f(typedArrayObtainStyledAttributes, index2, lVar.f9598n);
                        i9 = 1;
                        break;
                    case 5:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9611y = typedArrayObtainStyledAttributes.getString(index2);
                        i9 = 1;
                        break;
                    case 6:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9552C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, lVar.f9552C);
                        i9 = 1;
                        break;
                    case 7:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9553D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, lVar.f9553D);
                        i9 = 1;
                        break;
                    case 8:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9558J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9558J);
                        i9 = 1;
                        break;
                    case 9:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9608v = f(typedArrayObtainStyledAttributes, index2, lVar.f9608v);
                        i9 = 1;
                        break;
                    case 10:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9607u = f(typedArrayObtainStyledAttributes, index2, lVar.f9607u);
                        i9 = 1;
                        break;
                    case 11:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9564P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9564P);
                        i9 = 1;
                        break;
                    case 12:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9565Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9565Q);
                        i9 = 1;
                        break;
                    case 13:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9561M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9561M);
                        i9 = 1;
                        break;
                    case 14:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9563O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9563O);
                        i9 = 1;
                        break;
                    case 15:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9566R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9566R);
                        i9 = 1;
                        break;
                    case 16:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9562N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9562N);
                        i9 = 1;
                        break;
                    case 17:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9581d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, lVar.f9581d);
                        i9 = 1;
                        break;
                    case 18:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9583e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, lVar.f9583e);
                        i9 = 1;
                        break;
                    case 19:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9585f = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f9585f);
                        i9 = 1;
                        break;
                    case 20:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9609w = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f9609w);
                        i9 = 1;
                        break;
                    case 21:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9579c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, lVar.f9579c);
                        i9 = 1;
                        break;
                    case 22:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        int i17 = typedArrayObtainStyledAttributes.getInt(index2, nVar.f9622a);
                        nVar.f9622a = i17;
                        nVar.f9622a = iArr[i17];
                        i9 = 1;
                        break;
                    case 23:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9577b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, lVar.f9577b);
                        i9 = 1;
                        break;
                    case 24:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9555F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9555F);
                        i9 = 1;
                        break;
                    case 25:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9589h = f(typedArrayObtainStyledAttributes, index2, lVar.f9589h);
                        i9 = 1;
                        break;
                    case 26:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9591i = f(typedArrayObtainStyledAttributes, index2, lVar.f9591i);
                        i9 = 1;
                        break;
                    case 27:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9554E = typedArrayObtainStyledAttributes.getInt(index2, lVar.f9554E);
                        i9 = 1;
                        break;
                    case 28:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9556G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9556G);
                        i9 = 1;
                        break;
                    case 29:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.j = f(typedArrayObtainStyledAttributes, index2, lVar.j);
                        i9 = 1;
                        break;
                    case 30:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.k = f(typedArrayObtainStyledAttributes, index2, lVar.k);
                        i9 = 1;
                        break;
                    case 31:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9559K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9559K);
                        i9 = 1;
                        break;
                    case 32:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9605s = f(typedArrayObtainStyledAttributes, index2, lVar.f9605s);
                        i9 = 1;
                        break;
                    case 33:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9606t = f(typedArrayObtainStyledAttributes, index2, lVar.f9606t);
                        i9 = 1;
                        break;
                    case 34:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.H);
                        i9 = 1;
                        break;
                    case 35:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9596m = f(typedArrayObtainStyledAttributes, index2, lVar.f9596m);
                        i9 = 1;
                        break;
                    case 36:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9595l = f(typedArrayObtainStyledAttributes, index2, lVar.f9595l);
                        i9 = 1;
                        break;
                    case 37:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9610x = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f9610x);
                        i9 = 1;
                        break;
                    case 38:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        kVar.f9543a = typedArrayObtainStyledAttributes.getResourceId(index2, kVar.f9543a);
                        i9 = 1;
                        break;
                    case 39:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9569U = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f9569U);
                        i9 = 1;
                        break;
                    case 40:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9568T = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f9568T);
                        i9 = 1;
                        break;
                    case 41:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9570V = typedArrayObtainStyledAttributes.getInt(index2, lVar.f9570V);
                        i9 = 1;
                        break;
                    case 42:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9571W = typedArrayObtainStyledAttributes.getInt(index2, lVar.f9571W);
                        i9 = 1;
                        break;
                    case 43:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        nVar.f9624c = typedArrayObtainStyledAttributes.getFloat(index2, nVar.f9624c);
                        i9 = 1;
                        break;
                    case 44:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9636l = true;
                        oVar.f9637m = typedArrayObtainStyledAttributes.getDimension(index2, oVar.f9637m);
                        i9 = 1;
                        break;
                    case 45:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9628b = typedArrayObtainStyledAttributes.getFloat(index2, oVar.f9628b);
                        i9 = 1;
                        break;
                    case 46:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9629c = typedArrayObtainStyledAttributes.getFloat(index2, oVar.f9629c);
                        i9 = 1;
                        break;
                    case 47:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9630d = typedArrayObtainStyledAttributes.getFloat(index2, oVar.f9630d);
                        i9 = 1;
                        break;
                    case 48:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9631e = typedArrayObtainStyledAttributes.getFloat(index2, oVar.f9631e);
                        i9 = 1;
                        break;
                    case 49:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9632f = typedArrayObtainStyledAttributes.getDimension(index2, oVar.f9632f);
                        i9 = 1;
                        break;
                    case 50:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9633g = typedArrayObtainStyledAttributes.getDimension(index2, oVar.f9633g);
                        i9 = 1;
                        break;
                    case 51:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9635i = typedArrayObtainStyledAttributes.getDimension(index2, oVar.f9635i);
                        i9 = 1;
                        break;
                    case 52:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.j = typedArrayObtainStyledAttributes.getDimension(index2, oVar.j);
                        i9 = 1;
                        break;
                    case 53:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.k = typedArrayObtainStyledAttributes.getDimension(index2, oVar.k);
                        i9 = 1;
                        break;
                    case 54:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9572X = typedArrayObtainStyledAttributes.getInt(index2, lVar.f9572X);
                        i9 = 1;
                        break;
                    case 55:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9573Y = typedArrayObtainStyledAttributes.getInt(index2, lVar.f9573Y);
                        i9 = 1;
                        break;
                    case 56:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9574Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9574Z);
                        i9 = 1;
                        break;
                    case 57:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9576a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9576a0);
                        i9 = 1;
                        break;
                    case 58:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9578b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9578b0);
                        i9 = 1;
                        break;
                    case 59:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9580c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9580c0);
                        i9 = 1;
                        break;
                    case 60:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        oVar.f9627a = typedArrayObtainStyledAttributes.getFloat(index2, oVar.f9627a);
                        i9 = 1;
                        break;
                    case 61:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9612z = f(typedArrayObtainStyledAttributes, index2, lVar.f9612z);
                        i9 = 1;
                        break;
                    case 62:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9550A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9550A);
                        i9 = 1;
                        break;
                    case 63:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        lVar.f9551B = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f9551B);
                        i9 = 1;
                        break;
                    case 64:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        mVar.f9613a = f(typedArrayObtainStyledAttributes, index2, mVar.f9613a);
                        i9 = 1;
                        break;
                    case 65:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        str3 = str6;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type != 3) {
                            String str9 = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            mVar.getClass();
                            i9 = 1;
                        } else {
                            typedArrayObtainStyledAttributes.getString(index2);
                            mVar.getClass();
                            i9 = 1;
                        }
                        break;
                    case 66:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        mVar.getClass();
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 67:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        mVar.f9617e = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f9617e);
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 68:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        nVar.f9625d = typedArrayObtainStyledAttributes.getFloat(index2, nVar.f9625d);
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 69:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        lVar.f9582d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 70:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        lVar.f9584e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 71:
                        i7 = indexCount2;
                        str = str7;
                        str2 = str8;
                        Log.e(str6, str);
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 72:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9586f0 = typedArrayObtainStyledAttributes.getInt(index2, lVar.f9586f0);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 73:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9588g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9588g0);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 74:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9593j0 = typedArrayObtainStyledAttributes.getString(index2);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 75:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9599n0 = typedArrayObtainStyledAttributes.getBoolean(index2, lVar.f9599n0);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 76:
                        i7 = indexCount2;
                        str2 = str8;
                        mVar.f9615c = typedArrayObtainStyledAttributes.getInt(index2, mVar.f9615c);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 77:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9594k0 = typedArrayObtainStyledAttributes.getString(index2);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 78:
                        i7 = indexCount2;
                        str2 = str8;
                        nVar.f9623b = typedArrayObtainStyledAttributes.getInt(index2, nVar.f9623b);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 79:
                        i7 = indexCount2;
                        str2 = str8;
                        mVar.f9616d = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f9616d);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 80:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.l0 = typedArrayObtainStyledAttributes.getBoolean(index2, lVar.l0);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 81:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9597m0 = typedArrayObtainStyledAttributes.getBoolean(index2, lVar.f9597m0);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 82:
                        i7 = indexCount2;
                        str2 = str8;
                        mVar.f9614b = typedArrayObtainStyledAttributes.getInteger(index2, mVar.f9614b);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 83:
                        i7 = indexCount2;
                        str2 = str8;
                        oVar.f9634h = f(typedArrayObtainStyledAttributes, index2, oVar.f9634h);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 84:
                        i7 = indexCount2;
                        str2 = str8;
                        mVar.f9619g = typedArrayObtainStyledAttributes.getInteger(index2, mVar.f9619g);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 85:
                        i7 = indexCount2;
                        str2 = str8;
                        mVar.f9618f = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f9618f);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 86:
                        i7 = indexCount2;
                        str2 = str8;
                        int i18 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i18 == 1) {
                            mVar.f9621i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i18 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            mVar.f9620h = string2;
                            if (string2.indexOf("/") > 0) {
                                mVar.f9621i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, mVar.f9621i);
                        }
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 87:
                        i7 = indexCount2;
                        str2 = str8;
                        Log.w(str6, "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        str2 = str8;
                        StringBuilder sb3 = new StringBuilder(str2);
                        i7 = indexCount2;
                        sb3.append(Integer.toHexString(index2));
                        sb3.append("   ");
                        sb3.append(sparseIntArray.get(index2));
                        Log.w(str6, sb3.toString());
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 91:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9603q = f(typedArrayObtainStyledAttributes, index2, lVar.f9603q);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 92:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9604r = f(typedArrayObtainStyledAttributes, index2, lVar.f9604r);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 93:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9560L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9560L);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 94:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9567S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, lVar.f9567S);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 95:
                        i7 = indexCount2;
                        str2 = str8;
                        g(lVar, typedArrayObtainStyledAttributes, index2, 0);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 96:
                        i7 = indexCount2;
                        str2 = str8;
                        g(lVar, typedArrayObtainStyledAttributes, index2, 1);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                    case 97:
                        i7 = indexCount2;
                        str2 = str8;
                        lVar.f9601o0 = typedArrayObtainStyledAttributes.getInt(index2, lVar.f9601o0);
                        str = str7;
                        str3 = str6;
                        i9 = 1;
                        break;
                }
                i16 += i9;
                indexCount2 = i7;
                str8 = str2;
                String str10 = str;
                i15 = i9;
                str6 = str3;
                str7 = str10;
            }
            if (lVar.f9593j0 != null) {
                lVar.f9592i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return kVar;
    }

    public static int f(TypedArray typedArray, int i7, int i9) {
        int resourceId = typedArray.getResourceId(i7, i9);
        return resourceId == -1 ? typedArray.getInt(i7, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.p.g(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void h(d dVar, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            byte b8 = -1;
            int i7 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST)) {
                    b8 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    b8 = 1;
                }
                i7 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i7);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i7, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f5 = Float.parseFloat(strSubstring3);
                        float f10 = Float.parseFloat(strSubstring4);
                        if (f5 > 0.0f && f10 > 0.0f) {
                            if (b8 == 1) {
                                Math.abs(f10 / f5);
                            } else {
                                Math.abs(f5 / f10);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        dVar.f9452G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        int i7;
        HashMap map;
        String strL;
        int i9;
        String resourceEntryName;
        p pVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = pVar.f9643c;
        HashSet<Integer> hashSet = new HashSet(map2.keySet());
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id))) {
                StringBuilder sb2 = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb2.append(resourceEntryName);
                Log.w("ConstraintSet", sb2.toString());
            } else {
                if (pVar.f9642b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (map2.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        k kVar = (k) map2.get(Integer.valueOf(id));
                        if (kVar != null) {
                            if (childAt instanceof Barrier) {
                                l lVar = kVar.f9546d;
                                lVar.f9590h0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(lVar.f9586f0);
                                barrier.setMargin(lVar.f9588g0);
                                barrier.setAllowsGoneWidget(lVar.f9599n0);
                                int[] iArr = lVar.f9592i0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = lVar.f9593j0;
                                    if (str != null) {
                                        int[] iArrC = c(barrier, str);
                                        lVar.f9592i0 = iArrC;
                                        barrier.setReferencedIds(iArrC);
                                    }
                                }
                            }
                            d dVar = (d) childAt.getLayoutParams();
                            dVar.a();
                            kVar.a(dVar);
                            HashMap map3 = kVar.f9548f;
                            Class<?> cls = childAt.getClass();
                            for (String str2 : map3.keySet()) {
                                a aVar = (a) map3.get(str2);
                                if (aVar.f9431a) {
                                    map = map3;
                                    strL = str2;
                                } else {
                                    strL = Z1.a.l("set", str2);
                                    map = map3;
                                }
                                try {
                                    switch (AbstractC4428f.d(aVar.f9432b)) {
                                        case 0:
                                            i9 = childCount;
                                            cls.getMethod(strL, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar.f9433c));
                                            break;
                                        case 1:
                                            i9 = childCount;
                                            cls.getMethod(strL, Float.TYPE).invoke(childAt, Float.valueOf(aVar.f9434d));
                                            break;
                                        case 2:
                                            i9 = childCount;
                                            cls.getMethod(strL, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar.f9437g));
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(strL, Drawable.class);
                                            i9 = childCount;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(aVar.f9437g);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e2) {
                                                e = e2;
                                                StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k(" Custom Attribute \"", str2, "\" not found on ");
                                                sbK.append(cls.getName());
                                                Log.e("TransitionLayout", sbK.toString(), e);
                                            } catch (NoSuchMethodException e10) {
                                                e = e10;
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + strL, e);
                                            } catch (InvocationTargetException e11) {
                                                e = e11;
                                                StringBuilder sbK2 = com.mbridge.msdk.video.bt.component.e.k(" Custom Attribute \"", str2, "\" not found on ");
                                                sbK2.append(cls.getName());
                                                Log.e("TransitionLayout", sbK2.toString(), e);
                                            }
                                            break;
                                        case 4:
                                            cls.getMethod(strL, CharSequence.class).invoke(childAt, aVar.f9435e);
                                            i9 = childCount;
                                            break;
                                        case 5:
                                            cls.getMethod(strL, Boolean.TYPE).invoke(childAt, Boolean.valueOf(aVar.f9436f));
                                            i9 = childCount;
                                            break;
                                        case 6:
                                            cls.getMethod(strL, Float.TYPE).invoke(childAt, Float.valueOf(aVar.f9434d));
                                            i9 = childCount;
                                            break;
                                        case 7:
                                            cls.getMethod(strL, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar.f9433c));
                                            i9 = childCount;
                                            break;
                                        default:
                                            i9 = childCount;
                                            break;
                                    }
                                } catch (IllegalAccessException e12) {
                                    e = e12;
                                    i9 = childCount;
                                } catch (NoSuchMethodException e13) {
                                    e = e13;
                                    i9 = childCount;
                                } catch (InvocationTargetException e14) {
                                    e = e14;
                                    i9 = childCount;
                                }
                                map3 = map;
                                childCount = i9;
                            }
                            i7 = childCount;
                            childAt.setLayoutParams(dVar);
                            n nVar = kVar.f9544b;
                            if (nVar.f9623b == 0) {
                                childAt.setVisibility(nVar.f9622a);
                            }
                            childAt.setAlpha(nVar.f9624c);
                            o oVar = kVar.f9547e;
                            childAt.setRotation(oVar.f9627a);
                            childAt.setRotationX(oVar.f9628b);
                            childAt.setRotationY(oVar.f9629c);
                            childAt.setScaleX(oVar.f9630d);
                            childAt.setScaleY(oVar.f9631e);
                            if (oVar.f9634h != -1) {
                                if (((View) childAt.getParent()).findViewById(oVar.f9634h) != null) {
                                    float bottom = (r1.getBottom() + r1.getTop()) / 2.0f;
                                    float right = (r1.getRight() + r1.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(right - childAt.getLeft());
                                        childAt.setPivotY(bottom - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(oVar.f9632f)) {
                                    childAt.setPivotX(oVar.f9632f);
                                }
                                if (!Float.isNaN(oVar.f9633g)) {
                                    childAt.setPivotY(oVar.f9633g);
                                }
                            }
                            childAt.setTranslationX(oVar.f9635i);
                            childAt.setTranslationY(oVar.j);
                            childAt.setTranslationZ(oVar.k);
                            if (oVar.f9636l) {
                                childAt.setElevation(oVar.f9637m);
                            }
                        }
                    } else {
                        i7 = childCount;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i10++;
                pVar = this;
                childCount = i7;
            }
            i7 = childCount;
            i10++;
            pVar = this;
            childCount = i7;
        }
        int i11 = childCount;
        for (Integer num : hashSet) {
            k kVar2 = (k) map2.get(num);
            if (kVar2 != null) {
                l lVar2 = kVar2.f9546d;
                if (lVar2.f9590h0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = lVar2.f9592i0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str3 = lVar2.f9593j0;
                        if (str3 != null) {
                            int[] iArrC2 = c(barrier2, str3);
                            lVar2.f9592i0 = iArrC2;
                            barrier2.setReferencedIds(iArrC2);
                        }
                    }
                    barrier2.setType(lVar2.f9586f0);
                    barrier2.setMargin(lVar2.f9588g0);
                    d dVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.k();
                    kVar2.a(dVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, dVarGenerateDefaultLayoutParams);
                }
                if (lVar2.f9575a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    d dVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    kVar2.a(dVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, dVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i12 = 0; i12 < i11; i12++) {
            View childAt2 = constraintLayout.getChildAt(i12);
            if (childAt2 instanceof b) {
                ((b) childAt2).f(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i7;
        HashMap map;
        HashMap map2;
        p pVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map3 = pVar.f9643c;
        map3.clear();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = constraintLayout.getChildAt(i9);
            d dVar = (d) childAt.getLayoutParams();
            int id = childAt.getId();
            if (pVar.f9642b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map3.containsKey(Integer.valueOf(id))) {
                map3.put(Integer.valueOf(id), new k());
            }
            k kVar = (k) map3.get(Integer.valueOf(id));
            if (kVar == null) {
                i7 = childCount;
                map = map3;
            } else {
                HashMap map4 = pVar.f9641a;
                HashMap map5 = new HashMap();
                Class<?> cls = childAt.getClass();
                for (String str : map4.keySet()) {
                    a aVar = (a) map4.get(str);
                    int i10 = childCount;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map2 = map3;
                            try {
                                map5.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            } catch (IllegalAccessException e2) {
                                e = e2;
                                StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k(" Custom Attribute \"", str, "\" not found on ");
                                sbK.append(cls.getName());
                                Log.e("TransitionLayout", sbK.toString(), e);
                            } catch (NoSuchMethodException e10) {
                                e = e10;
                                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                            } catch (InvocationTargetException e11) {
                                e = e11;
                                StringBuilder sbK2 = com.mbridge.msdk.video.bt.component.e.k(" Custom Attribute \"", str, "\" not found on ");
                                sbK2.append(cls.getName());
                                Log.e("TransitionLayout", sbK2.toString(), e);
                            }
                        } else {
                            map2 = map3;
                            map5.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e12) {
                        e = e12;
                        map2 = map3;
                    } catch (NoSuchMethodException e13) {
                        e = e13;
                        map2 = map3;
                    } catch (InvocationTargetException e14) {
                        e = e14;
                        map2 = map3;
                    }
                    childCount = i10;
                    map3 = map2;
                }
                i7 = childCount;
                map = map3;
                kVar.f9548f = map5;
                kVar.f9543a = id;
                int i11 = dVar.f9479e;
                l lVar = kVar.f9546d;
                lVar.f9589h = i11;
                lVar.f9591i = dVar.f9481f;
                lVar.j = dVar.f9483g;
                lVar.k = dVar.f9485h;
                lVar.f9595l = dVar.f9487i;
                lVar.f9596m = dVar.j;
                lVar.f9598n = dVar.k;
                lVar.f9600o = dVar.f9491l;
                lVar.f9602p = dVar.f9492m;
                lVar.f9603q = dVar.f9494n;
                lVar.f9604r = dVar.f9496o;
                lVar.f9605s = dVar.f9502s;
                lVar.f9606t = dVar.f9503t;
                lVar.f9607u = dVar.f9504u;
                lVar.f9608v = dVar.f9505v;
                lVar.f9609w = dVar.f9450E;
                lVar.f9610x = dVar.f9451F;
                lVar.f9611y = dVar.f9452G;
                lVar.f9612z = dVar.f9498p;
                lVar.f9550A = dVar.f9500q;
                lVar.f9551B = dVar.f9501r;
                lVar.f9552C = dVar.f9464T;
                lVar.f9553D = dVar.f9465U;
                lVar.f9554E = dVar.f9466V;
                lVar.f9585f = dVar.f9475c;
                lVar.f9581d = dVar.f9471a;
                lVar.f9583e = dVar.f9473b;
                lVar.f9577b = ((ViewGroup.MarginLayoutParams) dVar).width;
                lVar.f9579c = ((ViewGroup.MarginLayoutParams) dVar).height;
                lVar.f9555F = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
                lVar.f9556G = ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                lVar.H = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
                lVar.f9557I = ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
                lVar.f9560L = dVar.f9449D;
                lVar.f9568T = dVar.f9453I;
                lVar.f9569U = dVar.H;
                lVar.f9571W = dVar.f9455K;
                lVar.f9570V = dVar.f9454J;
                lVar.l0 = dVar.f9467W;
                lVar.f9597m0 = dVar.f9468X;
                lVar.f9572X = dVar.f9456L;
                lVar.f9573Y = dVar.f9457M;
                lVar.f9574Z = dVar.f9460P;
                lVar.f9576a0 = dVar.f9461Q;
                lVar.f9578b0 = dVar.f9458N;
                lVar.f9580c0 = dVar.f9459O;
                lVar.f9582d0 = dVar.f9462R;
                lVar.f9584e0 = dVar.f9463S;
                lVar.f9594k0 = dVar.f9469Y;
                lVar.f9562N = dVar.f9507x;
                lVar.f9564P = dVar.f9509z;
                lVar.f9561M = dVar.f9506w;
                lVar.f9563O = dVar.f9508y;
                lVar.f9566R = dVar.f9446A;
                lVar.f9565Q = dVar.f9447B;
                lVar.f9567S = dVar.f9448C;
                lVar.f9601o0 = dVar.f9470Z;
                lVar.f9558J = dVar.getMarginEnd();
                lVar.f9559K = dVar.getMarginStart();
                int visibility = childAt.getVisibility();
                n nVar = kVar.f9544b;
                nVar.f9622a = visibility;
                nVar.f9624c = childAt.getAlpha();
                float rotation = childAt.getRotation();
                o oVar = kVar.f9547e;
                oVar.f9627a = rotation;
                oVar.f9628b = childAt.getRotationX();
                oVar.f9629c = childAt.getRotationY();
                oVar.f9630d = childAt.getScaleX();
                oVar.f9631e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    oVar.f9632f = pivotX;
                    oVar.f9633g = pivotY;
                }
                oVar.f9635i = childAt.getTranslationX();
                oVar.j = childAt.getTranslationY();
                oVar.k = childAt.getTranslationZ();
                if (oVar.f9636l) {
                    oVar.f9637m = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    lVar.f9599n0 = barrier.getAllowsGoneWidget();
                    lVar.f9592i0 = barrier.getReferencedIds();
                    lVar.f9586f0 = barrier.getType();
                    lVar.f9588g0 = barrier.getMargin();
                }
            }
            i9++;
            pVar = this;
            childCount = i7;
            map3 = map;
        }
    }

    public final void e(Context context, int i7) {
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    k kVarD = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        kVarD.f9546d.f9575a = true;
                    }
                    this.f9643c.put(Integer.valueOf(kVarD.f9543a), kVarD);
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i7, e2);
        } catch (XmlPullParserException e10) {
            Log.e("ConstraintSet", "Error parsing resource: " + i7, e10);
        }
    }
}
