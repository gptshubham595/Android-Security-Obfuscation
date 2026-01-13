package m3;

import java.io.Serializable;
import m3.g;
import u3.p;
import v3.n;
import v3.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c implements g, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final g f3534m;

    /* renamed from: n, reason: collision with root package name */
    private final g.b f3535n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o implements p {

        /* renamed from: n, reason: collision with root package name */
        public static final a f3536n = new a();

        a() {
            super(2);
        }

        @Override // u3.p
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final String f(String str, g.b bVar) {
            n.e(str, "acc");
            n.e(bVar, "element");
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public c(g gVar, g.b bVar) {
        n.e(gVar, "left");
        n.e(bVar, "element");
        this.f3534m = gVar;
        this.f3535n = bVar;
    }

    private final boolean d(g.b bVar) {
        return n.a(a(bVar.getKey()), bVar);
    }

    private final boolean g(c cVar) {
        while (d(cVar.f3535n)) {
            g gVar = cVar.f3534m;
            if (!(gVar instanceof c)) {
                n.c(gVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return d((g.b) gVar);
            }
            cVar = (c) gVar;
        }
        return false;
    }

    private final int i() {
        int i5 = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.f3534m;
            cVar = gVar instanceof c ? (c) gVar : null;
            if (cVar == null) {
                return i5;
            }
            i5++;
        }
    }

    @Override // m3.g
    public g.b a(g.c cVar) {
        n.e(cVar, "key");
        c cVar2 = this;
        while (true) {
            g.b bVarA = cVar2.f3535n.a(cVar);
            if (bVarA != null) {
                return bVarA;
            }
            g gVar = cVar2.f3534m;
            if (!(gVar instanceof c)) {
                return gVar.a(cVar);
            }
            cVar2 = (c) gVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.i() == i() && cVar.g(this);
    }

    @Override // m3.g
    public g h(g.c cVar) {
        n.e(cVar, "key");
        if (this.f3535n.a(cVar) != null) {
            return this.f3534m;
        }
        g gVarH = this.f3534m.h(cVar);
        return gVarH == this.f3534m ? this : gVarH == h.f3540m ? this.f3535n : new c(gVarH, this.f3535n);
    }

    public int hashCode() {
        return this.f3534m.hashCode() + this.f3535n.hashCode();
    }

    @Override // m3.g
    public g t(g gVar) {
        return g.a.a(this, gVar);
    }

    public String toString() {
        return '[' + ((String) z("", a.f3536n)) + ']';
    }

    @Override // m3.g
    public Object z(Object obj, p pVar) {
        n.e(pVar, "operation");
        return pVar.f(this.f3534m.z(obj, pVar), this.f3535n);
    }
}
