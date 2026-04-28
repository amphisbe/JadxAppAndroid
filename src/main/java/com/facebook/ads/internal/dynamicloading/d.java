package com.facebook.ads.internal.dynamicloading;

import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f19480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f19483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Method f19486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Method f19487i;

    public d(ArrayList arrayList, HashMap map, ArrayList arrayList2, ArrayList arrayList3, HashMap map2, ArrayList arrayList4, ArrayList arrayList5, Method method, Method method2) {
        this.f19479a = arrayList;
        this.f19480b = map;
        this.f19481c = arrayList2;
        this.f19482d = arrayList3;
        this.f19483e = map2;
        this.f19484f = arrayList4;
        this.f19485g = arrayList5;
        this.f19486h = method;
        this.f19487i = method2;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        HashMap map;
        boolean zIsPrimitive = method.getReturnType().isPrimitive();
        HashMap map2 = this.f19480b;
        if (zIsPrimitive) {
            if (!method.getReturnType().equals(Void.TYPE)) {
                return Array.get(Array.newInstance(method.getReturnType(), 1), 0);
            }
            Iterator it = this.f19479a.iterator();
            while (it.hasNext() && (!DynamicLoaderFallback.equalsMethods(method, (Method) it.next()) || !DynamicLoaderFallback.reportError(obj, map2))) {
            }
            Iterator it2 = this.f19481c.iterator();
            while (it2.hasNext()) {
                if (DynamicLoaderFallback.equalsMethods(method, (Method) it2.next()) && DynamicLoaderFallback.reportError(obj, map2)) {
                    return null;
                }
            }
            return null;
        }
        if (method.getReturnType().equals(String.class)) {
            return "";
        }
        Object objNewProxyInstance = method.getReturnType().equals(obj.getClass().getInterfaces()[0]) ? obj : Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{method.getReturnType()}, this);
        Iterator it3 = this.f19482d.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            map = this.f19483e;
            if (!zHasNext) {
                break;
            }
            if (DynamicLoaderFallback.equalsMethods(method, (Method) it3.next())) {
                DynamicLoaderFallback.sApiProxyToAdListenersMap.put(map.get(obj), (AdListener) objArr[0]);
                break;
            }
        }
        Iterator it4 = this.f19484f.iterator();
        while (it4.hasNext()) {
            if (DynamicLoaderFallback.equalsMethods(method, (Method) it4.next())) {
                map.put(objNewProxyInstance, obj);
            }
        }
        Iterator it5 = this.f19485g.iterator();
        while (it5.hasNext()) {
            if (DynamicLoaderFallback.equalsMethods(method, (Method) it5.next())) {
                for (Object obj2 : objArr) {
                    if (obj2 instanceof Ad) {
                        map2.put(objNewProxyInstance, (Ad) obj2);
                    }
                }
            }
        }
        if (DynamicLoaderFallback.equalsMethods(method, this.f19486h)) {
            map2.put(objArr[1], (Ad) objArr[0]);
        }
        if (DynamicLoaderFallback.equalsMethods(method, this.f19487i)) {
            map2.put(objArr[1], (Ad) objArr[0]);
        }
        return objNewProxyInstance;
    }
}
