package n1;

import n1.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i implements d.a {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends i {

        /* renamed from: a, reason: collision with root package name */
        private final String f3633a;

        /* renamed from: b, reason: collision with root package name */
        private final l2 f3634b;

        public a(String str, l2 l2Var, j jVar) {
            super(null);
            this.f3633a = str;
            this.f3634b = l2Var;
        }

        @Override // n1.i
        public j a() {
            return null;
        }

        public l2 b() {
            return this.f3634b;
        }

        public final String c() {
            return this.f3633a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!v3.n.a(this.f3633a, aVar.f3633a) || !v3.n.a(b(), aVar.b())) {
                return false;
            }
            a();
            aVar.a();
            return v3.n.a(null, null);
        }

        public int hashCode() {
            int iHashCode = this.f3633a.hashCode() * 31;
            l2 l2VarB = b();
            int iHashCode2 = (iHashCode + (l2VarB != null ? l2VarB.hashCode() : 0)) * 31;
            a();
            return iHashCode2;
        }

        public String toString() {
            return "LinkAnnotation.Clickable(tag=" + this.f3633a + ')';
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends i {

        /* renamed from: a, reason: collision with root package name */
        private final String f3635a;

        /* renamed from: b, reason: collision with root package name */
        private final l2 f3636b;

        public /* synthetic */ b(String str, l2 l2Var, j jVar, int i5, v3.h hVar) {
            this(str, (i5 & 2) != 0 ? null : l2Var, (i5 & 4) != 0 ? null : jVar);
        }

        @Override // n1.i
        public j a() {
            return null;
        }

        public l2 b() {
            return this.f3636b;
        }

        public final String c() {
            return this.f3635a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!v3.n.a(this.f3635a, bVar.f3635a) || !v3.n.a(b(), bVar.b())) {
                return false;
            }
            a();
            bVar.a();
            return v3.n.a(null, null);
        }

        public int hashCode() {
            int iHashCode = this.f3635a.hashCode() * 31;
            l2 l2VarB = b();
            int iHashCode2 = (iHashCode + (l2VarB != null ? l2VarB.hashCode() : 0)) * 31;
            a();
            return iHashCode2;
        }

        public String toString() {
            return "LinkAnnotation.Url(url=" + this.f3635a + ')';
        }

        public b(String str, l2 l2Var, j jVar) {
            super(null);
            this.f3635a = str;
            this.f3636b = l2Var;
        }
    }

    public /* synthetic */ i(v3.h hVar) {
        this();
    }

    public abstract j a();

    private i() {
    }
}
