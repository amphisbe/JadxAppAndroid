package u2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import m.AbstractC3879d;
import p2.C4190b;
import q2.C4246c;
import q2.C4248e;
import q2.InterfaceC4250g;
import t.AbstractC4428f;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: u2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4493e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4190b f37760a = new C4190b();

    public static final boolean a(p2.h hVar) {
        ImageView imageView;
        int iD = AbstractC4428f.d(hVar.f35890y);
        if (iD == 0) {
            return false;
        }
        if (iD != 1) {
            if (iD != 2) {
                throw new A0.f();
            }
            InterfaceC4250g interfaceC4250g = hVar.f35884s;
            if (!(interfaceC4250g instanceof C4246c)) {
                r2.b bVar = hVar.f35870c;
                if (!(bVar instanceof r2.a) || !(interfaceC4250g instanceof C4248e) || (imageView = ((r2.a) bVar).f36874b) == null || imageView != ((C4248e) interfaceC4250g).f36170a) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final Drawable b(p2.h hVar, Integer num, Drawable drawable) {
        if (num == null) {
            return drawable;
        }
        if (num.intValue() == 0) {
            return null;
        }
        Context context = hVar.f35868a;
        int iIntValue = num.intValue();
        Drawable drawableO = AbstractC4550a.o(context, iIntValue);
        if (drawableO != null) {
            return drawableO;
        }
        throw new IllegalStateException(AbstractC3879d.k(iIntValue, "Invalid resource ID: ").toString());
    }
}
