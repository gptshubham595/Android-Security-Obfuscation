package h0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final w f2386a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f2387b;

    public c(w wVar, Integer num) {
        this.f2386a = wVar;
        this.f2387b = num;
    }

    public static /* synthetic */ c b(c cVar, w wVar, Integer num, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            wVar = cVar.f2386a;
        }
        if ((i5 & 2) != 0) {
            num = cVar.f2387b;
        }
        return cVar.a(wVar, num);
    }

    public final c a(w wVar, Integer num) {
        return new c(wVar, num);
    }

    public final Integer c() {
        return this.f2387b;
    }

    public final w d() {
        return this.f2386a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return v3.n.a(this.f2386a, cVar.f2386a) && v3.n.a(this.f2387b, cVar.f2387b);
    }

    public int hashCode() {
        int iHashCode = this.f2386a.hashCode() * 31;
        Integer num = this.f2387b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ComposeStackTraceFrame(sourceInfo=" + this.f2386a + ", groupOffset=" + this.f2387b + ')';
    }
}
