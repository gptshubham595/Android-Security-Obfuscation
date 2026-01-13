package i0;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f implements k {

    /* renamed from: b, reason: collision with root package name */
    private final k f2725b;

    /* renamed from: c, reason: collision with root package name */
    private final k f2726c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        public static final a f2727n = new a();

        a() {
            super(2);
        }

        @Override // u3.p
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final String f(String str, k.b bVar) {
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public f(k kVar, k kVar2) {
        this.f2725b = kVar;
        this.f2726c = kVar2;
    }

    @Override // i0.k
    public boolean a(u3.l lVar) {
        return this.f2725b.a(lVar) && this.f2726c.a(lVar);
    }

    @Override // i0.k
    public Object b(Object obj, u3.p pVar) {
        return this.f2726c.b(this.f2725b.b(obj, pVar), pVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return v3.n.a(this.f2725b, fVar.f2725b) && v3.n.a(this.f2726c, fVar.f2726c);
    }

    public final k f() {
        return this.f2726c;
    }

    public final k g() {
        return this.f2725b;
    }

    public int hashCode() {
        return this.f2725b.hashCode() + (this.f2726c.hashCode() * 31);
    }

    public String toString() {
        return '[' + ((String) b("", a.f2727n)) + ']';
    }
}
