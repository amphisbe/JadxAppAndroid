package q3;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.N;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import androidx.view.MediatorLiveData;
import androidx.view.ViewModelLazy;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.formal.shortsky.R;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import dc.C3333d;
import f.AbstractC3412c;
import h4.C3596a;
import i4.C3670a;
import i4.C3677h;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mb.AbstractC3930a;
import n.X0;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lq3/y;", "Landroidx/fragment/app/Fragment;", "Ln/X0;", "<init>", "()V", "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransactionPayloadFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransactionPayloadFragment.kt\ncom/chuckerteam/chucker/internal/ui/transaction/TransactionPayloadFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,530:1\n172#2,9:531\n256#3,2:540\n87#4:542\n74#4,4:543\n*S KotlinDebug\n*F\n+ 1 TransactionPayloadFragment.kt\ncom/chuckerteam/chucker/internal/ui/transaction/TransactionPayloadFragment\n*L\n49#1:531,9\n348#1:540,2\n357#1:542\n357#1:543,4\n*E\n"})
public final class y extends Fragment implements X0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ViewModelLazy f36256E = new ViewModelLazy(Reflection.getOrCreateKotlinClass(H.class), new x(this, 0), new C3677h(8), new x(this, 1));

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Object f36257F = C8.a.k(J9.h.f4469c, new C4.i(this, 15));

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final AbstractC3412c f36258G;
    public D9.d H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final n f36259I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f36260J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f36261K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f36262L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final ArrayList f36263M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f36264N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public String f36265O;

    public y() {
        AbstractC3412c abstractC3412cRegisterForActivityResult = registerForActivityResult(new g.b("*/*"), new com.ss.ttvideoengine.strategy.f(this, 10));
        Intrinsics.checkNotNullExpressionValue(abstractC3412cRegisterForActivityResult, "registerForActivityResult(...)");
        this.f36258G = abstractC3412cRegisterForActivityResult;
        this.f36259I = new n(new Gb.k(0, this, y.class, "copyResponse", "copyResponse()V", 0, 4));
        this.f36260J = -256;
        this.f36261K = -65536;
        this.f36262L = -16711936;
        this.f36263M = new ArrayList();
        this.f36264N = -1;
        this.f36265O = "";
    }

    public static final C3333d d(y yVar, EnumC4255a enumC4255a, HttpTransaction httpTransaction) throws IOException {
        yVar.getClass();
        int iOrdinal = enumC4255a.ordinal();
        if (iOrdinal == 0) {
            String requestBody = httpTransaction.getRequestBody();
            if (requestBody == null) {
                throw new IOException("Transaction not ready");
            }
            byte[] bytes = requestBody.getBytes(AbstractC3930a.f34522a);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return U8.b.P(new ByteArrayInputStream(bytes));
        }
        if (iOrdinal != 1) {
            throw new A0.f();
        }
        String responseBody = httpTransaction.getResponseBody();
        if (responseBody == null) {
            throw new IOException("Transaction not ready");
        }
        byte[] bytes2 = responseBody.getBytes(AbstractC3930a.f34522a);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return U8.b.P(new ByteArrayInputStream(bytes2));
    }

    @Override // n.X0
    public final void a(String search) {
        Intrinsics.checkNotNullParameter(search, "newText");
        ArrayList arrayList = this.f36263M;
        arrayList.clear();
        this.f36265O = search;
        this.f36264N = -1;
        boolean zR = mb.u.R(search);
        int i7 = 0;
        n nVar = this.f36259I;
        if (zR || search.length() <= 1) {
            nVar.c();
            n(false);
        } else {
            int i9 = this.f36260J;
            int i10 = this.f36261K;
            nVar.getClass();
            Intrinsics.checkNotNullParameter(search, "newText");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = nVar.j;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                if (obj instanceof z) {
                    arrayList4.add(obj);
                }
            }
            Iterator it = K9.t.h1(arrayList4).iterator();
            while (true) {
                K9.B b8 = (K9.B) it;
                if (!b8.f4857b.hasNext()) {
                    break;
                }
                K9.A a3 = (K9.A) b8.next();
                z zVar = (z) a3.f4855b;
                SpannableStringBuilder spannableStringBuilder = zVar.f36266a;
                Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
                Intrinsics.checkNotNullParameter(search, "input");
                Pattern patternCompile = Pattern.compile(search, 2);
                Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
                lb.q qVarV = lb.k.V(new mb.j(patternCompile).a(spannableStringBuilder, i7), new C3670a(19));
                ArrayList startIndices = new ArrayList();
                Intrinsics.checkNotNullParameter(qVarV, "<this>");
                Intrinsics.checkNotNullParameter(startIndices, "destination");
                Iterator it2 = qVarV.iterator();
                while (true) {
                    lb.p pVar = (lb.p) it2;
                    if (!pVar.hasNext()) {
                        break;
                    } else {
                        startIndices.add(pVar.next());
                    }
                }
                boolean zIsEmpty = startIndices.isEmpty();
                int i11 = a3.f4854a;
                if (!zIsEmpty) {
                    Iterator it3 = startIndices.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(new m(i11 + 1, ((Number) it3.next()).intValue()));
                    }
                    n.a(zVar.f36266a);
                    SpannableStringBuilder spannableStringBuilder2 = zVar.f36266a;
                    Intrinsics.checkNotNullParameter(spannableStringBuilder2, "<this>");
                    Intrinsics.checkNotNullParameter(search, "search");
                    Intrinsics.checkNotNullParameter(startIndices, "startIndices");
                    int length = search.length();
                    Iterator it4 = startIndices.iterator();
                    while (it4.hasNext()) {
                        S3.b.f(((Number) it4.next()).intValue(), length, i9, i10, spannableStringBuilder2);
                    }
                    Intrinsics.checkNotNullParameter(spannableStringBuilder2, "<set-?>");
                    zVar.f36266a = spannableStringBuilder2;
                    nVar.notifyItemChanged(i11 + 1);
                } else if (n.a(zVar.f36266a) > 0) {
                    nVar.notifyItemChanged(i11 + 1);
                }
                i7 = 0;
            }
            if (arrayList2.isEmpty()) {
                nVar.c();
                n(false);
            } else {
                arrayList.addAll(arrayList2);
            }
        }
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new t(this, null), 3);
    }

    @Override // n.X0
    public final boolean b(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return false;
    }

    public final void e(String str, String str2, String str3) {
        N activity = getActivity();
        Object systemService = activity != null ? activity.getSystemService("clipboard") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str2, str));
        Toast.makeText(getActivity(), str3, 1).show();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    public final EnumC4255a l() {
        return (EnumC4255a) this.f36257F.getValue();
    }

    public final H m() {
        return (H) this.f36256E.getValue();
    }

    public final void n(boolean z3) {
        D9.d dVar = this.H;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
            dVar = null;
        }
        LinearLayoutCompat rootSearchSummary = (LinearLayoutCompat) dVar.f1540e;
        Intrinsics.checkNotNullExpressionValue(rootSearchSummary, "rootSearchSummary");
        rootSearchSummary.setVisibility(z3 ? 0 : 8);
    }

    public final void o(boolean z3) {
        View currentFocus;
        N activity = getActivity();
        Object systemService = activity != null ? activity.getSystemService("input_method") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (inputMethodManager.isAcceptingText()) {
            N activity2 = getActivity();
            if (activity2 != null && (currentFocus = activity2.getCurrentFocus()) != null) {
                currentFocus.clearFocus();
            }
            View view = getView();
            inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
        }
        ArrayList arrayList = this.f36263M;
        if (arrayList.isEmpty()) {
            return;
        }
        p(z3 ? (this.f36264N + 1) % arrayList.size() : Math.abs(arrayList.size() + (this.f36264N - 1)) % arrayList.size());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.f36260J = C.h.getColor(context, R.color.chucker_background_span_color);
        this.f36261K = C.h.getColor(context, R.color.chucker_foreground_span_color);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreateOptionsMenu(android.view.Menu r8, android.view.MenuInflater r9) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.y.onCreateOptionsMenu(android.view.Menu, android.view.MenuInflater):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.chucker_fragment_transaction_payload, viewGroup, false);
        int i7 = R.id.emptyPayloadImage;
        if (((ImageView) com.bumptech.glide.c.l(R.id.emptyPayloadImage, viewInflate)) != null) {
            i7 = R.id.emptyPayloadTextView;
            TextView textView = (TextView) com.bumptech.glide.c.l(R.id.emptyPayloadTextView, viewInflate);
            if (textView != null) {
                i7 = R.id.emptyStateGroup;
                Group group = (Group) com.bumptech.glide.c.l(R.id.emptyStateGroup, viewInflate);
                if (group != null) {
                    i7 = R.id.loadingProgress;
                    CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) com.bumptech.glide.c.l(R.id.loadingProgress, viewInflate);
                    if (circularProgressIndicator != null) {
                        i7 = R.id.payloadRecyclerView;
                        RecyclerView recyclerView = (RecyclerView) com.bumptech.glide.c.l(R.id.payloadRecyclerView, viewInflate);
                        if (recyclerView != null) {
                            i7 = R.id.rootSearchSummary;
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) com.bumptech.glide.c.l(R.id.rootSearchSummary, viewInflate);
                            if (linearLayoutCompat != null) {
                                i7 = R.id.searchNavButton;
                                ImageButton imageButton = (ImageButton) com.bumptech.glide.c.l(R.id.searchNavButton, viewInflate);
                                if (imageButton != null) {
                                    i7 = R.id.searchNavButtonUp;
                                    ImageButton imageButton2 = (ImageButton) com.bumptech.glide.c.l(R.id.searchNavButtonUp, viewInflate);
                                    if (imageButton2 != null) {
                                        i7 = R.id.searchSummary;
                                        TextView textView2 = (TextView) com.bumptech.glide.c.l(R.id.searchSummary, viewInflate);
                                        if (textView2 != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                            this.H = new D9.d(constraintLayout, textView, group, circularProgressIndicator, recyclerView, linearLayoutCompat, imageButton, imageButton2, textView2);
                                            Intrinsics.checkNotNullExpressionValue(constraintLayout, "getRoot(...)");
                                            return constraintLayout;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i7)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        D9.d dVar = this.H;
        D9.d dVar2 = null;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
            dVar = null;
        }
        RecyclerView recyclerView = (RecyclerView) dVar.f1539d;
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(this.f36259I);
        MediatorLiveData mediatorLiveData = m().f36191f;
        MediatorLiveData other = m().f36192g;
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        o3.n.a(mediatorLiveData, other, new B4.d(20)).observe(getViewLifecycleOwner(), new C3596a(this, 5));
        D9.d dVar3 = this.H;
        if (dVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
            dVar3 = null;
        }
        final int i7 = 0;
        ((ImageButton) dVar3.f1541f).setOnClickListener(new View.OnClickListener(this) { // from class: q3.r

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y f36233b;

            {
                this.f36233b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i7) {
                    case 0:
                        this.f36233b.o(true);
                        break;
                    default:
                        this.f36233b.o(false);
                        break;
                }
            }
        });
        D9.d dVar4 = this.H;
        if (dVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
        } else {
            dVar2 = dVar4;
        }
        final int i9 = 1;
        ((ImageButton) dVar2.f1542g).setOnClickListener(new View.OnClickListener(this) { // from class: q3.r

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y f36233b;

            {
                this.f36233b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i9) {
                    case 0:
                        this.f36233b.o(true);
                        break;
                    default:
                        this.f36233b.o(false);
                        break;
                }
            }
        });
    }

    public final void p(int i7) {
        ArrayList arrayList = this.f36263M;
        m mVar = (m) K9.t.F0(this.f36264N, arrayList);
        if (mVar != null) {
            String str = this.f36265O;
            this.f36259I.b(mVar.f36224a, mVar.f36225b, this.f36260J, this.f36261K, str);
        }
        this.f36264N = i7;
        m mVar2 = (m) K9.t.F0(i7, arrayList);
        if (mVar2 != null) {
            String str2 = this.f36265O;
            this.f36259I.b(mVar2.f36224a, mVar2.f36225b, this.f36262L, this.f36261K, str2);
            int size = arrayList.size();
            int i9 = i7 + 1;
            D9.d dVar = this.H;
            D9.d dVar2 = null;
            if (dVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
                dVar = null;
            }
            TextView textView = (TextView) dVar.f1543h;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            StyleSpan styleSpan = new StyleSpan(1);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) (i9 + " / " + size));
            spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
            textView.setText(spannableStringBuilder);
            n(true);
            D9.d dVar3 = this.H;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
            } else {
                dVar2 = dVar3;
            }
            ((RecyclerView) dVar2.f1539d).smoothScrollToPosition(mVar2.f36224a);
            this.f36264N = i7;
        }
    }
}
