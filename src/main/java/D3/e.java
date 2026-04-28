package D3;

import J9.A;
import K9.q;
import Pb.C0604l;
import W9.p;
import a5.AbstractC0702b;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import com.drake.statelayout.StateLayout;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1413h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i7, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f1410e = i7;
        this.f1411f = obj;
        this.f1412g = obj2;
        this.f1413h = obj3;
    }

    @Override // W9.a
    public final Object invoke() {
        int[] retryIds;
        p onContent;
        List listH;
        switch (this.f1410e) {
            case 0:
                Object obj = this.f1413h;
                f status = (f) this.f1412g;
                StateLayout container = (StateLayout) this.f1411f;
                try {
                    View state = StateLayout.f(container, status, obj);
                    ArrayMap arrayMap = container.f19192a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : arrayMap.entrySet()) {
                        if (entry.getKey() != status) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        g gVar = (g) entry2.getValue();
                        if (entry2.getKey() == container.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String()) {
                            c stateChangedHandler = container.getStateChangedHandler();
                            View state2 = gVar.f1419a;
                            Object key = entry2.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "it.key");
                            ((b) stateChangedHandler).getClass();
                            Intrinsics.checkNotNullParameter(container, "container");
                            Intrinsics.checkNotNullParameter(state2, "state");
                            Intrinsics.checkNotNullParameter((f) key, "status");
                            state2.setVisibility(8);
                        }
                    }
                    ((b) container.getStateChangedHandler()).getClass();
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(status, "status");
                    if (container.indexOfChild(state) != -1) {
                        state.setVisibility(0);
                    } else {
                        container.addView(state);
                    }
                    if ((status == f.f1415b || status == f.f1416c) && (retryIds = container.getRetryIds()) != null) {
                        for (int i7 : retryIds) {
                            View viewFindViewById = state.findViewById(i7);
                            if (viewFindViewById != null) {
                                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<View>(it)");
                                long clickThrottle = container.getClickThrottle();
                                Ab.a block = new Ab.a(container, 3);
                                TimeUnit unit = TimeUnit.MILLISECONDS;
                                Intrinsics.checkNotNullParameter(viewFindViewById, "<this>");
                                Intrinsics.checkNotNullParameter(unit, "unit");
                                Intrinsics.checkNotNullParameter(block, "block");
                                viewFindViewById.setOnClickListener(new h(clickThrottle, unit, block));
                            }
                        }
                    }
                    int iOrdinal = status.ordinal();
                    if (iOrdinal == 0) {
                        p onLoading = container.getOnLoading();
                        if (onLoading != null) {
                            onLoading.invoke(state, obj);
                        }
                    } else if (iOrdinal == 1) {
                        p onEmpty = container.getOnEmpty();
                        if (onEmpty != null) {
                            onEmpty.invoke(state, obj);
                        }
                    } else if (iOrdinal == 2) {
                        p onError = container.getOnError();
                        if (onError != null) {
                            onError.invoke(state, obj);
                        }
                    } else if (iOrdinal == 3 && (onContent = container.getOnContent()) != null) {
                        onContent.invoke(state, obj);
                    }
                    container.androidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String = status;
                } catch (Exception e2) {
                    Log.e(container.getClass().getSimpleName(), "", e2);
                }
                break;
            case 1:
                AbstractC0702b abstractC0702b = ((C0604l) this.f1411f).f6603b;
                List list = (List) this.f1412g;
                if (abstractC0702b != null && (listH = abstractC0702b.h((String) this.f1413h, list)) != null) {
                    list = listH;
                }
                List<Certificate> list2 = list;
                ArrayList arrayList = new ArrayList(q.k0(list2, 10));
                for (Certificate certificate : list2) {
                    Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                break;
            case 2:
                AbstractC0702b abstractC0702b2 = ((C0604l) this.f1411f).f6603b;
                Intrinsics.checkNotNull(abstractC0702b2);
                break;
            case 3:
                StringBuilder sb2 = new StringBuilder("During clear credential sign out failed with ");
                Exception exc = (Exception) this.f1411f;
                sb2.append(exc);
                Log.w("PlayServicesImpl", sb2.toString());
                ((Executor) this.f1412g).execute(new A0.p(21, (T.f) this.f1413h, exc));
                break;
            default:
                ((Executor) this.f1411f).execute(new A0.p(22, (T.f) this.f1412g, this.f1413h));
                break;
        }
        return A.f4453a;
    }
}
