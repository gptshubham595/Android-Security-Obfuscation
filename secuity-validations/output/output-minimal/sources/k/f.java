package k;

import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final int f3028a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3029b;

    /* renamed from: c, reason: collision with root package name */
    private final b f3030c;

    public f(int i5, int i6, b bVar) {
        this.f3028a = i5;
        this.f3029b = i6;
        this.f3030c = bVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.f3028a == this.f3028a && fVar.f3029b == this.f3029b && n.a(fVar.f3030c, this.f3030c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f3028a * 31) + this.f3030c.hashCode()) * 31) + this.f3029b;
    }

    public /* synthetic */ f(int i5, int i6, b bVar, int i7, h hVar) {
        this((i7 & 1) != 0 ? 300 : i5, (i7 & 2) != 0 ? 0 : i6, (i7 & 4) != 0 ? d.a() : bVar);
    }
}
