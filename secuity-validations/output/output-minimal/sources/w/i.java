package w;

import j3.k;
import v.l3;
import v.x3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i extends j {

    /* renamed from: b, reason: collision with root package name */
    public int f5688b;

    /* renamed from: d, reason: collision with root package name */
    public int f5690d;

    /* renamed from: f, reason: collision with root package name */
    public int f5692f;

    /* renamed from: g, reason: collision with root package name */
    private int f5693g;

    /* renamed from: a, reason: collision with root package name */
    public d[] f5687a = new d[16];

    /* renamed from: c, reason: collision with root package name */
    public int[] f5689c = new int[16];

    /* renamed from: e, reason: collision with root package name */
    public Object[] f5691e = new Object[16];

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public final class a implements e {

        /* renamed from: a, reason: collision with root package name */
        private int f5694a;

        /* renamed from: b, reason: collision with root package name */
        private int f5695b;

        /* renamed from: c, reason: collision with root package name */
        private int f5696c;

        public a() {
        }

        @Override // w.e
        public Object a(int i5) {
            return i.this.f5691e[this.f5696c + i5];
        }

        public final d b() {
            return i.this.f5687a[this.f5694a];
        }

        public final boolean c() {
            if (this.f5694a >= i.this.f5688b) {
                return false;
            }
            d dVarB = b();
            this.f5695b += dVarB.d();
            this.f5696c += dVarB.f();
            int i5 = this.f5694a + 1;
            this.f5694a = i5;
            return i5 < i.this.f5688b;
        }

        @Override // w.e
        public int getInt(int i5) {
            return i.this.f5689c[this.f5695b + i5];
        }
    }

    private final int b(int i5, int i6) {
        return y3.g.e(i5 + y3.g.h(i5, 1024), i6);
    }

    private final void k(int i5, int i6) {
        int[] iArr = new int[b(i5, i6)];
        k.e(this.f5689c, iArr, 0, 0, i5);
        this.f5689c = iArr;
    }

    private final void l(int i5, int i6) {
        Object[] objArr = new Object[b(i5, i6)];
        System.arraycopy(this.f5691e, 0, objArr, 0, i5);
        this.f5691e = objArr;
    }

    private final void m() {
        int iH = y3.g.h(this.f5688b, 1024);
        int i5 = this.f5688b;
        d[] dVarArr = new d[iH + i5];
        System.arraycopy(this.f5687a, 0, dVarArr, 0, i5);
        this.f5687a = dVarArr;
    }

    public final void a() {
        this.f5688b = 0;
        this.f5690d = 0;
        k.o(this.f5691e, null, 0, this.f5692f);
        this.f5692f = 0;
    }

    public final void c(d dVar) {
        int i5 = this.f5693g;
        int iD = dVar.d();
        if (i5 == ((iD == 0 ? 0 : -1) >>> (32 - iD))) {
            dVar.f();
        }
    }

    public final void d(v.d dVar, x3 x3Var, l3 l3Var, f fVar) {
        if (g()) {
            a aVar = new a();
            while (true) {
                v.d dVar2 = dVar;
                x3 x3Var2 = x3Var;
                l3 l3Var2 = l3Var;
                f fVar2 = fVar;
                aVar.b().b(aVar, dVar2, x3Var2, l3Var2, fVar2);
                if (!aVar.c()) {
                    break;
                }
                dVar = dVar2;
                x3Var = x3Var2;
                l3Var = l3Var2;
                fVar = fVar2;
            }
        }
        a();
    }

    public final int e() {
        return this.f5688b;
    }

    public final boolean f() {
        return e() == 0;
    }

    public final boolean g() {
        return e() != 0;
    }

    public final void h(i iVar) {
        d[] dVarArr = this.f5687a;
        int i5 = this.f5688b - 1;
        this.f5688b = i5;
        d dVar = dVarArr[i5];
        dVarArr[i5] = null;
        iVar.j(dVar);
        Object[] objArr = this.f5691e;
        Object[] objArr2 = iVar.f5691e;
        int iF = iVar.f5692f - dVar.f();
        int iF2 = this.f5692f - dVar.f();
        System.arraycopy(objArr, iF2, objArr2, iF, this.f5692f - iF2);
        k.o(this.f5691e, null, this.f5692f - dVar.f(), this.f5692f);
        k.e(this.f5689c, iVar.f5689c, iVar.f5690d - dVar.d(), this.f5690d - dVar.d(), this.f5690d);
        this.f5692f -= dVar.f();
        this.f5690d -= dVar.d();
    }

    public final void i(d dVar) {
        j(dVar);
    }

    public final void j(d dVar) {
        if (this.f5688b == this.f5687a.length) {
            m();
        }
        int iD = this.f5690d + dVar.d();
        int length = this.f5689c.length;
        if (iD > length) {
            k(length, iD);
        }
        int iF = this.f5692f + dVar.f();
        int length2 = this.f5691e.length;
        if (iF > length2) {
            l(length2, iF);
        }
        d[] dVarArr = this.f5687a;
        int i5 = this.f5688b;
        this.f5688b = i5 + 1;
        dVarArr[i5] = dVar;
        this.f5690d += dVar.d();
        this.f5692f += dVar.f();
    }

    public String toString() {
        return super.toString();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public static final void b(i iVar, int i5, Object obj) {
            iVar.f5691e[(iVar.f5692f - iVar.f5687a[iVar.f5688b - 1].f()) + i5] = obj;
        }

        public static final void c(i iVar, int i5, Object obj, int i6, Object obj2) {
            int iF = iVar.f5692f - iVar.f5687a[iVar.f5688b - 1].f();
            Object[] objArr = iVar.f5691e;
            objArr[i5 + iF] = obj;
            objArr[iF + i6] = obj2;
        }

        public static final void d(i iVar, int i5, Object obj, int i6, Object obj2, int i7, Object obj3, int i8, Object obj4) {
            int iF = iVar.f5692f - iVar.f5687a[iVar.f5688b - 1].f();
            Object[] objArr = iVar.f5691e;
            objArr[i5 + iF] = obj;
            objArr[i6 + iF] = obj2;
            objArr[i7 + iF] = obj3;
            objArr[iF + i8] = obj4;
        }

        public static final void e(i iVar, int i5, Object obj, int i6, Object obj2, int i7, Object obj3) {
            int iF = iVar.f5692f - iVar.f5687a[iVar.f5688b - 1].f();
            Object[] objArr = iVar.f5691e;
            objArr[i5 + iF] = obj;
            objArr[i6 + iF] = obj2;
            objArr[iF + i7] = obj3;
        }

        public static i a(i iVar) {
            return iVar;
        }
    }
}
