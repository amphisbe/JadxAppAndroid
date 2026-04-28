package c4;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import b4.AbstractC0868b0;
import b4.F2;
import com.example.shortsky.modules.search.SearchActivity;
import com.formal.shortsky.R;
import h0.InterfaceC3566e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1067o implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12111b;

    public /* synthetic */ C1067o(Object obj, int i7) {
        this.f12110a = i7;
        this.f12111b = obj;
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(int i7, int i9, int i10, CharSequence charSequence) {
    }

    private final void d(int i7, int i9, int i10, CharSequence charSequence) {
    }

    private final void e(int i7, int i9, int i10, CharSequence charSequence) {
    }

    private final void f(int i7, int i9, int i10, CharSequence charSequence) {
    }

    private final void g(int i7, int i9, int i10, CharSequence charSequence) {
    }

    private final void h(int i7, int i9, int i10, CharSequence charSequence) {
    }

    private final void i(int i7, int i9, int i10, CharSequence charSequence) {
    }

    private final void j(int i7, int i9, int i10, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Object obj = this.f12111b;
        switch (this.f12110a) {
            case 0:
                C1068p c1068p = (C1068p) obj;
                if (String.valueOf(editable).length() != 0) {
                    ((AbstractC0868b0) c1068p.getBinding()).f11122v.setImageResource(R.drawable.pop_bind_icon_email_current);
                } else {
                    ((AbstractC0868b0) c1068p.getBinding()).f11122v.setImageResource(R.drawable.pop_bind_icon_email_default);
                }
                break;
            case 1:
                y yVar = (y) obj;
                yVar.getInputHandler().a(new x(editable, yVar, null));
                break;
            case 2:
            case 3:
                break;
            default:
                boolean z3 = String.valueOf(editable).length() == 0;
                int i7 = SearchActivity.f19370e;
                SearchActivity searchActivity = (SearchActivity) obj;
                ImageView clear = ((F2) searchActivity.j()).f10704s;
                Intrinsics.checkNotNullExpressionValue(clear, "clear");
                clear.setVisibility(z3 ? 8 : 0);
                if (z3) {
                    searchActivity.u(false);
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
        int i11 = this.f12110a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
        switch (this.f12110a) {
            case 2:
                InterfaceC3566e interfaceC3566e = (InterfaceC3566e) this.f12111b;
                if (interfaceC3566e != null) {
                    interfaceC3566e.a();
                }
                break;
            case 3:
                SearchView searchView = (SearchView) this.f12111b;
                Editable text = searchView.f9354p.getText();
                searchView.f9346a0 = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.x(!zIsEmpty);
                int i11 = 8;
                if (searchView.f9344V && !searchView.f9337O && zIsEmpty) {
                    searchView.f9359u.setVisibility(8);
                    i11 = 0;
                }
                searchView.f9361w.setVisibility(i11);
                searchView.t();
                searchView.w();
                if (searchView.f9333K != null && !TextUtils.equals(charSequence, searchView.f9345W)) {
                    searchView.f9333K.a(charSequence.toString());
                }
                searchView.f9345W = charSequence.toString();
                break;
        }
    }
}
