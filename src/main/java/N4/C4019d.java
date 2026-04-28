package n4;

import android.graphics.drawable.Drawable;
import androidx.cardview.widget.CardView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import n7.C4040b;
import q.C4233a;
import u5.C4496a;
import u5.C4497b;
import u5.EnumC4499d;

/* JADX INFO: renamed from: n4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4019d implements n7.e, q5.b, SuccessContinuation {
    public static String a(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (sb2.charAt(0) << 18) + ((length >= 2 ? sb2.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? sb2.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb2.charAt(3) : (char) 0);
        char c5 = (char) ((iCharAt >> 16) & 255);
        char c8 = (char) ((iCharAt >> 8) & 255);
        char c10 = (char) (iCharAt & 255);
        StringBuilder sb3 = new StringBuilder(3);
        sb3.append(c5);
        if (length >= 2) {
            sb3.append(c8);
        }
        if (length >= 3) {
            sb3.append(c10);
        }
        return sb3.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        J4.i.m(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    @Override // n7.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(B.I r12) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.C4019d.b(B.I):void");
    }

    public void c(androidx.viewpager.widget.b bVar, float f5) {
        C4233a c4233a = (C4233a) ((Drawable) bVar.f10326b);
        CardView cardView = (CardView) bVar.f10327c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f5 != c4233a.f36115e || c4233a.f36116f != useCompatPadding || c4233a.f36117g != preventCornerOverlap) {
            c4233a.f36115e = f5;
            c4233a.f36116f = useCompatPadding;
            c4233a.f36117g = preventCornerOverlap;
            c4233a.b(null);
            c4233a.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            bVar.p(0, 0, 0, 0);
            return;
        }
        C4233a c4233a2 = (C4233a) ((Drawable) bVar.f10326b);
        float f10 = c4233a2.f36115e;
        float f11 = c4233a2.f36111a;
        int iCeil = (int) Math.ceil(q.b.a(f10, f11, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(q.b.b(f10, f11, cardView.getPreventCornerOverlap()));
        bVar.p(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // I9.a
    public Object get() {
        C4040b c4040b = new C4040b();
        HashMap map = new HashMap();
        l5.c cVar = l5.c.f34142a;
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(cVar, new C4497b(30000L, SignalManager.TWENTY_FOUR_HOURS_MILLIS, setEmptySet));
        l5.c cVar2 = l5.c.f34144c;
        Set setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(cVar2, new C4497b(1000L, SignalManager.TWENTY_FOUR_HOURS_MILLIS, setEmptySet2));
        l5.c cVar3 = l5.c.f34143b;
        if (Collections.emptySet() == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(EnumC4499d.f37826b)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(cVar3, new C4497b(SignalManager.TWENTY_FOUR_HOURS_MILLIS, SignalManager.TWENTY_FOUR_HOURS_MILLIS, setUnmodifiableSet));
        if (map.keySet().size() < l5.c.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C4496a(c4040b, map);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }
}
