package U9;

import K9.AbstractC0517a;
import java.io.File;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AbstractC0517a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f7860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f7861d;

    public f(h hVar) {
        this.f7861d = hVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f7860c = arrayDeque;
        if (((File) hVar.f7864b).isDirectory()) {
            arrayDeque.push(b((File) hVar.f7864b));
        } else {
            if (!((File) hVar.f7864b).isFile()) {
                this.f4866a = 2;
                return;
            }
            File rootFile = (File) hVar.f7864b;
            Intrinsics.checkNotNullParameter(rootFile, "rootFile");
            arrayDeque.push(new d(rootFile));
        }
    }

    @Override // K9.AbstractC0517a
    public final void a() {
        File file;
        File fileA;
        while (true) {
            ArrayDeque arrayDeque = this.f7860c;
            g gVar = (g) arrayDeque.peek();
            if (gVar == null) {
                file = null;
                break;
            }
            fileA = gVar.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (Intrinsics.areEqual(fileA, gVar.f7862a) || !fileA.isDirectory()) {
                    break;
                }
                int size = arrayDeque.size();
                this.f7861d.getClass();
                if (size >= Integer.MAX_VALUE) {
                    break;
                } else {
                    arrayDeque.push(b(fileA));
                }
            }
        }
        file = fileA;
        if (file == null) {
            this.f4866a = 2;
        } else {
            this.f4867b = file;
            this.f4866a = 1;
        }
    }

    public final b b(File file) {
        int iOrdinal = ((i) this.f7861d.f7865c).ordinal();
        if (iOrdinal == 0) {
            return new e(this, file);
        }
        if (iOrdinal == 1) {
            return new c(this, file);
        }
        throw new A0.f();
    }
}
