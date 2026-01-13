package androidx.compose.foundation.layout;

import d1.u0;
import i0.d;
import m.g;
import u3.p;
import v3.h;
import v3.o;
import y1.m;
import y1.n;
import y1.q;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class WrapContentElement extends u0 {

    /* renamed from: g, reason: collision with root package name */
    public static final a f88g = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final g f89b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f90c;

    /* renamed from: d, reason: collision with root package name */
    private final p f91d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f92e;

    /* renamed from: f, reason: collision with root package name */
    private final String f93f;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.compose.foundation.layout.WrapContentElement$a$a, reason: collision with other inner class name */
        static final class C0002a extends o implements p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ d.c f94n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0002a(d.c cVar) {
                super(2);
                this.f94n = cVar;
            }

            public final long c(long j5, s sVar) {
                return n.a(0, this.f94n.a(0, q.f(j5)));
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                return m.c(c(((q) obj).j(), (s) obj2));
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class b extends o implements p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ i0.d f95n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(i0.d dVar) {
                super(2);
                this.f95n = dVar;
            }

            public final long c(long j5, s sVar) {
                return this.f95n.a(q.f6141b.a(), j5, sVar);
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                return m.c(c(((q) obj).j(), (s) obj2));
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class c extends o implements p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ d.b f96n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(d.b bVar) {
                super(2);
                this.f96n = bVar;
            }

            public final long c(long j5, s sVar) {
                return n.a(this.f96n.a(0, q.g(j5), sVar), 0);
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                return m.c(c(((q) obj).j(), (s) obj2));
            }
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final WrapContentElement a(d.c cVar, boolean z4) {
            return new WrapContentElement(g.Vertical, z4, new C0002a(cVar), cVar, "wrapContentHeight");
        }

        public final WrapContentElement b(i0.d dVar, boolean z4) {
            return new WrapContentElement(g.Both, z4, new b(dVar), dVar, "wrapContentSize");
        }

        public final WrapContentElement c(d.b bVar, boolean z4) {
            return new WrapContentElement(g.Horizontal, z4, new c(bVar), bVar, "wrapContentWidth");
        }

        private a() {
        }
    }

    public WrapContentElement(g gVar, boolean z4, p pVar, Object obj, String str) {
        this.f89b = gVar;
        this.f90c = z4;
        this.f91d = pVar;
        this.f92e = obj;
        this.f93f = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f89b == wrapContentElement.f89b && this.f90c == wrapContentElement.f90c && v3.n.a(this.f92e, wrapContentElement.f92e);
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public e f() {
        return new e(this.f89b, this.f90c, this.f91d);
    }

    public int hashCode() {
        return (((this.f89b.hashCode() * 31) + Boolean.hashCode(this.f90c)) * 31) + this.f92e.hashCode();
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(e eVar) {
        eVar.y1(this.f89b);
        eVar.z1(this.f90c);
        eVar.x1(this.f91d);
    }
}
