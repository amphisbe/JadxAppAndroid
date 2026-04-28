package k4;

import J9.A;
import c4.C1068p;
import com.hjq.toast.Toaster;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f33815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f33818e;

    public /* synthetic */ l(w wVar, String str, int i7, String str2, int i9) {
        this.f33814a = i9;
        this.f33815b = wVar;
        this.f33816c = str;
        this.f33817d = i7;
        this.f33818e = str2;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        t8.f view = (t8.f) obj;
        switch (this.f33814a) {
            case 0:
                final w this$0 = this.f33815b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String email = this.f33816c;
                Intrinsics.checkNotNullParameter(email, "$email");
                final String cn = this.f33818e;
                Intrinsics.checkNotNullParameter(cn, "$cn");
                Intrinsics.checkNotNullParameter(view, "view");
                view.c();
                this$0.getClass();
                final int i7 = this.f33817d;
                new C1068p(email, "", cn, new W9.p() { // from class: k4.o
                    @Override // W9.p
                    public final Object invoke(Object obj2, Object obj3) {
                        t8.f popup = (t8.f) obj2;
                        String input = (String) obj3;
                        String cn2 = cn;
                        Intrinsics.checkNotNullParameter(cn2, "$cn");
                        w this$02 = this$0;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(popup, "popup");
                        Intrinsics.checkNotNullParameter(input, "email");
                        Intrinsics.checkNotNullParameter(input, "email");
                        Intrinsics.checkNotNullParameter("[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?", "pattern");
                        Pattern nativePattern = Pattern.compile("[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?");
                        Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
                        Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
                        Intrinsics.checkNotNullParameter(input, "input");
                        if (nativePattern.matcher(input).matches()) {
                            int i9 = i7;
                            new c4.u(input, cn2, new l(this$02, input, i9, cn2, 0), new m(this$02, i9, input, 0)).q();
                            popup.c();
                        } else {
                            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("bind_error_tips"));
                        }
                        return A.f4453a;
                    }
                }, 16).q();
                break;
            default:
                final w this$02 = this.f33815b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                String email2 = this.f33816c;
                Intrinsics.checkNotNullParameter(email2, "$email");
                final String cn2 = this.f33818e;
                Intrinsics.checkNotNullParameter(cn2, "$cn");
                Intrinsics.checkNotNullParameter(view, "view");
                view.c();
                final int i9 = this.f33817d;
                new C1068p(email2, "", cn2, new W9.p() { // from class: k4.o
                    @Override // W9.p
                    public final Object invoke(Object obj2, Object obj3) {
                        t8.f popup = (t8.f) obj2;
                        String input = (String) obj3;
                        String cn22 = cn2;
                        Intrinsics.checkNotNullParameter(cn22, "$cn");
                        w this$022 = this$02;
                        Intrinsics.checkNotNullParameter(this$022, "this$0");
                        Intrinsics.checkNotNullParameter(popup, "popup");
                        Intrinsics.checkNotNullParameter(input, "email");
                        Intrinsics.checkNotNullParameter(input, "email");
                        Intrinsics.checkNotNullParameter("[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?", "pattern");
                        Pattern nativePattern = Pattern.compile("[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?");
                        Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
                        Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
                        Intrinsics.checkNotNullParameter(input, "input");
                        if (nativePattern.matcher(input).matches()) {
                            int i92 = i9;
                            new c4.u(input, cn22, new l(this$022, input, i92, cn22, 0), new m(this$022, i92, input, 0)).q();
                            popup.c();
                        } else {
                            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("bind_error_tips"));
                        }
                        return A.f4453a;
                    }
                }, 16).q();
                break;
        }
        return A.f4453a;
    }
}
