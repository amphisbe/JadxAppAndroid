package com.ss.ttvideoengine.log;

import com.ss.ttvideoengine.log.VideoEventLoggerV2;
import com.ss.ttvideoengine.log.VideoEventOneNoRender;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f30766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f30767c;

    public /* synthetic */ a(JSONObject jSONObject, int i7, boolean z3) {
        this.f30765a = i7;
        this.f30766b = z3;
        this.f30767c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30765a) {
            case 0:
                VideoEventLoggerV2.AsyncGetLogDataRunnable.lambda$run$0(this.f30766b, this.f30767c);
                break;
            default:
                VideoEventOneNoRender.AsyncGetLogDataRunnable.lambda$run$0(this.f30766b, this.f30767c);
                break;
        }
    }
}
