package I4;

import com.applovin.impl.N;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3953c;

    public j(String datasetID, String cloudBridgeURL, String accessKey) {
        Intrinsics.checkNotNullParameter(datasetID, "datasetID");
        Intrinsics.checkNotNullParameter(cloudBridgeURL, "cloudBridgeURL");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        this.f3951a = datasetID;
        this.f3952b = cloudBridgeURL;
        this.f3953c = accessKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.f3951a, jVar.f3951a) && Intrinsics.areEqual(this.f3952b, jVar.f3952b) && Intrinsics.areEqual(this.f3953c, jVar.f3953c);
    }

    public final int hashCode() {
        return this.f3953c.hashCode() + AbstractC3879d.f(this.f3951a.hashCode() * 31, 31, this.f3952b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CloudBridgeCredentials(datasetID=");
        sb2.append(this.f3951a);
        sb2.append(", cloudBridgeURL=");
        sb2.append(this.f3952b);
        sb2.append(", accessKey=");
        return N.n(sb2, this.f3953c, ')');
    }
}
