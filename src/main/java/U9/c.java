package U9;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f7851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f7854f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, File rootDir) {
        super(rootDir);
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        this.f7854f = fVar;
    }

    @Override // U9.g
    public final File a() {
        boolean z3 = this.f7853e;
        File file = this.f7862a;
        f fVar = this.f7854f;
        if (!z3 && this.f7851c == null) {
            fVar.f7861d.getClass();
            File[] fileArrListFiles = file.listFiles();
            this.f7851c = fileArrListFiles;
            if (fileArrListFiles == null) {
                fVar.f7861d.getClass();
                this.f7853e = true;
            }
        }
        File[] fileArr = this.f7851c;
        if (fileArr != null) {
            int i7 = this.f7852d;
            Intrinsics.checkNotNull(fileArr);
            if (i7 < fileArr.length) {
                File[] fileArr2 = this.f7851c;
                Intrinsics.checkNotNull(fileArr2);
                int i9 = this.f7852d;
                this.f7852d = i9 + 1;
                return fileArr2[i9];
            }
        }
        if (this.f7850b) {
            fVar.f7861d.getClass();
            return null;
        }
        this.f7850b = true;
        return file;
    }
}
