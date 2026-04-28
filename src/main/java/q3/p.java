package q3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import androidx.view.MediatorLiveData;
import androidx.view.MutableLiveData;
import androidx.view.ViewModelLazy;
import c3.C1033a;
import com.formal.shortsky.R;
import h4.C3596a;
import i4.C3677h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lq3/p;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransactionOverviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransactionOverviewFragment.kt\ncom/chuckerteam/chucker/internal/ui/transaction/TransactionOverviewFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,101:1\n172#2,9:102\n*S KotlinDebug\n*F\n+ 1 TransactionOverviewFragment.kt\ncom/chuckerteam/chucker/internal/ui/transaction/TransactionOverviewFragment\n*L\n18#1:102,9\n*E\n"})
public final class p extends Fragment {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ViewModelLazy f36229E = new ViewModelLazy(Reflection.getOrCreateKotlinClass(H.class), new o(this, 0), new C3677h(7), new o(this, 1));

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public C1033a f36230F;

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        menu.findItem(R.id.save_body).setVisible(false);
        ((H) this.f36229E.getValue()).f36189d.observe(getViewLifecycleOwner(), new C3596a(menu, 3));
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.chucker_fragment_transaction_overview, viewGroup, false);
        int i7 = R.id.barrierRequestSize;
        if (((Barrier) com.bumptech.glide.c.l(R.id.barrierRequestSize, viewInflate)) != null) {
            i7 = R.id.barrierRequestTime;
            if (((Barrier) com.bumptech.glide.c.l(R.id.barrierRequestTime, viewInflate)) != null) {
                i7 = R.id.barrierResponseSize;
                if (((Barrier) com.bumptech.glide.c.l(R.id.barrierResponseSize, viewInflate)) != null) {
                    i7 = R.id.barrierResponseTime;
                    if (((Barrier) com.bumptech.glide.c.l(R.id.barrierResponseTime, viewInflate)) != null) {
                        i7 = R.id.cipherSuite;
                        if (((TextView) com.bumptech.glide.c.l(R.id.cipherSuite, viewInflate)) != null) {
                            i7 = R.id.cipherSuiteGroup;
                            Group group = (Group) com.bumptech.glide.c.l(R.id.cipherSuiteGroup, viewInflate);
                            if (group != null) {
                                i7 = R.id.cipherSuiteValue;
                                TextView textView = (TextView) com.bumptech.glide.c.l(R.id.cipherSuiteValue, viewInflate);
                                if (textView != null) {
                                    i7 = R.id.duration;
                                    TextView textView2 = (TextView) com.bumptech.glide.c.l(R.id.duration, viewInflate);
                                    if (textView2 != null) {
                                        i7 = R.id.method;
                                        TextView textView3 = (TextView) com.bumptech.glide.c.l(R.id.method, viewInflate);
                                        if (textView3 != null) {
                                            i7 = R.id.overviewGuideline;
                                            if (((Guideline) com.bumptech.glide.c.l(R.id.overviewGuideline, viewInflate)) != null) {
                                                i7 = R.id.protocol;
                                                TextView textView4 = (TextView) com.bumptech.glide.c.l(R.id.protocol, viewInflate);
                                                if (textView4 != null) {
                                                    i7 = R.id.requestSize;
                                                    TextView textView5 = (TextView) com.bumptech.glide.c.l(R.id.requestSize, viewInflate);
                                                    if (textView5 != null) {
                                                        i7 = R.id.requestSizeLabel;
                                                        if (((TextView) com.bumptech.glide.c.l(R.id.requestSizeLabel, viewInflate)) != null) {
                                                            i7 = R.id.requestTime;
                                                            TextView textView6 = (TextView) com.bumptech.glide.c.l(R.id.requestTime, viewInflate);
                                                            if (textView6 != null) {
                                                                i7 = R.id.requestTimeLabel;
                                                                if (((TextView) com.bumptech.glide.c.l(R.id.requestTimeLabel, viewInflate)) != null) {
                                                                    i7 = R.id.response;
                                                                    TextView textView7 = (TextView) com.bumptech.glide.c.l(R.id.response, viewInflate);
                                                                    if (textView7 != null) {
                                                                        i7 = R.id.responseSize;
                                                                        TextView textView8 = (TextView) com.bumptech.glide.c.l(R.id.responseSize, viewInflate);
                                                                        if (textView8 != null) {
                                                                            i7 = R.id.responseSizeLabel;
                                                                            if (((TextView) com.bumptech.glide.c.l(R.id.responseSizeLabel, viewInflate)) != null) {
                                                                                i7 = R.id.responseTime;
                                                                                TextView textView9 = (TextView) com.bumptech.glide.c.l(R.id.responseTime, viewInflate);
                                                                                if (textView9 != null) {
                                                                                    i7 = R.id.responseTimeLabel;
                                                                                    if (((TextView) com.bumptech.glide.c.l(R.id.responseTimeLabel, viewInflate)) != null) {
                                                                                        i7 = R.id.ssl;
                                                                                        if (((TextView) com.bumptech.glide.c.l(R.id.ssl, viewInflate)) != null) {
                                                                                            i7 = R.id.sslGroup;
                                                                                            Group group2 = (Group) com.bumptech.glide.c.l(R.id.sslGroup, viewInflate);
                                                                                            if (group2 != null) {
                                                                                                i7 = R.id.sslValue;
                                                                                                TextView textView10 = (TextView) com.bumptech.glide.c.l(R.id.sslValue, viewInflate);
                                                                                                if (textView10 != null) {
                                                                                                    i7 = R.id.status;
                                                                                                    TextView textView11 = (TextView) com.bumptech.glide.c.l(R.id.status, viewInflate);
                                                                                                    if (textView11 != null) {
                                                                                                        i7 = R.id.tlsGroup;
                                                                                                        Group group3 = (Group) com.bumptech.glide.c.l(R.id.tlsGroup, viewInflate);
                                                                                                        if (group3 != null) {
                                                                                                            i7 = R.id.tlsVersion;
                                                                                                            if (((TextView) com.bumptech.glide.c.l(R.id.tlsVersion, viewInflate)) != null) {
                                                                                                                i7 = R.id.tlsVersionValue;
                                                                                                                TextView textView12 = (TextView) com.bumptech.glide.c.l(R.id.tlsVersionValue, viewInflate);
                                                                                                                if (textView12 != null) {
                                                                                                                    i7 = R.id.totalSize;
                                                                                                                    TextView textView13 = (TextView) com.bumptech.glide.c.l(R.id.totalSize, viewInflate);
                                                                                                                    if (textView13 != null) {
                                                                                                                        i7 = R.id.url;
                                                                                                                        TextView textView14 = (TextView) com.bumptech.glide.c.l(R.id.url, viewInflate);
                                                                                                                        if (textView14 != null) {
                                                                                                                            ScrollView scrollView = (ScrollView) viewInflate;
                                                                                                                            this.f36230F = new C1033a(scrollView, group, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, group2, textView10, textView11, group3, textView12, textView13, textView14);
                                                                                                                            return scrollView;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
        ViewModelLazy viewModelLazy = this.f36229E;
        MediatorLiveData mediatorLiveData = ((H) viewModelLazy.getValue()).f36191f;
        MutableLiveData other = ((H) viewModelLazy.getValue()).f36187b;
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        o3.n.a(mediatorLiveData, other, new B4.d(20)).observe(getViewLifecycleOwner(), new C3596a(this, 4));
    }
}
