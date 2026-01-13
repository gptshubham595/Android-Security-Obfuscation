package e4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final b f1989a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private static final c f1990b = new c();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends c {

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f1991a;

        public a(Throwable th) {
            this.f1991a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && v3.n.a(this.f1991a, ((a) obj).f1991a);
        }

        public int hashCode() {
            Throwable th = this.f1991a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // e4.k.c
        public String toString() {
            return "Closed(" + this.f1991a + ')';
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        public final Object a(Throwable th) {
            return k.b(new a(th));
        }

        public final Object b() {
            return k.b(k.f1990b);
        }

        public final Object c(Object obj) {
            return k.b(obj);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    public static final Throwable c(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f1991a;
        }
        return null;
    }

    public static final boolean d(Object obj) {
        return obj instanceof a;
    }

    public static final boolean e(Object obj) {
        return !(obj instanceof c);
    }

    public static Object b(Object obj) {
        return obj;
    }
}
