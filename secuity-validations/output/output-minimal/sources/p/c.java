package p;

import j3.q;
import n1.o2;
import n1.p2;
import n1.y;
import q1.h;
import v3.n;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: h, reason: collision with root package name */
    public static final a f3946h = new a(null);

    /* renamed from: i, reason: collision with root package name */
    public static final int f3947i = 8;

    /* renamed from: j, reason: collision with root package name */
    private static c f3948j;

    /* renamed from: a, reason: collision with root package name */
    private final s f3949a;

    /* renamed from: b, reason: collision with root package name */
    private final o2 f3950b;

    /* renamed from: c, reason: collision with root package name */
    private final y1.d f3951c;

    /* renamed from: d, reason: collision with root package name */
    private final h.b f3952d;

    /* renamed from: e, reason: collision with root package name */
    private final o2 f3953e;

    /* renamed from: f, reason: collision with root package name */
    private float f3954f;

    /* renamed from: g, reason: collision with root package name */
    private float f3955g;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final c a(c cVar, s sVar, o2 o2Var, y1.d dVar, h.b bVar) {
            if (cVar != null && sVar == cVar.g() && n.a(o2Var, cVar.f()) && dVar.getDensity() == cVar.d().getDensity() && bVar == cVar.e()) {
                return cVar;
            }
            c cVar2 = c.f3948j;
            if (cVar2 != null && sVar == cVar2.g() && n.a(o2Var, cVar2.f()) && dVar.getDensity() == cVar2.d().getDensity() && bVar == cVar2.e()) {
                return cVar2;
            }
            c cVar3 = new c(sVar, p2.c(o2Var, sVar), dVar, bVar, null);
            c.f3948j = cVar3;
            return cVar3;
        }

        private a() {
        }
    }

    public /* synthetic */ c(s sVar, o2 o2Var, y1.d dVar, h.b bVar, v3.h hVar) {
        this(sVar, o2Var, dVar, bVar);
    }

    public final long c(long j5, int i5) {
        float fA = this.f3955g;
        float fA2 = this.f3954f;
        if (Float.isNaN(fA) || Float.isNaN(fA2)) {
            fA = y.a(d.f3956a, this.f3953e, y1.c.b(0, 0, 0, 0, 15, null), this.f3951c, this.f3952d, (96 & 32) != 0 ? q.k() : null, (96 & 64) != 0 ? q.k() : null, (96 & 128) != 0 ? Integer.MAX_VALUE : 1, (96 & 256) != 0 ? false : false).a();
            fA2 = y.a(d.f3957b, this.f3953e, y1.c.b(0, 0, 0, 0, 15, null), this.f3951c, this.f3952d, (96 & 32) != 0 ? q.k() : null, (96 & 64) != 0 ? q.k() : null, (96 & 128) != 0 ? Integer.MAX_VALUE : 2, (96 & 256) != 0 ? false : false).a() - fA;
            this.f3955g = fA;
            this.f3954f = fA2;
        }
        return y1.c.a(y1.b.n(j5), y1.b.l(j5), i5 != 1 ? y3.g.h(y3.g.e(Math.round(fA + (fA2 * (i5 - 1))), 0), y1.b.k(j5)) : y1.b.m(j5), y1.b.k(j5));
    }

    public final y1.d d() {
        return this.f3951c;
    }

    public final h.b e() {
        return this.f3952d;
    }

    public final o2 f() {
        return this.f3950b;
    }

    public final s g() {
        return this.f3949a;
    }

    private c(s sVar, o2 o2Var, y1.d dVar, h.b bVar) {
        this.f3949a = sVar;
        this.f3950b = o2Var;
        this.f3951c = dVar;
        this.f3952d = bVar;
        this.f3953e = p2.c(o2Var, sVar);
        this.f3954f = Float.NaN;
        this.f3955g = Float.NaN;
    }
}
