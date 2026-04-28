package com.kuaishou.commercial.utility.ioc;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.core.Factory;
import com.kuaishou.commercial.utility.ioc.interfaces.Service;
import com.kwai.network.a.C3141h;
import com.kwai.network.a.C3142i;
import com.kwai.network.a.C3143j;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ServiceManager {

    @SuppressLint({"StaticFieldLeak"})
    public static Context mContext;
    public static final C3141h<Service> sManager = new C3141h<>(new HashMap(8));

    @Nullable
    public static <T extends Service> T get(@NonNull Class<T> cls) {
        C3142i<? extends Service> c3142i;
        C3143j<Service> c3143j = sManager.f22223a;
        c3143j.getClass();
        return (T) ((cls == null || (c3142i = c3143j.f22386a.get(cls)) == null) ? null : c3142i.a());
    }

    @NonNull
    public static Context getContext() {
        return mContext;
    }

    public static void init(@NonNull Context context) {
        mContext = context;
    }

    public static <T extends Service> void register(Class<T> cls, C3142i<T> c3142i) {
        sManager.a(cls, c3142i);
    }

    public static <T extends Service> void register(Class<T> cls, Factory<T> factory) {
        C3141h<Service> c3141h = sManager;
        c3141h.getClass();
        c3141h.a(cls, new C3142i<>(cls, factory, 0));
    }

    public static <T extends Service> void register(Class<T> cls, Factory<T> factory, int i7) {
        C3141h<Service> c3141h = sManager;
        c3141h.getClass();
        c3141h.a(cls, new C3142i<>(cls, factory, i7));
    }
}
