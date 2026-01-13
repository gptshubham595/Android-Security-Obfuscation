package s;

import p0.a1;
import p0.x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class n implements l.g {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4563a;

    /* renamed from: b, reason: collision with root package name */
    private final float f4564b;

    /* renamed from: c, reason: collision with root package name */
    private final long f4565c;

    public /* synthetic */ n(boolean z4, float f5, long j5, v3.h hVar) {
        this(z4, f5, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f4563a == nVar.f4563a && y1.h.g(this.f4564b, nVar.f4564b) && v3.n.a(null, null)) {
            return x0.l(this.f4565c, nVar.f4565c);
        }
        return false;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f4563a) * 31) + y1.h.h(this.f4564b)) * 961) + x0.r(this.f4565c);
    }

    private n(boolean z4, float f5, a1 a1Var, long j5) {
        this.f4563a = z4;
        this.f4564b = f5;
        this.f4565c = j5;
    }

    private n(boolean z4, float f5, long j5) {
        this(z4, f5, (a1) null, j5);
    }
}
