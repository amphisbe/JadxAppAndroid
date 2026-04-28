package com.facebook.login;

import C1.C0357c;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C0756d0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.N;
import com.facebook.C1135a;
import com.formal.shortsky.R;
import com.vungle.ads.internal.ui.AdActivity;
import f.AbstractC3412c;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/login/v;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class v extends Fragment {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f19921E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public r f19922F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public u f19923G;
    public AbstractC3412c H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public View f19924I;

    public final u l() {
        u uVar = this.f19923G;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loginClient");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i7, int i9, Intent intent) {
        super.onActivityResult(i7, i9, intent);
        l().i(i7, i9, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        u uVar = bundle == null ? null : (u) bundle.getParcelable("loginClient");
        if (uVar == null) {
            Intrinsics.checkNotNullParameter(this, "fragment");
            uVar = new u();
            uVar.f19912b = -1;
            if (uVar.f19913c != null) {
                throw new com.facebook.p("Can't set fragment once it is already set.");
            }
            uVar.f19913c = this;
        } else {
            if (uVar.f19913c != null) {
                throw new com.facebook.p("Can't set fragment once it is already set.");
            }
            uVar.f19913c = this;
        }
        this.f19923G = uVar;
        l().f19914d = new F0.r(this, 21);
        N activity = getActivity();
        if (activity == null) {
            return;
        }
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity != null) {
            this.f19921E = callingActivity.getPackageName();
        }
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.f19922F = (r) bundleExtra.getParcelable(AdActivity.REQUEST_KEY_EXTRA);
        }
        AbstractC3412c abstractC3412cRegisterForActivityResult = registerForActivityResult(new C0756d0(3), new F0.r(new C0357c(2, this, activity), 22));
        Intrinsics.checkNotNullExpressionValue(abstractC3412cRegisterForActivityResult, "registerForActivityResult(\n            ActivityResultContracts.StartActivityForResult(),\n            getLoginMethodHandlerCallback(activity))");
        this.H = abstractC3412cRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.com_facebook_login_fragment, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById<View>(R.id.com_facebook_login_fragment_progress_bar)");
        this.f19924I = viewFindViewById;
        l().f19915e = new Z6.a(this, 8);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        B bF = l().f();
        if (bF != null) {
            bF.b();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        View view = getView();
        View viewFindViewById = view == null ? null : view.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.f19921E == null) {
            Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
            N activity = getActivity();
            if (activity == null) {
                return;
            }
            activity.finish();
            return;
        }
        u uVarL = l();
        r request = this.f19922F;
        r rVar = uVarL.f19917g;
        if ((rVar == null || uVarL.f19912b < 0) && request != null) {
            if (rVar != null) {
                throw new com.facebook.p("Attempted to authorize while a request is pending.");
            }
            Date date = C1135a.f19453l;
            if (!android.support.v4.media.session.a.D() || uVarL.b()) {
                uVarL.f19917g = request;
                Intrinsics.checkNotNullParameter(request, "request");
                ArrayList arrayList = new ArrayList();
                boolean zA = request.a();
                q qVar = request.f19882a;
                if (!zA) {
                    if (qVar.f19876a) {
                        arrayList.add(new n(uVarL));
                    }
                    if (!com.facebook.v.f19963n && qVar.f19877b) {
                        arrayList.add(new p(uVarL));
                    }
                } else if (!com.facebook.v.f19963n && qVar.f19881f) {
                    arrayList.add(new o(uVarL));
                }
                if (qVar.f19880e) {
                    arrayList.add(new C3018c(uVarL));
                }
                if (qVar.f19878c) {
                    arrayList.add(new G(uVarL));
                }
                if (!request.a() && qVar.f19879d) {
                    arrayList.add(new l(uVarL));
                }
                Object[] array = arrayList.toArray(new B[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                uVarL.f19911a = (B[]) array;
                uVarL.j();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable("loginClient", l());
    }
}
