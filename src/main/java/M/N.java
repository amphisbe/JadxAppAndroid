package M;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class N extends L9.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5492e;

    public N(int i7, Class cls, int i9, int i10, int i11) {
        this.f5492e = i11;
        this.f5380a = i7;
        this.f5383d = cls;
        this.f5382c = i9;
        this.f5381b = i10;
    }

    @Override // L9.f
    public final Object e(View view) {
        switch (this.f5492e) {
            case 0:
                return Boolean.valueOf(X.d(view));
            case 1:
                return X.b(view);
            default:
                return Boolean.valueOf(X.c(view));
        }
    }

    @Override // L9.f
    public final void g(View view, Object obj) {
        switch (this.f5492e) {
            case 0:
                X.j(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                X.h(view, (CharSequence) obj);
                break;
            default:
                X.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // L9.f
    public final boolean j(Object obj, Object obj2) {
        switch (this.f5492e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
    }
}
