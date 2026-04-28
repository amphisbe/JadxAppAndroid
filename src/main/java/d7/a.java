package D7;

import android.os.AsyncTask;
import n3.C4015c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.facebook.applinks.a f1506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4015c f1507b;

    public a(C4015c c4015c) {
        this.f1507b = c4015c;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        com.facebook.applinks.a aVar = this.f1506a;
        if (aVar != null) {
            aVar.f19559d = null;
            aVar.u();
        }
    }
}
