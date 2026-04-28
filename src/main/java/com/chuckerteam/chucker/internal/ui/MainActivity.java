package com.chuckerteam.chucker.internal.ui;

import A0.f;
import A4.d;
import A5.e;
import C.h;
import E4.C0420s;
import J9.A;
import M.AbstractC0574l;
import W9.a;
import a.AbstractC0687a;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.C0756d0;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelKt;
import androidx.view.ViewModelLazy;
import com.bumptech.glide.c;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.formal.shortsky.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import f.AbstractC3412c;
import f.InterfaceC3411b;
import g.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l3.C3841a;
import m.MenuC3888m;
import n.X0;
import ob.AbstractC4133C;
import p3.AbstractActivityC4193a;
import p3.C4194b;
import p3.EnumC4197e;
import p3.j;
import p3.m;
import p3.n;
import p3.p;
import q3.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/chuckerteam/chucker/internal/ui/MainActivity;", "Lp3/a;", "Ln/X0;", "<init>", "()V", "p3/e", "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/chuckerteam/chucker/internal/ui/MainActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,376:1\n75#2,13:377\n256#3,2:390\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/chuckerteam/chucker/internal/ui/MainActivity\n*L\n52#1:377,13\n114#1:390,2\n*E\n"})
public final class MainActivity extends AbstractActivityC4193a implements X0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f19134g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewModelLazy f19135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f19136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f19137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC3412c f19138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC3412c f19139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC3412c f19140f;

    public MainActivity() {
        final int i7 = 2;
        final int i9 = 1;
        final int i10 = 0;
        this.f19135a = new ViewModelLazy(Reflection.getOrCreateKotlinClass(p.class), new n(this, i10), new m(this), new n(this, i9));
        this.f19138d = registerForActivityResult(new C0756d0(i7), new InterfaceC3411b(this) { // from class: p3.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f35934b;

            {
                this.f35934b = this;
            }

            @Override // f.InterfaceC3411b
            public final void onActivityResult(Object obj) {
                MainActivity mainActivity = this.f35934b;
                switch (i10) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i11 = MainActivity.f19134g;
                        if (!zBooleanValue) {
                            String message = mainActivity.getApplicationContext().getString(R.string.chucker_notifications_permission_not_granted);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            Intrinsics.checkNotNullParameter(message, "message");
                            Toast.makeText(mainActivity.getApplicationContext(), message, 1).show();
                            Intrinsics.checkNotNullParameter("Notification permission denied. Can't show transactions info", PglCryptUtils.KEY_MESSAGE);
                            Intrinsics.checkNotNullParameter("Notification permission denied. Can't show transactions info", PglCryptUtils.KEY_MESSAGE);
                            Log.e("Chucker", "Notification permission denied. Can't show transactions info", null);
                        }
                        break;
                    case 1:
                        int i12 = MainActivity.f19134g;
                        mainActivity.k((Uri) obj, EnumC4197e.f35935a);
                        break;
                    default:
                        int i13 = MainActivity.f19134g;
                        mainActivity.k((Uri) obj, EnumC4197e.f35936b);
                        break;
                }
            }
        });
        EnumC4197e enumC4197e = EnumC4197e.f35935a;
        this.f19139e = registerForActivityResult(new b("text/plain"), new InterfaceC3411b(this) { // from class: p3.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f35934b;

            {
                this.f35934b = this;
            }

            @Override // f.InterfaceC3411b
            public final void onActivityResult(Object obj) {
                MainActivity mainActivity = this.f35934b;
                switch (i9) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i11 = MainActivity.f19134g;
                        if (!zBooleanValue) {
                            String message = mainActivity.getApplicationContext().getString(R.string.chucker_notifications_permission_not_granted);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            Intrinsics.checkNotNullParameter(message, "message");
                            Toast.makeText(mainActivity.getApplicationContext(), message, 1).show();
                            Intrinsics.checkNotNullParameter("Notification permission denied. Can't show transactions info", PglCryptUtils.KEY_MESSAGE);
                            Intrinsics.checkNotNullParameter("Notification permission denied. Can't show transactions info", PglCryptUtils.KEY_MESSAGE);
                            Log.e("Chucker", "Notification permission denied. Can't show transactions info", null);
                        }
                        break;
                    case 1:
                        int i12 = MainActivity.f19134g;
                        mainActivity.k((Uri) obj, EnumC4197e.f35935a);
                        break;
                    default:
                        int i13 = MainActivity.f19134g;
                        mainActivity.k((Uri) obj, EnumC4197e.f35936b);
                        break;
                }
            }
        });
        this.f19140f = registerForActivityResult(new b("application/har+json"), new InterfaceC3411b(this) { // from class: p3.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f35934b;

            {
                this.f35934b = this;
            }

            @Override // f.InterfaceC3411b
            public final void onActivityResult(Object obj) {
                MainActivity mainActivity = this.f35934b;
                switch (i7) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i11 = MainActivity.f19134g;
                        if (!zBooleanValue) {
                            String message = mainActivity.getApplicationContext().getString(R.string.chucker_notifications_permission_not_granted);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            Intrinsics.checkNotNullParameter(message, "message");
                            Toast.makeText(mainActivity.getApplicationContext(), message, 1).show();
                            Intrinsics.checkNotNullParameter("Notification permission denied. Can't show transactions info", PglCryptUtils.KEY_MESSAGE);
                            Intrinsics.checkNotNullParameter("Notification permission denied. Can't show transactions info", PglCryptUtils.KEY_MESSAGE);
                            Log.e("Chucker", "Notification permission denied. Can't show transactions info", null);
                        }
                        break;
                    case 1:
                        int i12 = MainActivity.f19134g;
                        mainActivity.k((Uri) obj, EnumC4197e.f35935a);
                        break;
                    default:
                        int i13 = MainActivity.f19134g;
                        mainActivity.k((Uri) obj, EnumC4197e.f35936b);
                        break;
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object i(com.chuckerteam.chucker.internal.ui.MainActivity r6, p3.EnumC4197e r7, P9.c r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof p3.k
            if (r0 == 0) goto L16
            r0 = r8
            p3.k r0 = (p3.k) r0
            int r1 = r0.f35959e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f35959e = r1
            goto L1b
        L16:
            p3.k r0 = new p3.k
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f35957c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f35959e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3d
            if (r2 == r3) goto L35
            if (r2 != r4) goto L2d
            I4.d.u(r8)
            goto L8c
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            p3.e r7 = r0.f35956b
            com.chuckerteam.chucker.internal.ui.MainActivity r6 = r0.f35955a
            I4.d.u(r8)
            goto L58
        L3d:
            I4.d.u(r8)
            androidx.lifecycle.ViewModelLazy r8 = r6.f19135a
            java.lang.Object r8 = r8.getValue()
            p3.p r8 = (p3.p) r8
            r0.f35955a = r6
            r0.f35956b = r7
            r0.f35959e = r3
            r8.getClass()
            java.lang.Object r8 = p3.p.a(r0)
            if (r8 != r1) goto L58
            goto L8d
        L58:
            java.util.List r8 = (java.util.List) r8
            boolean r2 = r8.isEmpty()
            r3 = 0
            if (r2 == 0) goto L76
            android.content.Context r7 = r6.getApplicationContext()
            r8 = 2131886226(0x7f120092, float:1.9407025E38)
            java.lang.String r7 = r7.getString(r8)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            p3.AbstractActivityC4193a.h(r6, r7)
            r1 = r3
            goto L8d
        L76:
            vb.e r2 = ob.M.f35587a
            vb.d r2 = vb.ExecutorC4544d.f38378a
            p3.l r5 = new p3.l
            r5.<init>(r7, r8, r6, r3)
            r0.f35955a = r3
            r0.f35956b = r3
            r0.f35959e = r4
            java.lang.Object r8 = ob.AbstractC4133C.G(r2, r5, r0)
            if (r8 != r1) goto L8c
            goto L8d
        L8c:
            r1 = r8
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chuckerteam.chucker.internal.ui.MainActivity.i(com.chuckerteam.chucker.internal.ui.MainActivity, p3.e, P9.c):java.lang.Object");
    }

    @Override // n.X0
    public final void a(String searchQuery) {
        Intrinsics.checkNotNullParameter(searchQuery, "newText");
        p pVar = (p) this.f19135a.getValue();
        pVar.getClass();
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        pVar.f35968a.setValue(searchQuery);
    }

    @Override // n.X0
    public final boolean b(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return true;
    }

    public final C3841a j(int i7) {
        String string = getString(R.string.chucker_export);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(i7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new C3841a(string, string2, getString(R.string.chucker_export), getString(R.string.chucker_cancel));
    }

    public final void k(Uri uri, EnumC4197e enumC4197e) {
        if (uri == null) {
            Toast.makeText(getApplicationContext(), R.string.chucker_save_failed_to_open_document, 0).show();
        } else {
            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new j(uri, this, enumC4197e, null), 3);
        }
    }

    public final void l(EnumC4197e enumC4197e) {
        int i7;
        int iOrdinal = enumC4197e.ordinal();
        if (iOrdinal == 0) {
            i7 = R.string.chucker_save_text_http_confirmation;
        } else {
            if (iOrdinal != 1) {
                throw new f();
            }
            i7 = R.string.chucker_save_har_http_confirmation;
        }
        String string = getString(R.string.chucker_save);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(i7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        AbstractC0687a.v(this, new C3841a(string, string2, getString(R.string.chucker_save), getString(R.string.chucker_cancel)), new C0420s(4, enumC4197e, this));
    }

    @Override // p3.AbstractActivityC4193a, androidx.fragment.app.N, d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.chucker_activity_main, (ViewGroup) null, false);
        int i7 = R.id.appBarLayout;
        if (((AppBarLayout) c.l(R.id.appBarLayout, viewInflate)) != null) {
            i7 = R.id.toolbar;
            MaterialToolbar materialToolbar = (MaterialToolbar) c.l(R.id.toolbar, viewInflate);
            if (materialToolbar != null) {
                i7 = R.id.transactionsRecyclerView;
                RecyclerView recyclerView = (RecyclerView) c.l(R.id.transactionsRecyclerView, viewInflate);
                if (recyclerView != null) {
                    i7 = R.id.tutorialDescription;
                    if (((TextView) c.l(R.id.tutorialDescription, viewInflate)) != null) {
                        i7 = R.id.tutorialGroup;
                        Group group = (Group) c.l(R.id.tutorialGroup, viewInflate);
                        if (group != null) {
                            i7 = R.id.tutorialLink;
                            TextView textView = (TextView) c.l(R.id.tutorialLink, viewInflate);
                            if (textView != null) {
                                i7 = R.id.tutorialTitle;
                                if (((TextView) c.l(R.id.tutorialTitle, viewInflate)) != null) {
                                    this.f19136b = new e((ConstraintLayout) viewInflate, materialToolbar, recyclerView, group, textView, 6);
                                    this.f19137c = new l(this, new C4194b(this, 0));
                                    e eVar2 = this.f19136b;
                                    if (eVar2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mainBinding");
                                        eVar2 = null;
                                    }
                                    setContentView((ConstraintLayout) eVar2.f190b);
                                    MaterialToolbar materialToolbar2 = (MaterialToolbar) eVar2.f191c;
                                    setSupportActionBar(materialToolbar2);
                                    CharSequence charSequenceLoadLabel = getApplicationInfo().loadLabel(getPackageManager());
                                    Intrinsics.checkNotNullExpressionValue(charSequenceLoadLabel, "loadLabel(...)");
                                    materialToolbar2.setSubtitle(charSequenceLoadLabel);
                                    ((TextView) eVar2.f194f).setMovementMethod(LinkMovementMethod.getInstance());
                                    RecyclerView recyclerView2 = (RecyclerView) eVar2.f192d;
                                    recyclerView2.setHasFixedSize(true);
                                    recyclerView2.addItemDecoration(new DividerItemDecoration(this, 1));
                                    l lVar = this.f19137c;
                                    if (lVar == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("transactionsAdapter");
                                        lVar = null;
                                    }
                                    recyclerView2.setAdapter(lVar);
                                    ((p) this.f19135a.getValue()).f35969b.observe(this, new d(new C4194b(this, 1)));
                                    if (Build.VERSION.SDK_INT < 33 || h.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") == 0) {
                                        return;
                                    }
                                    if (!shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS")) {
                                        this.f19138d.a("android.permission.POST_NOTIFICATIONS");
                                        return;
                                    }
                                    e eVar3 = this.f19136b;
                                    if (eVar3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mainBinding");
                                    } else {
                                        eVar = eVar3;
                                    }
                                    b6.h hVarF = b6.h.f((ConstraintLayout) eVar.f190b, getApplicationContext().getString(R.string.chucker_notifications_permission_not_granted), 0);
                                    hVarF.g(getApplicationContext().getString(R.string.chucker_change), new B4.e(this, 13));
                                    hVarF.h();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i7)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R.menu.chucker_transactions_list, menu);
        if (menu instanceof MenuC3888m) {
            ((MenuC3888m) menu).setGroupDividerEnabled(true);
        } else if (Build.VERSION.SDK_INT >= 28) {
            AbstractC0574l.a(menu, true);
        }
        View actionView = menu.findItem(R.id.search).getActionView();
        Intrinsics.checkNotNull(actionView, "null cannot be cast to non-null type androidx.appcompat.widget.SearchView");
        SearchView searchView = (SearchView) actionView;
        searchView.setOnQueryTextListener(this);
        searchView.setIconifiedByDefault(true);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == R.id.clear) {
            String string = getString(R.string.chucker_clear);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.chucker_clear_http_confirmation);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            C3841a c3841a = new C3841a(string, string2, getString(R.string.chucker_clear), getString(R.string.chucker_cancel));
            final int i7 = 0;
            AbstractC0687a.v(this, c3841a, new a(this) { // from class: p3.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MainActivity f35932b;

                {
                    this.f35932b = this;
                }

                @Override // W9.a
                public final Object invoke() {
                    switch (i7) {
                        case 0:
                            int i9 = MainActivity.f19134g;
                            p pVar = (p) this.f35932b.f19135a.getValue();
                            pVar.getClass();
                            AbstractC4133C.w(ViewModelKt.getViewModelScope(pVar), null, null, new o(2, null), 3);
                            LongSparseArray longSparseArray = o3.o.f35404c;
                            synchronized (longSparseArray) {
                                longSparseArray.clear();
                                o3.o.f35405d.clear();
                            }
                            return A.f4453a;
                        case 1:
                            int i10 = MainActivity.f19134g;
                            h hVar = new h(2, null);
                            MainActivity mainActivity = this.f35932b;
                            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(mainActivity), null, null, new C4199g(mainActivity, mainActivity.getApplicationContext(), hVar, "transactions.txt", null), 3);
                            return A.f4453a;
                        default:
                            int i11 = MainActivity.f19134g;
                            MainActivity mainActivity2 = this.f35932b;
                            i iVar = new i(mainActivity2, null);
                            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(mainActivity2), null, null, new C4199g(mainActivity2, mainActivity2.getApplicationContext(), iVar, "transactions.har", null), 3);
                            return A.f4453a;
                    }
                }
            });
            return true;
        }
        if (itemId == R.id.share_text) {
            final int i9 = 1;
            AbstractC0687a.v(this, j(R.string.chucker_export_text_http_confirmation), new a(this) { // from class: p3.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MainActivity f35932b;

                {
                    this.f35932b = this;
                }

                @Override // W9.a
                public final Object invoke() {
                    switch (i9) {
                        case 0:
                            int i92 = MainActivity.f19134g;
                            p pVar = (p) this.f35932b.f19135a.getValue();
                            pVar.getClass();
                            AbstractC4133C.w(ViewModelKt.getViewModelScope(pVar), null, null, new o(2, null), 3);
                            LongSparseArray longSparseArray = o3.o.f35404c;
                            synchronized (longSparseArray) {
                                longSparseArray.clear();
                                o3.o.f35405d.clear();
                            }
                            return A.f4453a;
                        case 1:
                            int i10 = MainActivity.f19134g;
                            h hVar = new h(2, null);
                            MainActivity mainActivity = this.f35932b;
                            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(mainActivity), null, null, new C4199g(mainActivity, mainActivity.getApplicationContext(), hVar, "transactions.txt", null), 3);
                            return A.f4453a;
                        default:
                            int i11 = MainActivity.f19134g;
                            MainActivity mainActivity2 = this.f35932b;
                            i iVar = new i(mainActivity2, null);
                            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(mainActivity2), null, null, new C4199g(mainActivity2, mainActivity2.getApplicationContext(), iVar, "transactions.har", null), 3);
                            return A.f4453a;
                    }
                }
            });
            return true;
        }
        if (itemId == R.id.share_har) {
            final int i10 = 2;
            AbstractC0687a.v(this, j(R.string.chucker_export_har_http_confirmation), new a(this) { // from class: p3.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MainActivity f35932b;

                {
                    this.f35932b = this;
                }

                @Override // W9.a
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            int i92 = MainActivity.f19134g;
                            p pVar = (p) this.f35932b.f19135a.getValue();
                            pVar.getClass();
                            AbstractC4133C.w(ViewModelKt.getViewModelScope(pVar), null, null, new o(2, null), 3);
                            LongSparseArray longSparseArray = o3.o.f35404c;
                            synchronized (longSparseArray) {
                                longSparseArray.clear();
                                o3.o.f35405d.clear();
                            }
                            return A.f4453a;
                        case 1:
                            int i102 = MainActivity.f19134g;
                            h hVar = new h(2, null);
                            MainActivity mainActivity = this.f35932b;
                            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(mainActivity), null, null, new C4199g(mainActivity, mainActivity.getApplicationContext(), hVar, "transactions.txt", null), 3);
                            return A.f4453a;
                        default:
                            int i11 = MainActivity.f19134g;
                            MainActivity mainActivity2 = this.f35932b;
                            i iVar = new i(mainActivity2, null);
                            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(mainActivity2), null, null, new C4199g(mainActivity2, mainActivity2.getApplicationContext(), iVar, "transactions.har", null), 3);
                            return A.f4453a;
                    }
                }
            });
            return true;
        }
        if (itemId == R.id.save_text) {
            l(EnumC4197e.f35935a);
            return true;
        }
        if (itemId != R.id.save_har) {
            return super.onOptionsItemSelected(item);
        }
        l(EnumC4197e.f35936b);
        return true;
    }
}
