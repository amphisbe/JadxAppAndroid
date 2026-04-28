package y0;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Layout;
import h6.l0;
import i6.C3682a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m.AbstractC3879d;
import z0.C4737b;

/* JADX INFO: renamed from: y0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4652n implements InterfaceC4643e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39133a;

    public /* synthetic */ C4652n(int i7) {
        this.f39133a = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y0.InterfaceC4643e
    public InterfaceC4644f c(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        InterfaceC4644f rVar;
        Y y10;
        int i7;
        float f5;
        int i9;
        float f10;
        int i10;
        float f11;
        int i11;
        float f12;
        int i12;
        boolean z3 = true;
        switch (this.f39133a) {
            case 0:
                C4654p c4654p = new C4654p();
                if (bundle != null) {
                    ClassLoader classLoader = A0.b.class.getClassLoader();
                    int i13 = A0.A.f7a;
                    bundle.setClassLoader(classLoader);
                }
                String string = bundle.getString(Integer.toString(0, 36));
                C4655q c4655q = C4655q.f39162G;
                String str = c4655q.f39169a;
                if (string == null) {
                    string = str;
                }
                c4654p.f39138a = string;
                String string2 = bundle.getString(Integer.toString(1, 36));
                if (string2 == null) {
                    string2 = c4655q.f39170b;
                }
                c4654p.f39139b = string2;
                String string3 = bundle.getString(Integer.toString(2, 36));
                if (string3 == null) {
                    string3 = c4655q.f39171c;
                }
                c4654p.f39140c = string3;
                c4654p.f39141d = bundle.getInt(Integer.toString(3, 36), c4655q.f39172d);
                c4654p.f39142e = bundle.getInt(Integer.toString(4, 36), c4655q.f39173e);
                c4654p.f39143f = bundle.getInt(Integer.toString(5, 36), c4655q.f39174f);
                c4654p.f39144g = bundle.getInt(Integer.toString(6, 36), c4655q.f39175g);
                String string4 = bundle.getString(Integer.toString(7, 36));
                if (string4 == null) {
                    string4 = c4655q.f39177i;
                }
                c4654p.f39145h = string4;
                F f13 = (F) bundle.getParcelable(Integer.toString(8, 36));
                if (f13 == null) {
                    f13 = c4655q.j;
                }
                c4654p.f39146i = f13;
                String string5 = bundle.getString(Integer.toString(9, 36));
                if (string5 == null) {
                    string5 = c4655q.k;
                }
                c4654p.j = string5;
                String string6 = bundle.getString(Integer.toString(10, 36));
                if (string6 == null) {
                    string6 = c4655q.f39178l;
                }
                c4654p.k = string6;
                c4654p.f39147l = bundle.getInt(Integer.toString(11, 36), c4655q.f39179m);
                ArrayList arrayList = new ArrayList();
                int i14 = 0;
                while (true) {
                    String string7 = Integer.toString(12, 36);
                    String string8 = Integer.toString(i14, 36);
                    byte[] byteArray = bundle.getByteArray(AbstractC3879d.l(AbstractC3879d.g(AbstractC3879d.g(1, string7), string8), string7, "_", string8));
                    if (byteArray == null) {
                        c4654p.f39148m = arrayList;
                        c4654p.f39149n = (C4650l) bundle.getParcelable(Integer.toString(13, 36));
                        c4654p.f39150o = bundle.getLong(Integer.toString(14, 36), c4655q.f39182p);
                        c4654p.f39151p = bundle.getInt(Integer.toString(15, 36), c4655q.f39183q);
                        c4654p.f39152q = bundle.getInt(Integer.toString(16, 36), c4655q.f39184r);
                        c4654p.f39153r = bundle.getFloat(Integer.toString(17, 36), c4655q.f39185s);
                        c4654p.f39154s = bundle.getInt(Integer.toString(18, 36), c4655q.f39186t);
                        c4654p.f39155t = bundle.getFloat(Integer.toString(19, 36), c4655q.f39187u);
                        c4654p.f39156u = bundle.getByteArray(Integer.toString(20, 36));
                        c4654p.f39157v = bundle.getInt(Integer.toString(21, 36), c4655q.f39189w);
                        Bundle bundle4 = bundle.getBundle(Integer.toString(22, 36));
                        c4654p.f39158w = bundle4 == null ? null : new C4646h(bundle4.getInt(Integer.toString(0, 36), -1), bundle4.getInt(Integer.toString(1, 36), -1), bundle4.getInt(Integer.toString(2, 36), -1), bundle4.getByteArray(Integer.toString(3, 36)));
                        c4654p.f39159x = bundle.getInt(Integer.toString(23, 36), c4655q.f39191y);
                        c4654p.f39160y = bundle.getInt(Integer.toString(24, 36), c4655q.f39192z);
                        c4654p.f39161z = bundle.getInt(Integer.toString(25, 36), c4655q.f39163A);
                        c4654p.f39134A = bundle.getInt(Integer.toString(26, 36), c4655q.f39164B);
                        c4654p.f39135B = bundle.getInt(Integer.toString(27, 36), c4655q.f39165C);
                        c4654p.f39136C = bundle.getInt(Integer.toString(28, 36), c4655q.f39166D);
                        c4654p.f39137D = bundle.getInt(Integer.toString(29, 36), c4655q.f39167E);
                        return new C4655q(c4654p);
                    }
                    arrayList.add(byteArray);
                    i14++;
                }
                break;
            case 1:
                A0.b.e(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new r(bundle.getBoolean(Integer.toString(2, 36), false)) : new r();
            case 2:
                String string9 = bundle.getString(Integer.toString(0, 36), "");
                string9.getClass();
                Bundle bundle5 = bundle.getBundle(Integer.toString(1, 36));
                C4660w c4660w = bundle5 == null ? C4660w.f39212f : new C4660w(bundle5.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle5.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle5.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle5.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle5.getFloat(Integer.toString(4, 36), -3.4028235E38f));
                Bundle bundle6 = bundle.getBundle(Integer.toString(2, 36));
                C c5 = bundle6 == null ? C.f38937G : (C) C.H.c(bundle6);
                Bundle bundle7 = bundle.getBundle(Integer.toString(3, 36));
                return new C4663z(string9, bundle7 == null ? C4658u.f39206g : (C4658u) AbstractC4657t.f39200f.c(bundle7), null, c4660w, c5);
            case 3:
                C4656s c4656s = new C4656s();
                long j = bundle.getLong(Integer.toString(0, 36), 0L);
                A0.b.e(j >= 0);
                c4656s.f39195a = j;
                long j9 = bundle.getLong(Integer.toString(1, 36), Long.MIN_VALUE);
                if (j9 != Long.MIN_VALUE && j9 < 0) {
                    z3 = false;
                }
                A0.b.e(z3);
                c4656s.f39196b = j9;
                c4656s.f39197c = bundle.getBoolean(Integer.toString(2, 36), false);
                c4656s.f39198d = bundle.getBoolean(Integer.toString(3, 36), false);
                c4656s.f39199e = bundle.getBoolean(Integer.toString(4, 36), false);
                return new C4658u(c4656s);
            case 4:
                return new C4660w(bundle.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle.getFloat(Integer.toString(4, 36), -3.4028235E38f));
            case 5:
                B b8 = new B();
                b8.f38913a = bundle.getCharSequence(Integer.toString(0, 36));
                b8.f38914b = bundle.getCharSequence(Integer.toString(1, 36));
                b8.f38915c = bundle.getCharSequence(Integer.toString(2, 36));
                b8.f38916d = bundle.getCharSequence(Integer.toString(3, 36));
                b8.f38917e = bundle.getCharSequence(Integer.toString(4, 36));
                b8.f38918f = bundle.getCharSequence(Integer.toString(5, 36));
                b8.f38919g = bundle.getCharSequence(Integer.toString(6, 36));
                b8.f38920h = (Uri) bundle.getParcelable(Integer.toString(7, 36));
                byte[] byteArray2 = bundle.getByteArray(Integer.toString(10, 36));
                Integer numValueOf = bundle.containsKey(Integer.toString(29, 36)) ? Integer.valueOf(bundle.getInt(Integer.toString(29, 36))) : null;
                b8.k = byteArray2 == null ? null : (byte[]) byteArray2.clone();
                b8.f38922l = numValueOf;
                b8.f38923m = (Uri) bundle.getParcelable(Integer.toString(11, 36));
                b8.f38934x = bundle.getCharSequence(Integer.toString(22, 36));
                b8.f38935y = bundle.getCharSequence(Integer.toString(23, 36));
                b8.f38936z = bundle.getCharSequence(Integer.toString(24, 36));
                b8.f38910C = bundle.getCharSequence(Integer.toString(27, 36));
                b8.f38911D = bundle.getCharSequence(Integer.toString(28, 36));
                b8.f38912E = bundle.getBundle(Integer.toString(1000, 36));
                boolean zContainsKey = bundle.containsKey(Integer.toString(8, 36));
                C4652n c4652n = Q.f38996a;
                if (zContainsKey && (bundle3 = bundle.getBundle(Integer.toString(8, 36))) != null) {
                    b8.f38921i = (Q) c4652n.c(bundle3);
                }
                if (bundle.containsKey(Integer.toString(9, 36)) && (bundle2 = bundle.getBundle(Integer.toString(9, 36))) != null) {
                    b8.j = (Q) c4652n.c(bundle2);
                }
                if (bundle.containsKey(Integer.toString(12, 36))) {
                    b8.f38924n = Integer.valueOf(bundle.getInt(Integer.toString(12, 36)));
                }
                if (bundle.containsKey(Integer.toString(13, 36))) {
                    b8.f38925o = Integer.valueOf(bundle.getInt(Integer.toString(13, 36)));
                }
                if (bundle.containsKey(Integer.toString(14, 36))) {
                    b8.f38926p = Integer.valueOf(bundle.getInt(Integer.toString(14, 36)));
                }
                if (bundle.containsKey(Integer.toString(15, 36))) {
                    b8.f38927q = Boolean.valueOf(bundle.getBoolean(Integer.toString(15, 36)));
                }
                if (bundle.containsKey(Integer.toString(16, 36))) {
                    b8.f38928r = Integer.valueOf(bundle.getInt(Integer.toString(16, 36)));
                }
                if (bundle.containsKey(Integer.toString(17, 36))) {
                    b8.f38929s = Integer.valueOf(bundle.getInt(Integer.toString(17, 36)));
                }
                if (bundle.containsKey(Integer.toString(18, 36))) {
                    b8.f38930t = Integer.valueOf(bundle.getInt(Integer.toString(18, 36)));
                }
                if (bundle.containsKey(Integer.toString(19, 36))) {
                    b8.f38931u = Integer.valueOf(bundle.getInt(Integer.toString(19, 36)));
                }
                if (bundle.containsKey(Integer.toString(20, 36))) {
                    b8.f38932v = Integer.valueOf(bundle.getInt(Integer.toString(20, 36)));
                }
                if (bundle.containsKey(Integer.toString(21, 36))) {
                    b8.f38933w = Integer.valueOf(bundle.getInt(Integer.toString(21, 36)));
                }
                if (bundle.containsKey(Integer.toString(25, 36))) {
                    b8.f38908A = Integer.valueOf(bundle.getInt(Integer.toString(25, 36)));
                }
                if (bundle.containsKey(Integer.toString(26, 36))) {
                    b8.f38909B = Integer.valueOf(bundle.getInt(Integer.toString(26, 36)));
                }
                return new C(b8);
            case 6:
                A0.b.e(bundle.getInt(Integer.toString(0, 36), -1) == 1);
                float f14 = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                return f14 == -1.0f ? new I() : new I(f14);
            case 7:
                int i15 = bundle.getInt(Integer.toString(0, 36), -1);
                if (i15 == 0) {
                    A0.b.e(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                    if (bundle.getBoolean(Integer.toString(1, 36), false)) {
                        return new r(bundle.getBoolean(Integer.toString(2, 36), false));
                    }
                    rVar = new r();
                } else if (i15 == 1) {
                    A0.b.e(bundle.getInt(Integer.toString(0, 36), -1) == 1);
                    float f15 = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                    if (f15 != -1.0f) {
                        return new I(f15);
                    }
                    rVar = new I();
                } else {
                    if (i15 != 2) {
                        if (i15 != 3) {
                            throw new IllegalArgumentException(AbstractC4653o.a(44, i15, "Encountered unknown rating type: "));
                        }
                        A0.b.e(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                        return bundle.getBoolean(Integer.toString(1, 36), false) ? new T(bundle.getBoolean(Integer.toString(2, 36), false)) : new T();
                    }
                    A0.b.e(bundle.getInt(Integer.toString(0, 36), -1) == 2);
                    int i16 = bundle.getInt(Integer.toString(1, 36), 5);
                    float f16 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                    if (f16 != -1.0f) {
                        return new S(i16, f16);
                    }
                    rVar = new S(i16);
                }
                return rVar;
            case 8:
                A0.b.e(bundle.getInt(Integer.toString(0, 36), -1) == 2);
                int i17 = bundle.getInt(Integer.toString(1, 36), 5);
                float f17 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                return f17 == -1.0f ? new S(i17) : new S(i17, f17);
            case 9:
                A0.b.e(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new T(bundle.getBoolean(Integer.toString(2, 36), false)) : new T();
            case 10:
                int i18 = bundle.getInt(Integer.toString(0, 36), 0);
                long j10 = bundle.getLong(Integer.toString(1, 36), -9223372036854775807L);
                long j11 = bundle.getLong(Integer.toString(2, 36), 0L);
                boolean z7 = bundle.getBoolean(Integer.toString(3, 36));
                Bundle bundle8 = bundle.getBundle(Integer.toString(4, 36));
                C4640b c4640b = bundle8 != null ? (C4640b) C4640b.f39046h.c(bundle8) : C4640b.f39044f;
                V v10 = new V();
                v10.e(null, null, i18, j10, j11, c4640b, z7);
                return v10;
            case 11:
                Bundle bundle9 = bundle.getBundle(Integer.toString(1, 36));
                C4663z c4663z = bundle9 != null ? (C4663z) C4663z.f39221f.c(bundle9) : null;
                long j12 = bundle.getLong(Integer.toString(2, 36), -9223372036854775807L);
                long j13 = bundle.getLong(Integer.toString(3, 36), -9223372036854775807L);
                long j14 = bundle.getLong(Integer.toString(4, 36), -9223372036854775807L);
                boolean z10 = bundle.getBoolean(Integer.toString(5, 36), false);
                boolean z11 = bundle.getBoolean(Integer.toString(6, 36), false);
                Bundle bundle10 = bundle.getBundle(Integer.toString(7, 36));
                C4660w c4660w2 = bundle10 != null ? new C4660w(bundle10.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle10.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle10.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle10.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle10.getFloat(Integer.toString(4, 36), -3.4028235E38f)) : null;
                boolean z12 = bundle.getBoolean(Integer.toString(8, 36), false);
                long j15 = bundle.getLong(Integer.toString(9, 36), 0L);
                long j16 = bundle.getLong(Integer.toString(10, 36), -9223372036854775807L);
                int i19 = bundle.getInt(Integer.toString(11, 36), 0);
                int i20 = bundle.getInt(Integer.toString(12, 36), 0);
                long j17 = bundle.getLong(Integer.toString(13, 36), 0L);
                W w9 = new W();
                w9.b(W.f39009r, c4663z, j12, j13, j14, z10, z11, c4660w2, j15, j16, i19, i20, j17);
                w9.k = z12;
                return w9;
            case 12:
                C4652n c4652n2 = C4655q.H;
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(0, 36));
                h6.I i21 = h6.M.f32673b;
                return new Y((C4655q[]) ((h6.F) A0.b.m(c4652n2, parcelableArrayList, l0.f32726e)).toArray(new C4655q[0]));
            case 13:
                C4652n c4652n3 = Y.f39026d;
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                h6.I i22 = h6.M.f32673b;
                return new Z((Y[]) A0.b.m(c4652n3, parcelableArrayList2, l0.f32726e).toArray(new Y[0]));
            case 14:
                C4652n c4652n4 = b0.f39052c;
                ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                h6.I i23 = h6.M.f32673b;
                List listM = A0.b.m(c4652n4, parcelableArrayList3, l0.f32726e);
                B8.d dVar = new B8.d(4);
                for (int i24 = 0; i24 < listM.size(); i24++) {
                    b0 b0Var = (b0) listM.get(i24);
                    dVar.k(b0Var.f39053a, b0Var);
                }
                return new c0(dVar.c());
            case 15:
                Bundle bundle11 = bundle.getBundle(Integer.toString(0, 36));
                bundle11.getClass();
                C4652n c4652n5 = C4655q.H;
                ArrayList parcelableArrayList4 = bundle11.getParcelableArrayList(Integer.toString(0, 36));
                h6.I i25 = h6.M.f32673b;
                Y y11 = new Y((C4655q[]) A0.b.m(c4652n5, parcelableArrayList4, l0.f32726e).toArray(new C4655q[0]));
                int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
                if (intArray == null) {
                    return new b0(y11);
                }
                return new b0(y11, intArray.length == 0 ? Collections.emptyList() : new C3682a(intArray, 0, intArray.length));
            case 16:
                Bundle bundle12 = bundle.getBundle(Integer.toString(0, 36));
                if (bundle12 == null) {
                    y10 = null;
                } else {
                    C4652n c4652n6 = C4655q.H;
                    ArrayList parcelableArrayList5 = bundle12.getParcelableArrayList(Integer.toString(0, 36));
                    h6.I i26 = h6.M.f32673b;
                    y10 = new Y((C4655q[]) A0.b.m(c4652n6, parcelableArrayList5, l0.f32726e).toArray(new C4655q[0]));
                }
                y10.getClass();
                int[] intArray2 = bundle.getIntArray(Integer.toString(1, 36));
                int i27 = y10.f39027a;
                int[] iArr = new int[i27];
                if (intArray2 == null) {
                    intArray2 = iArr;
                }
                int i28 = bundle.getInt(Integer.toString(2, 36), -1);
                boolean[] booleanArray = bundle.getBooleanArray(Integer.toString(3, 36));
                boolean[] zArr = new boolean[i27];
                if (booleanArray == null) {
                    booleanArray = zArr;
                }
                return new f0(y10, intArray2, i28, booleanArray);
            default:
                CharSequence charSequence = bundle.getCharSequence(Integer.toString(0, 36));
                CharSequence charSequence2 = charSequence != null ? charSequence : null;
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(Integer.toString(1, 36));
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(Integer.toString(2, 36));
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(Integer.toString(3, 36));
                Bitmap bitmap2 = bitmap != null ? bitmap : null;
                if (bundle.containsKey(Integer.toString(4, 36)) && bundle.containsKey(Integer.toString(5, 36))) {
                    f5 = bundle.getFloat(Integer.toString(4, 36));
                    i7 = bundle.getInt(Integer.toString(5, 36));
                } else {
                    i7 = Integer.MIN_VALUE;
                    f5 = -3.4028235E38f;
                }
                int i29 = bundle.containsKey(Integer.toString(6, 36)) ? bundle.getInt(Integer.toString(6, 36)) : Integer.MIN_VALUE;
                float f18 = bundle.containsKey(Integer.toString(7, 36)) ? bundle.getFloat(Integer.toString(7, 36)) : -3.4028235E38f;
                int i30 = bundle.containsKey(Integer.toString(8, 36)) ? bundle.getInt(Integer.toString(8, 36)) : Integer.MIN_VALUE;
                if (bundle.containsKey(Integer.toString(10, 36)) && bundle.containsKey(Integer.toString(9, 36))) {
                    f10 = bundle.getFloat(Integer.toString(10, 36));
                    i9 = bundle.getInt(Integer.toString(9, 36));
                } else {
                    i9 = Integer.MIN_VALUE;
                    f10 = -3.4028235E38f;
                }
                if (bundle.containsKey(Integer.toString(11, 36))) {
                    f11 = bundle.getFloat(Integer.toString(11, 36));
                    i10 = 12;
                } else {
                    i10 = 12;
                    f11 = -3.4028235E38f;
                }
                if (bundle.containsKey(Integer.toString(i10, 36))) {
                    f12 = bundle.getFloat(Integer.toString(i10, 36));
                    i11 = 13;
                } else {
                    i11 = 13;
                    f12 = -3.4028235E38f;
                }
                if (bundle.containsKey(Integer.toString(i11, 36))) {
                    i12 = bundle.getInt(Integer.toString(i11, 36));
                } else {
                    i12 = -16777216;
                    z3 = false;
                }
                return new C4737b(charSequence2, alignment2, alignment4, bitmap2, f5, i7, i29, f18, i30, i9, f10, f11, f12, !bundle.getBoolean(Integer.toString(14, 36), false) ? false : z3, i12, bundle.containsKey(Integer.toString(15, 36)) ? bundle.getInt(Integer.toString(15, 36)) : Integer.MIN_VALUE, bundle.containsKey(Integer.toString(16, 36)) ? bundle.getFloat(Integer.toString(16, 36)) : 0.0f);
        }
    }
}
