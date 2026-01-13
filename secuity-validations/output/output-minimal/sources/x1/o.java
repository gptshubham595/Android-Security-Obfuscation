package x1;

import p0.o0;
import p0.t1;
import p0.x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface o {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6072a = a.f6073a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f6073a = new a();

        private a() {
        }

        public final o a(o0 o0Var, float f5) {
            if (o0Var == null) {
                return b.f6074b;
            }
            if (o0Var instanceof t1) {
                return new x1.b((t1) o0Var, f5);
            }
            throw new i3.l();
        }

        public final o b(long j5) {
            return j5 != 16 ? new c(j5, null) : b.f6074b;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements o {

        /* renamed from: b, reason: collision with root package name */
        public static final b f6074b = new b();

        private b() {
        }

        @Override // x1.o
        public float d() {
            return Float.NaN;
        }

        @Override // x1.o
        public long e() {
            return x0.f4075b.e();
        }

        @Override // x1.o
        public o0 f() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static float b(o oVar) {
        return ((x1.b) oVar).d();
    }

    default o a(u3.a aVar) {
        return !v3.n.a(this, b.f6074b) ? this : (o) aVar.a();
    }

    default o c(o oVar) {
        boolean z4 = oVar instanceof x1.b;
        if (!z4 || !(this instanceof x1.b)) {
            return (!z4 || (this instanceof x1.b)) ? (z4 || !(this instanceof x1.b)) ? oVar.a(new u3.a() { // from class: x1.n
                @Override // u3.a
                public final Object a() {
                    return o.h(this.f6071m);
                }
            }) : this : oVar;
        }
        x1.b bVar = (x1.b) oVar;
        return new x1.b(bVar.j(), l.b(bVar.d(), new u3.a() { // from class: x1.m
            @Override // u3.a
            public final Object a() {
                return Float.valueOf(o.b(this.f6070m));
            }
        }));
    }

    float d();

    long e();

    o0 f();

    /* JADX INFO: Access modifiers changed from: private */
    static o h(o oVar) {
        return oVar;
    }
}
