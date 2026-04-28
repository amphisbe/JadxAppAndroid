package A0;

import D2.B;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.model.UnlockModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import f4.C3444J;
import i.C3649c;
import i.C3650d;
import i.C3651e;
import i.C3652f;
import i.DialogInterfaceC3653g;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m.DialogInterfaceOnKeyListenerC3889n;

/* JADX INFO: loaded from: classes.dex */
public class o implements N.t, J0.u, P2.a, N3.a, n2.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f52b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f53c;

    public /* synthetic */ o(int i7, int i9, Object obj) {
        this.f51a = i9;
        this.f53c = obj;
        this.f52b = i7;
    }

    @Override // n2.i
    public synchronized void a(int i7) {
        if (i7 >= 10 && i7 != 20) {
            g();
        }
    }

    @Override // n2.i
    public synchronized n2.c b(n2.b bVar) {
        try {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.f53c).get(bVar);
            n2.c cVar = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    break;
                }
                n2.g gVar = (n2.g) arrayList.get(i7);
                Bitmap bitmap = (Bitmap) gVar.f34888b.get();
                n2.c cVar2 = bitmap != null ? new n2.c(bitmap, gVar.f34889c) : null;
                if (cVar2 != null) {
                    cVar = cVar2;
                    break;
                }
                i7++;
            }
            int i9 = this.f52b;
            this.f52b = i9 + 1;
            if (i9 >= 10) {
                g();
            }
            return cVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // n2.i
    public synchronized void c(n2.b bVar, Bitmap bitmap, Map map, int i7) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f53c;
            Object arrayList = linkedHashMap.get(bVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(bVar, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            n2.g gVar = new n2.g(iIdentityHashCode, new WeakReference(bitmap), map, i7);
            int size = arrayList2.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    arrayList2.add(gVar);
                    break;
                }
                n2.g gVar2 = (n2.g) arrayList2.get(i9);
                if (i7 < gVar2.f34890d) {
                    i9++;
                } else if (gVar2.f34887a == iIdentityHashCode && gVar2.f34888b.get() == bitmap) {
                    arrayList2.set(i9, gVar);
                } else {
                    arrayList2.add(i9, gVar);
                }
            }
            int i10 = this.f52b;
            this.f52b = i10 + 1;
            if (i10 >= 10) {
                g();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // J0.u
    public boolean d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public void e(long j) {
        int i7 = this.f52b;
        long[] jArr = (long[]) this.f53c;
        if (i7 == jArr.length) {
            this.f53c = Arrays.copyOf(jArr, i7 * 2);
        }
        long[] jArr2 = (long[]) this.f53c;
        int i9 = this.f52b;
        this.f52b = i9 + 1;
        jArr2[i9] = j;
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.n0(adInfoModel);
    }

    public void g() {
        WeakReference weakReference;
        this.f52b = 0;
        Iterator it = ((LinkedHashMap) this.f53c).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                n2.g gVar = (n2.g) K9.t.E0(arrayList);
                if (((gVar == null || (weakReference = gVar.f34888b) == null) ? null : (Bitmap) weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i7 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    int i10 = i9 - i7;
                    if (((n2.g) arrayList.get(i10)).f34888b.get() == null) {
                        arrayList.remove(i10);
                        i7++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // J0.u
    public int getCodecCount() {
        if (((MediaCodecInfo[]) this.f53c) == null) {
            this.f53c = new MediaCodecList(this.f52b).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f53c).length;
    }

    @Override // J0.u
    public MediaCodecInfo getCodecInfoAt(int i7) {
        if (((MediaCodecInfo[]) this.f53c) == null) {
            this.f53c = new MediaCodecList(this.f52b).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f53c)[i7];
    }

    @Override // J0.u
    public boolean h(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public DialogInterfaceC3653g i() {
        C3650d c3650d = (C3650d) this.f53c;
        DialogInterfaceC3653g dialogInterfaceC3653g = new DialogInterfaceC3653g(c3650d.f33004a, this.f52b);
        View view = c3650d.f33008e;
        C3652f c3652f = dialogInterfaceC3653g.f33050f;
        if (view != null) {
            c3652f.f33046w = view;
        } else {
            CharSequence charSequence = c3650d.f33007d;
            if (charSequence != null) {
                c3652f.f33029d = charSequence;
                TextView textView = c3652f.f33044u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c3650d.f33006c;
            if (drawable != null) {
                c3652f.f33042s = drawable;
                ImageView imageView = c3652f.f33043t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c3652f.f33043t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = c3650d.f33009f;
        if (charSequence2 != null) {
            c3652f.f33030e = charSequence2;
            TextView textView2 = c3652f.f33045v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = c3650d.f33010g;
        if (charSequence3 != null) {
            c3652f.c(-1, charSequence3, c3650d.f33011h);
        }
        CharSequence charSequence4 = c3650d.f33012i;
        if (charSequence4 != null) {
            c3652f.c(-2, charSequence4, c3650d.j);
        }
        if (c3650d.f33014m != null || c3650d.f33015n != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c3650d.f33005b.inflate(c3652f.f33020A, (ViewGroup) null);
            int i7 = c3650d.f33018q ? c3652f.f33021B : c3652f.f33022C;
            Object obj = c3650d.f33015n;
            ?? c3651e = obj;
            if (obj == null) {
                c3651e = new C3651e(c3650d.f33004a, i7, R.id.text1, c3650d.f33014m);
            }
            c3652f.f33047x = c3651e;
            c3652f.f33048y = c3650d.f33019r;
            if (c3650d.f33016o != null) {
                alertController$RecycleListView.setOnItemClickListener(new C3649c(c3650d, c3652f));
            }
            if (c3650d.f33018q) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c3652f.f33031f = alertController$RecycleListView;
        }
        EditText editText = c3650d.f33017p;
        if (editText != null) {
            c3652f.f33032g = editText;
            c3652f.f33033h = false;
        }
        dialogInterfaceC3653g.setCancelable(true);
        dialogInterfaceC3653g.setCanceledOnTouchOutside(true);
        dialogInterfaceC3653g.setOnCancelListener(c3650d.k);
        dialogInterfaceC3653g.setOnDismissListener(null);
        DialogInterfaceOnKeyListenerC3889n dialogInterfaceOnKeyListenerC3889n = c3650d.f33013l;
        if (dialogInterfaceOnKeyListenerC3889n != null) {
            dialogInterfaceC3653g.setOnKeyListener(dialogInterfaceOnKeyListenerC3889n);
        }
        return dialogInterfaceC3653g;
    }

    public void j(int i7, int i9) {
        int i10 = i9 + i7;
        char[] cArr = (char[]) this.f53c;
        if (cArr.length <= i10) {
            int i11 = i7 * 2;
            if (i10 < i11) {
                i10 = i11;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i10);
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(this, newSize)");
            this.f53c = cArrCopyOf;
        }
    }

    public synchronized void k() {
        this.f52b++;
    }

    @Override // P2.a
    public B l(B b8, B2.h hVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) b8.get()).compress((Bitmap.CompressFormat) this.f53c, this.f52b, byteArrayOutputStream);
        b8.recycle();
        return new K2.A(byteArrayOutputStream.toByteArray());
    }

    public long m(int i7) {
        if (i7 >= 0 && i7 < this.f52b) {
            return ((long[]) this.f53c)[i7];
        }
        int i9 = this.f52b;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Invalid index ");
        sb2.append(i7);
        sb2.append(", size is ");
        sb2.append(i9);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public long n(R0.k kVar) {
        u uVar = (u) this.f53c;
        int i7 = 0;
        kVar.peekFully(uVar.f70c, 0, 1, false);
        int i9 = uVar.f70c[0] & 255;
        if (i9 == 0) {
            return Long.MIN_VALUE;
        }
        int i10 = 128;
        int i11 = 0;
        while ((i9 & i10) == 0) {
            i10 >>= 1;
            i11++;
        }
        int i12 = i9 & (~i10);
        kVar.peekFully(uVar.f70c, 1, i11, false);
        while (i7 < i11) {
            i7++;
            i12 = (uVar.f70c[i7] & 255) + (i12 << 8);
        }
        this.f52b = i11 + 1 + this.f52b;
        return i12;
    }

    @Override // N3.a
    public void o(AdInfoModel ad, boolean z3) {
        UnlockModel unlockModelD;
        Intrinsics.checkNotNullParameter(ad, "ad");
        DramaPlayActivity dramaPlayActivity = (DramaPlayActivity) this.f53c;
        dramaPlayActivity.l().f31833h = true;
        int i7 = this.f52b;
        if (z3) {
            C3444J c3444jW = dramaPlayActivity.l();
            c3444jW.f31831f++;
            unlockModelD = c3444jW.d(i7);
        } else {
            unlockModelD = dramaPlayActivity.l().d(i7);
        }
        if (unlockModelD != null) {
            DramaPlayActivity.u(dramaPlayActivity, unlockModelD);
        }
    }

    public void p() {
        Gb.c cVar = Gb.c.f3416a;
        char[] array = (char[]) this.f53c;
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (cVar) {
            int i7 = Gb.c.f3418c;
            if (array.length + i7 < Gb.c.f3419d) {
                Gb.c.f3418c = i7 + array.length;
                Gb.c.f3417b.addLast(array);
            }
        }
    }

    @Override // N.t
    public boolean perform(View view, N.l lVar) {
        ((BottomSheetBehavior) this.f53c).I(this.f52b);
        return true;
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String str) {
        com.bumptech.glide.d.k0(adInfoModel, str);
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    public o s(int i7, DialogInterface.OnClickListener onClickListener) {
        C3650d c3650d = (C3650d) this.f53c;
        c3650d.f33012i = c3650d.f33004a.getText(i7);
        c3650d.j = onClickListener;
        return this;
    }

    @Override // J0.u
    public boolean secureDecodersExplicit() {
        return true;
    }

    @Override // N3.a
    public void t(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.h0(adInfoModel);
    }

    public String toString() {
        switch (this.f51a) {
            case 4:
                return new String((char[]) this.f53c, 0, this.f52b);
            default:
                return super.toString();
        }
    }

    public void u(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        j(this.f52b, length);
        text.getChars(0, text.length(), (char[]) this.f53c, this.f52b);
        this.f52b += length;
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.m0(adInfoModel);
    }

    @Override // N3.a
    public void w(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.g0(adInfoModel);
    }

    public /* synthetic */ o(int i7, boolean z3) {
        this.f51a = i7;
    }

    public /* synthetic */ o(Object[] objArr, int i7, int i9) {
        this.f51a = i9;
        this.f52b = i7;
        this.f53c = objArr;
    }

    public o(int i7) {
        this.f51a = i7;
        switch (i7) {
            case 8:
                this.f53c = Bitmap.CompressFormat.JPEG;
                this.f52b = 100;
                break;
            case 9:
            case 12:
            case 13:
            default:
                this.f53c = new long[32];
                break;
            case 10:
                this.f52b = 0;
                break;
            case 11:
                this.f53c = new u(8);
                break;
            case 14:
                this.f53c = new LinkedHashMap();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(Context context) {
        this(context, DialogInterfaceC3653g.f(context, 0));
        this.f51a = 13;
    }

    public o(Context context, int i7) {
        this.f51a = 13;
        this.f53c = new C3650d(new ContextThemeWrapper(context, DialogInterfaceC3653g.f(context, i7)));
        this.f52b = i7;
    }

    public o(boolean z3, boolean z7) {
        this.f51a = 7;
        this.f52b = (z3 || z7) ? 1 : 0;
    }
}
