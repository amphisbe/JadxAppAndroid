package f;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import g.AbstractC3493a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f31691a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f31692b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f31693c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f31694d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f31695e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f31696f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f31697g = new Bundle();

    public final boolean a(int i7, int i9, Intent intent) {
        String str = (String) this.f31691a.get(Integer.valueOf(i7));
        if (str == null) {
            return false;
        }
        C3414e c3414e = (C3414e) this.f31695e.get(str);
        if ((c3414e != null ? c3414e.f31682a : null) != null) {
            ArrayList arrayList = this.f31694d;
            if (arrayList.contains(str)) {
                c3414e.f31682a.onActivityResult(c3414e.f31683b.c(i9, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f31696f.remove(str);
        this.f31697g.putParcelable(str, new C3410a(i9, intent));
        return true;
    }

    public abstract void b(int i7, AbstractC3493a abstractC3493a, Object obj);

    public final C3417h c(final String key, LifecycleOwner lifecycleOwner, final AbstractC3493a contract, final InterfaceC3411b callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.getState() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        e(key);
        LinkedHashMap linkedHashMap = this.f31693c;
        C3415f c3415f = (C3415f) linkedHashMap.get(key);
        if (c3415f == null) {
            c3415f = new C3415f(lifecycle);
        }
        LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: f.d
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                i this$0 = this.f31678a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String key2 = key;
                Intrinsics.checkNotNullParameter(key2, "$key");
                InterfaceC3411b callback2 = callback;
                Intrinsics.checkNotNullParameter(callback2, "$callback");
                AbstractC3493a contract2 = contract;
                Intrinsics.checkNotNullParameter(contract2, "$contract");
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(event, "event");
                if (Lifecycle.Event.ON_START != event) {
                    if (Lifecycle.Event.ON_STOP == event) {
                        this$0.f31695e.remove(key2);
                        return;
                    } else {
                        if (Lifecycle.Event.ON_DESTROY == event) {
                            this$0.f(key2);
                            return;
                        }
                        return;
                    }
                }
                this$0.f31695e.put(key2, new C3414e(contract2, callback2));
                LinkedHashMap linkedHashMap2 = this$0.f31696f;
                if (linkedHashMap2.containsKey(key2)) {
                    Object obj = linkedHashMap2.get(key2);
                    linkedHashMap2.remove(key2);
                    callback2.onActivityResult(obj);
                }
                Bundle bundle = this$0.f31697g;
                C3410a c3410a = (C3410a) com.bumptech.glide.e.r(bundle, key2);
                if (c3410a != null) {
                    bundle.remove(key2);
                    callback2.onActivityResult(contract2.c(c3410a.f31676a, c3410a.f31677b));
                }
            }
        };
        Intrinsics.checkNotNullParameter(observer, "observer");
        c3415f.f31684a.addObserver(observer);
        c3415f.f31685b.add(observer);
        linkedHashMap.put(key, c3415f);
        return new C3417h(this, key, contract, 0);
    }

    public final C3417h d(String key, AbstractC3493a contract, InterfaceC3411b callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        e(key);
        this.f31695e.put(key, new C3414e(contract, callback));
        LinkedHashMap linkedHashMap = this.f31696f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            callback.onActivityResult(obj);
        }
        Bundle bundle = this.f31697g;
        C3410a c3410a = (C3410a) com.bumptech.glide.e.r(bundle, key);
        if (c3410a != null) {
            bundle.remove(key);
            callback.onActivityResult(contract.c(c3410a.f31676a, c3410a.f31677b));
        }
        return new C3417h(this, key, contract, 1);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.f31692b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : lb.k.S(C3416g.f31686e)) {
            int iIntValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f31691a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(iIntValue))) {
                int iIntValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue2), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void f(String key) {
        Integer num;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f31694d.contains(key) && (num = (Integer) this.f31692b.remove(key)) != null) {
            this.f31691a.remove(num);
        }
        this.f31695e.remove(key);
        LinkedHashMap linkedHashMap = this.f31696f;
        if (linkedHashMap.containsKey(key)) {
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Dropping pending result for request ", key, ": ");
            sbK.append(linkedHashMap.get(key));
            Log.w("ActivityResultRegistry", sbK.toString());
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f31697g;
        if (bundle.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((C3410a) com.bumptech.glide.e.r(bundle, key)));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.f31693c;
        C3415f c3415f = (C3415f) linkedHashMap2.get(key);
        if (c3415f != null) {
            ArrayList arrayList = c3415f.f31685b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c3415f.f31684a.removeObserver((LifecycleEventObserver) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(key);
        }
    }
}
