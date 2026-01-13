package y2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6191a = new a(null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends i {

        /* renamed from: b, reason: collision with root package name */
        public static final b f6192b = new b();

        private b() {
            super(null);
        }

        public String toString() {
            return "Idle()";
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c extends i {

        /* renamed from: b, reason: collision with root package name */
        private final y2.b f6193b;

        /* renamed from: c, reason: collision with root package name */
        private final int f6194c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(y2.b bVar, int i5) {
            super(null);
            v3.n.e(bVar, "latestEvent");
            this.f6193b = bVar;
            this.f6194c = i5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f6194c == cVar.f6194c && v3.n.a(this.f6193b, cVar.f6193b);
        }

        public int hashCode() {
            return (this.f6194c * 31) + this.f6193b.hashCode();
        }

        public String toString() {
            return "InProgress(latestEvent=" + this.f6193b + ", direction=" + this.f6194c + ')';
        }
    }

    public /* synthetic */ i(v3.h hVar) {
        this();
    }

    private i() {
    }
}
