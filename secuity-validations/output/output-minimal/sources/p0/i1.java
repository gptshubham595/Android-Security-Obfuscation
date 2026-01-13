package p0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i1 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends i1 {

        /* renamed from: a, reason: collision with root package name */
        private final m1 f4023a;

        public a(m1 m1Var) {
            super(null);
            this.f4023a = m1Var;
        }

        @Override // p0.i1
        public o0.g a() {
            return this.f4023a.getBounds();
        }

        public final m1 b() {
            return this.f4023a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends i1 {

        /* renamed from: a, reason: collision with root package name */
        private final o0.g f4024a;

        public b(o0.g gVar) {
            super(null);
            this.f4024a = gVar;
        }

        @Override // p0.i1
        public o0.g a() {
            return this.f4024a;
        }

        public final o0.g b() {
            return this.f4024a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && v3.n.a(this.f4024a, ((b) obj).f4024a);
        }

        public int hashCode() {
            return this.f4024a.hashCode();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c extends i1 {

        /* renamed from: a, reason: collision with root package name */
        private final o0.i f4025a;

        /* renamed from: b, reason: collision with root package name */
        private final m1 f4026b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(o0.i iVar) {
            super(0 == true ? 1 : 0);
            m1 m1Var = null;
            this.f4025a = iVar;
            if (!o0.j.e(iVar)) {
                m1 m1VarA = m0.a();
                m1.f(m1VarA, iVar, null, 2, null);
                m1Var = m1VarA;
            }
            this.f4026b = m1Var;
        }

        @Override // p0.i1
        public o0.g a() {
            return o0.j.d(this.f4025a);
        }

        public final o0.i b() {
            return this.f4025a;
        }

        public final m1 c() {
            return this.f4026b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && v3.n.a(this.f4025a, ((c) obj).f4025a);
        }

        public int hashCode() {
            return this.f4025a.hashCode();
        }
    }

    public /* synthetic */ i1(v3.h hVar) {
        this();
    }

    public abstract o0.g a();

    private i1() {
    }
}
