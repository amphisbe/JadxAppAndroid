package k4;

import J9.A;
import c4.C1068p;
import com.hjq.toast.Toaster;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f33823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f33824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33826d;

    public /* synthetic */ n(String str, w wVar, String str2, int i7) {
        this.f33823a = str;
        this.f33824b = wVar;
        this.f33825c = str2;
        this.f33826d = i7;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        t8.f popup = (t8.f) obj;
        final String input = (String) obj2;
        final String cn = this.f33823a;
        Intrinsics.checkNotNullParameter(cn, "$cn");
        final w this$0 = this.f33824b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final String reward = this.f33825c;
        Intrinsics.checkNotNullParameter(reward, "$reward");
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(input, "email");
        Intrinsics.checkNotNullParameter(input, "email");
        Intrinsics.checkNotNullParameter("[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?", "pattern");
        Pattern nativePattern = Pattern.compile("[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?");
        Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
        Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
        Intrinsics.checkNotNullParameter(input, "input");
        if (nativePattern.matcher(input).matches()) {
            final int i7 = this.f33826d;
            new c4.u(input, cn, new W9.l() { // from class: k4.p
                @Override // W9.l
                public final Object invoke(Object obj3) {
                    t8.f view = (t8.f) obj3;
                    w this$02 = this$0;
                    Intrinsics.checkNotNullParameter(this$02, "this$0");
                    String reward2 = reward;
                    Intrinsics.checkNotNullParameter(reward2, "$reward");
                    String email = input;
                    Intrinsics.checkNotNullParameter(email, "$email");
                    String cn2 = cn;
                    Intrinsics.checkNotNullParameter(cn2, "$cn");
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.c();
                    this$02.getClass();
                    new C1068p(email, reward2, cn2, new n(cn2, this$02, reward2, i7), 16).q();
                    return A.f4453a;
                }
            }, new m(this$0, i7, input, 2)).q();
            popup.c();
        } else {
            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("bind_error_tips"));
        }
        return A.f4453a;
    }
}
