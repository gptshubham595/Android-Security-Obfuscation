package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2158a = a.f2159a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f2159a = new a();

        /* renamed from: b, reason: collision with root package name */
        private static final b0 f2160b = new c0();

        /* renamed from: c, reason: collision with root package name */
        private static final b0 f2161c = new d0();

        private a() {
        }

        public static /* synthetic */ b0 b(a aVar, long j5, long j6, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                j5 = 0;
            }
            if ((i5 & 2) != 0) {
                j6 = Long.MAX_VALUE;
            }
            return aVar.a(j5, j6);
        }

        public final b0 a(long j5, long j6) {
            return new e0(j5, j6);
        }

        public final b0 c() {
            return f2160b;
        }

        public final b0 d() {
            return f2161c;
        }
    }

    c a(f0 f0Var);
}
