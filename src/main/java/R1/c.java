package R1;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f6930c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6932b;

    public c(String str, String str2) {
        this.f6931a = str;
        this.f6932b = str2;
        f6930c.add(this);
    }

    public abstract boolean a();

    public boolean b() {
        HashSet hashSet = a.f6928a;
        String str = this.f6932b;
        if (!hashSet.contains(str)) {
            String str2 = Build.TYPE;
            if ((!"eng".equals(str2) && !"userdebug".equals(str2)) || !hashSet.contains(str.concat(":dev"))) {
                return false;
            }
        }
        return true;
    }
}
