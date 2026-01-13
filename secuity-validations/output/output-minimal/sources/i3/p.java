package i3;

import java.io.Serializable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    public static final a f2818m = new a(null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements Serializable {

        /* renamed from: m, reason: collision with root package name */
        public final Throwable f2819m;

        public b(Throwable th) {
            v3.n.e(th, "exception");
            this.f2819m = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && v3.n.a(this.f2819m, ((b) obj).f2819m);
        }

        public int hashCode() {
            return this.f2819m.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f2819m + ')';
        }
    }

    public static final Throwable b(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f2819m;
        }
        return null;
    }

    public static final boolean c(Object obj) {
        return obj instanceof b;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
