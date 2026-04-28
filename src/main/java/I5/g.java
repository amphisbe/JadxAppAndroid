package I5;

import B.RunnableC0324a;
import C1.p;
import M.AbstractC0561e0;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.kuaishou.weapon.p0.t;
import i2.C3666a;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p2.C4192d;
import p2.o;
import t2.InterfaceC4438e;
import z0.C4737b;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements i1.c, InterfaceC4438e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4047e;

    public g(r2.a aVar, p2.i iVar, int i7, boolean z3) {
        this.f4043a = 3;
        this.f4046d = aVar;
        this.f4047e = iVar;
        this.f4044b = i7;
        this.f4045c = z3;
        if (i7 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // t2.InterfaceC4438e
    public void a() {
        r2.a aVar = (r2.a) this.f4046d;
        Drawable drawable = aVar.f36874b.getDrawable();
        p2.i iVar = (p2.i) this.f4047e;
        boolean z3 = iVar instanceof o;
        C3666a c3666a = new C3666a(drawable, iVar.a(), iVar.b().f35867C, this.f4044b, (z3 && ((o) iVar).f35915g) ? false : true, this.f4045c);
        if (z3) {
            aVar.f(c3666a);
        } else if (iVar instanceof C4192d) {
            aVar.f(c3666a);
        }
    }

    @Override // E0.c
    public void b(i1.e eVar) {
        A0.b.g(!this.f4045c);
        A0.b.g(this.f4044b == 1);
        A0.b.e(((i1.e) this.f4046d) == eVar);
        this.f4044b = 2;
    }

    public void c(int i7) {
        Object obj = this.f4046d;
        Object obj2 = this.f4047e;
        switch (this.f4043a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj2;
                WeakReference weakReference = bottomSheetBehavior.f20114U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f4044b = i7;
                    if (!this.f4045c) {
                        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                        ((View) bottomSheetBehavior.f20114U.get()).postOnAnimation((p) obj);
                        this.f4045c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj2;
                WeakReference weakReference2 = sideSheetBehavior.f20309p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f4044b = i7;
                    if (!this.f4045c) {
                        WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                        ((View) sideSheetBehavior.f20309p.get()).postOnAnimation((RunnableC0324a) obj);
                        this.f4045c = true;
                    }
                    break;
                }
                break;
        }
    }

    @Override // E0.c
    public Object dequeueInputBuffer() {
        A0.b.g(!this.f4045c);
        if (this.f4044b != 0) {
            return null;
        }
        this.f4044b = 1;
        return (i1.e) this.f4046d;
    }

    @Override // E0.c
    public M0.a dequeueOutputBuffer() {
        A0.b.g(!this.f4045c);
        if (this.f4044b == 2) {
            ArrayDeque arrayDeque = (ArrayDeque) this.f4047e;
            if (!arrayDeque.isEmpty()) {
                M0.a aVar = (M0.a) arrayDeque.removeFirst();
                i1.e eVar = (i1.e) this.f4046d;
                if (eVar.f(4)) {
                    aVar.a(4);
                } else {
                    long j = eVar.f2061f;
                    ByteBuffer byteBuffer = eVar.f2059d;
                    byteBuffer.getClass();
                    byte[] bArrArray = byteBuffer.array();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArrArray, 0, bArrArray.length);
                    parcelObtain.setDataPosition(0);
                    Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                    parcelObtain.recycle();
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(t.j);
                    parcelableArrayList.getClass();
                    aVar.p(eVar.f2061f, new M0.b(j, A0.b.l(C4737b.f39863s, parcelableArrayList)), 0L);
                }
                eVar.o();
                this.f4044b = 0;
                return aVar;
            }
        }
        return null;
    }

    @Override // E0.c
    public void flush() {
        A0.b.g(!this.f4045c);
        ((i1.e) this.f4046d).o();
        this.f4044b = 0;
    }

    @Override // E0.c
    public void release() {
        this.f4045c = true;
    }

    @Override // i1.c
    public void setPositionUs(long j) {
    }

    public g() {
        this.f4043a = 1;
        this.f4046d = new i1.e(1);
        this.f4047e = new ArrayDeque();
        for (int i7 = 0; i7 < 2; i7++) {
            ((ArrayDeque) this.f4047e).addFirst(new M0.a(this, 0));
        }
        this.f4044b = 0;
    }

    public g(SideSheetBehavior sideSheetBehavior) {
        this.f4043a = 2;
        this.f4047e = sideSheetBehavior;
        this.f4046d = new RunnableC0324a(this, 11);
    }

    public g(BottomSheetBehavior bottomSheetBehavior) {
        this.f4043a = 0;
        this.f4047e = bottomSheetBehavior;
        this.f4046d = new p(this, 3);
    }
}
