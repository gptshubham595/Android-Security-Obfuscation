package x0;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class x {

    /* renamed from: a, reason: collision with root package name */
    private final i.v f5971a = new i.v(0, 1, null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final long f5972a;

        /* renamed from: b, reason: collision with root package name */
        private final long f5973b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f5974c;

        public /* synthetic */ a(long j5, long j6, boolean z4, v3.h hVar) {
            this(j5, j6, z4);
        }

        public final boolean a() {
            return this.f5974c;
        }

        public final long b() {
            return this.f5973b;
        }

        public final long c() {
            return this.f5972a;
        }

        private a(long j5, long j6, boolean z4) {
            this.f5972a = j5;
            this.f5973b = j6;
            this.f5974c = z4;
        }
    }

    public final void a() {
        this.f5971a.a();
    }

    public final d b(y yVar, g0 g0Var) {
        long jC;
        boolean zA;
        long jC2;
        i.v vVar = new i.v(yVar.b().size());
        List listB = yVar.b();
        int size = listB.size();
        for (int i5 = 0; i5 < size; i5++) {
            z zVar = (z) listB.get(i5);
            a aVar = (a) this.f5971a.d(zVar.d());
            if (aVar == null) {
                zA = false;
                jC = zVar.k();
                jC2 = zVar.f();
            } else {
                jC = aVar.c();
                zA = aVar.a();
                jC2 = g0Var.C(aVar.b());
            }
            vVar.h(zVar.d(), new w(zVar.d(), zVar.k(), zVar.f(), zVar.b(), zVar.h(), jC, jC2, zA, false, zVar.j(), zVar.c(), zVar.i(), zVar.e(), null));
            if (zVar.b()) {
                this.f5971a.h(zVar.d(), new a(zVar.k(), zVar.g(), zVar.b(), null));
            } else {
                this.f5971a.i(zVar.d());
            }
        }
        return new d(vVar, yVar);
    }
}
