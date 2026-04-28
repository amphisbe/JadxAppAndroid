package D2;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseBooleanArray;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.gms.internal.play_billing.zze;
import com.google.android.gms.internal.play_billing.zzlk;
import i.C3641C;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import l5.C3844a;
import m.InterfaceC3900y;
import m.MenuC3888m;
import n.C3960e;
import n.C3968i;
import x6.C4600i;
import x6.InterfaceC4601j;
import y0.C4651m;

/* JADX INFO: loaded from: classes.dex */
public class F implements InterfaceC3900y, InterfaceC4601j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1255c;

    public /* synthetic */ F(int i7, Object obj, boolean z3) {
        this.f1253a = i7;
        this.f1255c = obj;
        this.f1254b = z3;
    }

    @Override // m.InterfaceC3900y
    public void a(MenuC3888m menuC3888m, boolean z3) {
        C3968i c3968i;
        if (this.f1254b) {
            return;
        }
        this.f1254b = true;
        C3641C c3641c = (C3641C) this.f1255c;
        ActionMenuView actionMenuView = c3641c.f32956a.f34780a.f9388a;
        if (actionMenuView != null && (c3968i = actionMenuView.f9291t) != null) {
            c3968i.j();
            C3960e c3960e = c3968i.f34737t;
            if (c3960e != null && c3960e.b()) {
                c3960e.f34440i.dismiss();
            }
        }
        c3641c.f32957b.onPanelClosed(108, menuC3888m);
        this.f1254b = false;
    }

    @Override // x6.InterfaceC4601j
    public void b(C4600i c4600i, int i7) {
        boolean z3 = this.f1254b;
        StringBuilder sb2 = (StringBuilder) this.f1255c;
        if (z3) {
            this.f1254b = false;
        } else {
            sb2.append(", ");
        }
        sb2.append(i7);
    }

    public void c(int i7) {
        A0.b.g(!this.f1254b);
        ((SparseBooleanArray) this.f1255c).append(i7, true);
    }

    public C4651m d() {
        A0.b.g(!this.f1254b);
        this.f1254b = true;
        return new C4651m((SparseBooleanArray) this.f1255c);
    }

    public boolean e() {
        return this.f1254b;
    }

    public void f() {
        this.f1254b = true;
    }

    @Override // m.InterfaceC3900y
    public boolean g(MenuC3888m menuC3888m) {
        ((C3641C) this.f1255c).f32957b.onMenuOpened(108, menuC3888m);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(java.lang.CharSequence r7, int r8) {
        /*
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L44
            if (r8 < 0) goto L44
            int r1 = r7.length()
            int r1 = r1 - r8
            if (r1 < 0) goto L44
            java.lang.Object r1 = r6.f1255c
            K.g r1 = (K.g) r1
            if (r1 != 0) goto L17
            boolean r7 = r6.e()
            return r7
        L17:
            r1 = 0
            r2 = 2
            r3 = r1
            r4 = r2
        L1b:
            if (r3 >= r8) goto L39
            if (r4 != r2) goto L39
            char r4 = r7.charAt(r3)
            byte r4 = java.lang.Character.getDirectionality(r4)
            D2.F r5 = K.h.f4601a
            if (r4 == 0) goto L36
            if (r4 == r0) goto L34
            if (r4 == r2) goto L34
            switch(r4) {
                case 14: goto L36;
                case 15: goto L36;
                case 16: goto L34;
                case 17: goto L34;
                default: goto L32;
            }
        L32:
            r4 = r2
            goto L37
        L34:
            r4 = r1
            goto L37
        L36:
            r4 = r0
        L37:
            int r3 = r3 + r0
            goto L1b
        L39:
            if (r4 == 0) goto L43
            if (r4 == r0) goto L42
            boolean r0 = r6.e()
            goto L43
        L42:
            r0 = r1
        L43:
            return r0
        L44:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.F.h(java.lang.CharSequence, int):boolean");
    }

    public void i() {
        this.f1254b = false;
    }

    public void j(byte b8) {
        ((A0.o) this.f1255c).u(String.valueOf(b8));
    }

    public void k(char c5) {
        A0.o oVar = (A0.o) this.f1255c;
        oVar.j(oVar.f52b, 1);
        char[] cArr = (char[]) oVar.f53c;
        int i7 = oVar.f52b;
        oVar.f52b = i7 + 1;
        cArr[i7] = c5;
    }

    public void l(int i7) {
        ((A0.o) this.f1255c).u(String.valueOf(i7));
    }

    public void m(long j) {
        ((A0.o) this.f1255c).u(String.valueOf(j));
    }

    public void n(String v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        ((A0.o) this.f1255c).u(v10);
    }

    public void o(short s3) {
        ((A0.o) this.f1255c).u(String.valueOf(s3));
    }

    public void p(String text) {
        byte b8;
        Intrinsics.checkNotNullParameter(text, "value");
        A0.o oVar = (A0.o) this.f1255c;
        Intrinsics.checkNotNullParameter(text, "text");
        oVar.j(oVar.f52b, text.length() + 2);
        char[] cArr = (char[]) oVar.f53c;
        int i7 = oVar.f52b;
        int i9 = i7 + 1;
        cArr[i7] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i9);
        int i10 = length + i9;
        int i11 = i9;
        while (i11 < i10) {
            char c5 = cArr[i11];
            byte[] bArr = Gb.z.f3484b;
            if (c5 < bArr.length && bArr[c5] != 0) {
                int length2 = text.length();
                for (int i12 = i11 - i9; i12 < length2; i12++) {
                    oVar.j(i11, 2);
                    char cCharAt = text.charAt(i12);
                    byte[] bArr2 = Gb.z.f3484b;
                    if (cCharAt >= bArr2.length || (b8 = bArr2[cCharAt]) == 0) {
                        int i13 = i11 + 1;
                        ((char[]) oVar.f53c)[i11] = cCharAt;
                        i11 = i13;
                    } else {
                        if (b8 == 1) {
                            String str = Gb.z.f3483a[cCharAt];
                            Intrinsics.checkNotNull(str);
                            oVar.j(i11, str.length());
                            str.getChars(0, str.length(), (char[]) oVar.f53c, i11);
                            int length3 = str.length() + i11;
                            oVar.f52b = length3;
                            i11 = length3;
                        } else {
                            char[] cArr2 = (char[]) oVar.f53c;
                            cArr2[i11] = '\\';
                            cArr2[i11 + 1] = (char) b8;
                            i11 += 2;
                            oVar.f52b = i11;
                        }
                    }
                }
                oVar.j(i11, 1);
                ((char[]) oVar.f53c)[i11] = '\"';
                oVar.f52b = i11 + 1;
                return;
            }
            i11++;
        }
        cArr[i10] = '\"';
        oVar.f52b = i10 + 1;
    }

    public synchronized void q(B b8, boolean z3) {
        try {
            if (this.f1254b || z3) {
                ((Handler) this.f1255c).obtainMessage(1, b8).sendToTarget();
            } else {
                this.f1254b = true;
                b8.recycle();
                this.f1254b = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void r() {
    }

    public void s() {
    }

    public void t(zzlk zzlkVar) {
        if (this.f1254b) {
            zze.zzl("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((A5.e) this.f1255c).y(new C3844a(zzlkVar, l5.c.f34142a), new com.facebook.appevents.l(18));
        } catch (Throwable unused) {
            zze.zzl("BillingLogger", "logging failed.");
        }
    }

    public String toString() {
        switch (this.f1253a) {
            case 4:
                return this.f1254b ? "FALL_THROUGH" : String.valueOf(this.f1255c);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ F(Object obj, int i7) {
        this.f1253a = i7;
        this.f1255c = obj;
    }

    public F(int i7) {
        this.f1253a = i7;
        switch (i7) {
            case 6:
                break;
            case 9:
                this.f1255c = new SparseBooleanArray();
                break;
            default:
                this.f1255c = new Handler(Looper.getMainLooper(), new E(0));
                break;
        }
    }

    public F(A0.o writer) {
        this.f1253a = 1;
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f1255c = writer;
        this.f1254b = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public F(K.g gVar, boolean z3) {
        this(gVar, 3);
        this.f1253a = 3;
        this.f1254b = z3;
    }

    public F(List descriptors, boolean z3) {
        this.f1253a = 8;
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        this.f1255c = descriptors;
        this.f1254b = z3;
    }

    public F(StringBuilder sb2) {
        this.f1253a = 7;
        this.f1255c = sb2;
        this.f1254b = true;
    }
}
