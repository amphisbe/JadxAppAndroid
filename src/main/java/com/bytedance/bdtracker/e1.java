package com.bytedance.bdtracker;

import com.bytedance.applog.IDataObserver;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e1 implements IDataObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet<IDataObserver> f17551a = new CopyOnWriteArraySet<>();

    public void a(IDataObserver iDataObserver) {
        if (iDataObserver != null) {
            this.f17551a.add(iDataObserver);
        }
    }

    public void b(IDataObserver iDataObserver) {
        if (iDataObserver != null) {
            this.f17551a.remove(iDataObserver);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onAbVidsChange(String str, String str2) {
        Iterator<IDataObserver> it = this.f17551a.iterator();
        while (it.hasNext()) {
            it.next().onAbVidsChange(str, str2);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onIdLoaded(String str, String str2, String str3) {
        Iterator<IDataObserver> it = this.f17551a.iterator();
        while (it.hasNext()) {
            it.next().onIdLoaded(str, str2, str3);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteAbConfigGet(boolean z3, JSONObject jSONObject) {
        Iterator<IDataObserver> it = this.f17551a.iterator();
        while (it.hasNext()) {
            it.next().onRemoteAbConfigGet(z3, jSONObject);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteConfigGet(boolean z3, JSONObject jSONObject) {
        Iterator<IDataObserver> it = this.f17551a.iterator();
        while (it.hasNext()) {
            it.next().onRemoteConfigGet(z3, jSONObject);
        }
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteIdGet(boolean z3, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<IDataObserver> it = this.f17551a.iterator();
        while (it.hasNext()) {
            it.next().onRemoteIdGet(z3, str, str2, str3, str4, str5, str6);
        }
    }
}
