package c9;

import A0.o;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import java.util.HashMap;
import n3.C4015c;
import qc.c;

/* JADX INFO: renamed from: c9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1080a extends QueryInfoGenerationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f12222c;

    public /* synthetic */ C1080a(int i7) {
        this.f12220a = i7;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onFailure(String str) {
        j6.b bVar;
        j6.b bVar2;
        switch (this.f12220a) {
            case 0:
                c cVar = this.f12222c;
                ((C4015c) cVar.f36530c).f34896c = str;
                o oVar = (o) cVar.f36529b;
                synchronized (oVar) {
                    int i7 = oVar.f52b - 1;
                    oVar.f52b = i7;
                    if (i7 <= 0 && (bVar = (j6.b) oVar.f53c) != null) {
                        bVar.run();
                    }
                    break;
                }
                return;
            default:
                c cVar2 = this.f12222c;
                ((C4015c) cVar2.f36530c).f34896c = str;
                o oVar2 = (o) cVar2.f36529b;
                synchronized (oVar2) {
                    int i9 = oVar2.f52b - 1;
                    oVar2.f52b = i9;
                    if (i9 <= 0 && (bVar2 = (j6.b) oVar2.f53c) != null) {
                        bVar2.run();
                    }
                    break;
                }
                return;
        }
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onSuccess(QueryInfo queryInfo) {
        j6.b bVar;
        j6.b bVar2;
        switch (this.f12220a) {
            case 0:
                String query = queryInfo.getQuery();
                c cVar = this.f12222c;
                ((HashMap) ((C4015c) cVar.f36530c).f34895b).put(this.f12221b, query);
                o oVar = (o) cVar.f36529b;
                synchronized (oVar) {
                    int i7 = oVar.f52b - 1;
                    oVar.f52b = i7;
                    if (i7 <= 0 && (bVar = (j6.b) oVar.f53c) != null) {
                        bVar.run();
                    }
                    break;
                }
                return;
            default:
                String query2 = queryInfo.getQuery();
                c cVar2 = this.f12222c;
                ((HashMap) ((C4015c) cVar2.f36530c).f34895b).put(this.f12221b, query2);
                o oVar2 = (o) cVar2.f36529b;
                synchronized (oVar2) {
                    int i9 = oVar2.f52b - 1;
                    oVar2.f52b = i9;
                    if (i9 <= 0 && (bVar2 = (j6.b) oVar2.f53c) != null) {
                        bVar2.run();
                    }
                    break;
                }
                return;
        }
    }
}
