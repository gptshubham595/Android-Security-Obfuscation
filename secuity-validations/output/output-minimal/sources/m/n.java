package m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n implements m {

    /* renamed from: a, reason: collision with root package name */
    private final float f3481a;

    /* renamed from: b, reason: collision with root package name */
    private final float f3482b;

    /* renamed from: c, reason: collision with root package name */
    private final float f3483c;

    /* renamed from: d, reason: collision with root package name */
    private final float f3484d;

    public /* synthetic */ n(float f5, float f6, float f7, float f8, v3.h hVar) {
        this(f5, f6, f7, f8);
    }

    @Override // m.m
    public float a(y1.s sVar) {
        return sVar == y1.s.f6144m ? this.f3483c : this.f3481a;
    }

    @Override // m.m
    public float b() {
        return this.f3484d;
    }

    @Override // m.m
    public float c() {
        return this.f3482b;
    }

    @Override // m.m
    public float d(y1.s sVar) {
        return sVar == y1.s.f6144m ? this.f3481a : this.f3483c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return y1.h.g(this.f3481a, nVar.f3481a) && y1.h.g(this.f3482b, nVar.f3482b) && y1.h.g(this.f3483c, nVar.f3483c) && y1.h.g(this.f3484d, nVar.f3484d);
    }

    public int hashCode() {
        return (((((y1.h.h(this.f3481a) * 31) + y1.h.h(this.f3482b)) * 31) + y1.h.h(this.f3483c)) * 31) + y1.h.h(this.f3484d);
    }

    public String toString() {
        return "PaddingValues(start=" + ((Object) y1.h.i(this.f3481a)) + ", top=" + ((Object) y1.h.i(this.f3482b)) + ", end=" + ((Object) y1.h.i(this.f3483c)) + ", bottom=" + ((Object) y1.h.i(this.f3484d)) + ')';
    }

    private n(float f5, float f6, float f7, float f8) {
        this.f3481a = f5;
        this.f3482b = f6;
        this.f3483c = f7;
        this.f3484d = f8;
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f8 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }
}
