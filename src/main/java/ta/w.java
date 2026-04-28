package ta;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC4449C f37605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC4449C f37606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f37607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37608d;

    public w(EnumC4449C globalLevel, EnumC4449C enumC4449C) {
        K9.F.x();
        K9.x userDefinedLevelForSpecificAnnotation = K9.x.f4883a;
        Intrinsics.checkNotNullParameter(globalLevel, "globalLevel");
        Intrinsics.checkNotNullParameter(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f37605a = globalLevel;
        this.f37606b = enumC4449C;
        this.f37607c = userDefinedLevelForSpecificAnnotation;
        C8.a.l(new Ka.g(this, 28));
        EnumC4449C enumC4449C2 = EnumC4449C.f37515b;
        this.f37608d = globalLevel == enumC4449C2 && enumC4449C == enumC4449C2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f37605a == wVar.f37605a && this.f37606b == wVar.f37606b && Intrinsics.areEqual(this.f37607c, wVar.f37607c);
    }

    public final int hashCode() {
        int iHashCode = this.f37605a.hashCode() * 31;
        EnumC4449C enumC4449C = this.f37606b;
        return this.f37607c.hashCode() + ((iHashCode + (enumC4449C == null ? 0 : enumC4449C.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.f37605a + ", migrationLevel=" + this.f37606b + ", userDefinedLevelForSpecificAnnotation=" + this.f37607c + ')';
    }
}
