package x0;

import i0.k;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final b1.i f5885a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5886b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5887c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5888d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5889e;

    /* renamed from: f, reason: collision with root package name */
    private final i.j0 f5890f = new i.j0(0, 1, null);

    /* renamed from: g, reason: collision with root package name */
    private final k f5891g = new k();

    /* renamed from: h, reason: collision with root package name */
    private final i.g0 f5892h = new i.g0(10);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ k.c f5894o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k.c cVar) {
            super(0);
            this.f5894o = cVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            c.this.g(this.f5894o);
        }
    }

    public c(b1.i iVar) {
        this.f5885a = iVar;
    }

    private final void f(long j5, i.j0 j0Var) {
        this.f5891g.h(j5, j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(k.c cVar) {
        if (!this.f5886b) {
            this.f5891g.i(cVar);
        } else {
            this.f5889e = true;
            this.f5890f.k(cVar);
        }
    }

    public final void b(long j5, List list, boolean z4) {
        Object obj;
        k kVar = this.f5891g;
        this.f5892h.g();
        int size = list.size();
        boolean z5 = true;
        for (int i5 = 0; i5 < size; i5++) {
            k.c cVar = (k.c) list.get(i5);
            if (cVar.c1()) {
                cVar.o1(new a(cVar));
                if (z5) {
                    x.c cVarG = kVar.g();
                    Object[] objArr = cVarG.f5856m;
                    int iK = cVarG.k();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= iK) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i6];
                        if (v3.n.a(((j) obj).k(), cVar)) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    j jVar = (j) obj;
                    if (jVar != null) {
                        jVar.n();
                        jVar.l().a(j5);
                        i.g0 g0Var = this.f5892h;
                        Object objB = g0Var.b(j5);
                        if (objB == null) {
                            objB = new i.j0(0, 1, null);
                            g0Var.o(j5, objB);
                        }
                        ((i.j0) objB).k(jVar);
                        kVar = jVar;
                    } else {
                        z5 = false;
                    }
                }
                j jVar2 = new j(cVar);
                jVar2.l().a(j5);
                i.g0 g0Var2 = this.f5892h;
                Object objB2 = g0Var2.b(j5);
                if (objB2 == null) {
                    objB2 = new i.j0(0, 1, null);
                    g0Var2.o(j5, objB2);
                }
                ((i.j0) objB2).k(jVar2);
                kVar.g().b(jVar2);
                kVar = jVar2;
            }
        }
        if (!z4) {
            return;
        }
        i.g0 g0Var3 = this.f5892h;
        long[] jArr = g0Var3.f2647b;
        Object[] objArr2 = g0Var3.f2648c;
        long[] jArr2 = g0Var3.f2646a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j6 = jArr2[i7];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j6) < 128) {
                        int i10 = (i7 << 3) + i9;
                        f(jArr[i10], (i.j0) objArr2[i10]);
                    }
                    j6 >>= 8;
                }
                if (i8 != 8) {
                    return;
                }
            }
            if (i7 == length) {
                return;
            } else {
                i7++;
            }
        }
    }

    public final void c() {
        if (this.f5888d) {
            this.f5888d = true;
        } else {
            this.f5891g.c();
        }
    }

    public final boolean d(d dVar, boolean z4) {
        if (!this.f5891g.a(dVar.b(), this.f5885a, dVar, z4)) {
            return false;
        }
        boolean z5 = true;
        this.f5886b = true;
        boolean zF = this.f5891g.f(dVar.b(), this.f5885a, dVar, z4);
        if (!this.f5891g.e(dVar) && !zF) {
            z5 = false;
        }
        this.f5886b = false;
        if (this.f5889e) {
            this.f5889e = false;
            int iD = this.f5890f.d();
            for (int i5 = 0; i5 < iD; i5++) {
                g((k.c) this.f5890f.c(i5));
            }
            this.f5890f.n();
        }
        if (this.f5887c) {
            this.f5887c = false;
            e();
        }
        if (this.f5888d) {
            this.f5888d = false;
            c();
        }
        return z5;
    }

    public final void e() {
        if (this.f5886b) {
            this.f5887c = true;
        } else {
            this.f5891g.d();
            c();
        }
    }
}
