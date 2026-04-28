package o3;

import androidx.view.LiveData;
import androidx.view.MediatorLiveData;
import androidx.view.MutableLiveData;
import f4.C3437C;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f35403a = new Object();

    public static final MediatorLiveData a(LiveData liveData, MutableLiveData other, W9.p func) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(func, "func");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        mediatorLiveData.addSource(liveData, new C3437C(1, new m(objectRef, objectRef2, mediatorLiveData, func, 0)));
        mediatorLiveData.addSource(other, new C3437C(1, new m(objectRef2, objectRef, mediatorLiveData, func, 1)));
        return mediatorLiveData;
    }
}
