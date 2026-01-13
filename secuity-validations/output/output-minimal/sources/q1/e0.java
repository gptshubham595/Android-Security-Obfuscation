package q1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    private final h f4269a;

    /* renamed from: b, reason: collision with root package name */
    private final r f4270b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4271c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4272d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f4273e;

    public /* synthetic */ e0(h hVar, r rVar, int i5, int i6, Object obj, v3.h hVar2) {
        this(hVar, rVar, i5, i6, obj);
    }

    public static /* synthetic */ e0 b(e0 e0Var, h hVar, r rVar, int i5, int i6, Object obj, int i7, Object obj2) {
        if ((i7 & 1) != 0) {
            hVar = e0Var.f4269a;
        }
        if ((i7 & 2) != 0) {
            rVar = e0Var.f4270b;
        }
        if ((i7 & 4) != 0) {
            i5 = e0Var.f4271c;
        }
        if ((i7 & 8) != 0) {
            i6 = e0Var.f4272d;
        }
        if ((i7 & 16) != 0) {
            obj = e0Var.f4273e;
        }
        Object obj3 = obj;
        int i8 = i5;
        return e0Var.a(hVar, rVar, i8, i6, obj3);
    }

    public final e0 a(h hVar, r rVar, int i5, int i6, Object obj) {
        return new e0(hVar, rVar, i5, i6, obj, null);
    }

    public final h c() {
        return this.f4269a;
    }

    public final int d() {
        return this.f4271c;
    }

    public final r e() {
        return this.f4270b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return v3.n.a(this.f4269a, e0Var.f4269a) && v3.n.a(this.f4270b, e0Var.f4270b) && p.f(this.f4271c, e0Var.f4271c) && q.e(this.f4272d, e0Var.f4272d) && v3.n.a(this.f4273e, e0Var.f4273e);
    }

    public int hashCode() {
        h hVar = this.f4269a;
        int iHashCode = (((((((hVar == null ? 0 : hVar.hashCode()) * 31) + this.f4270b.hashCode()) * 31) + p.g(this.f4271c)) * 31) + q.f(this.f4272d)) * 31;
        Object obj = this.f4273e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "TypefaceRequest(fontFamily=" + this.f4269a + ", fontWeight=" + this.f4270b + ", fontStyle=" + ((Object) p.h(this.f4271c)) + ", fontSynthesis=" + ((Object) q.g(this.f4272d)) + ", resourceLoaderCacheKey=" + this.f4273e + ')';
    }

    private e0(h hVar, r rVar, int i5, int i6, Object obj) {
        this.f4269a = hVar;
        this.f4270b = rVar;
        this.f4271c = i5;
        this.f4272d = i6;
        this.f4273e = obj;
    }
}
