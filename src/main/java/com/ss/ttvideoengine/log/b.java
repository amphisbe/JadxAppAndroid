package com.ss.ttvideoengine.log;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f30769b;

    public /* synthetic */ b(JSONObject jSONObject, int i7) {
        this.f30768a = i7;
        this.f30769b = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30768a) {
            case 0:
                VideoEventManager.showEvent(this.f30769b);
                break;
            case 1:
                VideoEventManager.showEvent(this.f30769b);
                break;
            case 2:
                VideoEventManager.showEvent(this.f30769b);
                break;
            default:
                VideoEventManager.showEvent(this.f30769b);
                break;
        }
    }
}
