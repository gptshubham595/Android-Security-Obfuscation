package w2;

import java.util.LinkedHashMap;
import java.util.Map;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0093a f5850b = new C0093a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Map f5851a = new LinkedHashMap();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: w2.a$a, reason: collision with other inner class name */
    public static final class C0093a {
        public /* synthetic */ C0093a(h hVar) {
            this();
        }

        private C0093a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends a {

        /* renamed from: c, reason: collision with root package name */
        public static final b f5852c = new b();

        private b() {
        }

        @Override // w2.a
        public Object a(c cVar) {
            n.e(cVar, "key");
            return null;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface c {
    }

    public abstract Object a(c cVar);

    public final Map b() {
        return this.f5851a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && n.a(this.f5851a, ((a) obj).f5851a);
    }

    public int hashCode() {
        return this.f5851a.hashCode();
    }

    public String toString() {
        return "CreationExtras(extras=" + this.f5851a + ')';
    }
}
