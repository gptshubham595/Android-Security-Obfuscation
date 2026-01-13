package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l2 {

    /* renamed from: a, reason: collision with root package name */
    private final f2 f3667a;

    /* renamed from: b, reason: collision with root package name */
    private final f2 f3668b;

    /* renamed from: c, reason: collision with root package name */
    private final f2 f3669c;

    /* renamed from: d, reason: collision with root package name */
    private final f2 f3670d;

    public l2(f2 f2Var, f2 f2Var2, f2 f2Var3, f2 f2Var4) {
        this.f3667a = f2Var;
        this.f3668b = f2Var2;
        this.f3669c = f2Var3;
        this.f3670d = f2Var4;
    }

    public final f2 a() {
        return this.f3668b;
    }

    public final f2 b() {
        return this.f3669c;
    }

    public final f2 c() {
        return this.f3670d;
    }

    public final f2 d() {
        return this.f3667a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return v3.n.a(this.f3667a, l2Var.f3667a) && v3.n.a(this.f3668b, l2Var.f3668b) && v3.n.a(this.f3669c, l2Var.f3669c) && v3.n.a(this.f3670d, l2Var.f3670d);
    }

    public int hashCode() {
        f2 f2Var = this.f3667a;
        int iHashCode = (f2Var != null ? f2Var.hashCode() : 0) * 31;
        f2 f2Var2 = this.f3668b;
        int iHashCode2 = (iHashCode + (f2Var2 != null ? f2Var2.hashCode() : 0)) * 31;
        f2 f2Var3 = this.f3669c;
        int iHashCode3 = (iHashCode2 + (f2Var3 != null ? f2Var3.hashCode() : 0)) * 31;
        f2 f2Var4 = this.f3670d;
        return iHashCode3 + (f2Var4 != null ? f2Var4.hashCode() : 0);
    }
}
