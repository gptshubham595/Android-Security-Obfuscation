package x0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c4.k1;
import i0.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k0 extends k.c implements j0, d0, y1.d {
    private Object A;
    private Object B;
    private Object[] C;
    private u3.p D;
    private PointerInputEventHandler E;
    private k1 F;
    private n G = i0.f5912a;
    private final x.c H;
    private final Object I;
    private final x.c J;
    private n K;
    private long L;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a implements y1.d, m3.d {
        public abstract void z(n nVar, p pVar);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5924a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.f5933m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.f5935o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.f5934n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5924a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f5925q;

        c(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            return k0.this.new c(dVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r5.f(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
        
            return r0;
         */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = n3.b.e()
                int r1 = r4.f5925q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                i3.q.b(r5)
                goto L4b
            L1b:
                i3.q.b(r5)
                x0.k0 r5 = x0.k0.this
                u3.p r5 = x0.k0.w1(r5)
                if (r5 == 0) goto L3a
                x0.k0 r5 = x0.k0.this
                u3.p r5 = x0.k0.w1(r5)
                v3.n.b(r5)
                x0.k0 r1 = x0.k0.this
                r4.f5925q = r3
                java.lang.Object r5 = r5.f(r1, r4)
                if (r5 != r0) goto L4b
                goto L4a
            L3a:
                x0.k0 r5 = x0.k0.this
                androidx.compose.ui.input.pointer.PointerInputEventHandler r5 = r5.y1()
                x0.k0 r1 = x0.k0.this
                r4.f5925q = r2
                java.lang.Object r5 = r5.invoke(r1, r4)
                if (r5 != r0) goto L4b
            L4a:
                return r0
            L4b:
                i3.x r5 = i3.x.f2830a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: x0.k0.c.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(c4.g0 g0Var, m3.d dVar) {
            return ((c) o(g0Var, dVar)).r(i3.x.f2830a);
        }
    }

    public k0(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.A = obj;
        this.B = obj2;
        this.C = objArr;
        this.E = pointerInputEventHandler;
        x.c cVar = new x.c(new a[16], 0);
        this.H = cVar;
        this.I = cVar;
        this.J = new x.c(new a[16], 0);
        this.L = y1.q.f6141b.a();
    }

    private final void x1(n nVar, p pVar) {
        synchronized (this.I) {
            x.c cVar = this.J;
            cVar.e(cVar.k(), this.H);
        }
        try {
            int i5 = b.f5924a[pVar.ordinal()];
            if (i5 == 1 || i5 == 2) {
                x.c cVar2 = this.J;
                Object[] objArr = cVar2.f5856m;
                int iK = cVar2.k();
                for (int i6 = 0; i6 < iK; i6++) {
                    ((a) objArr[i6]).z(nVar, pVar);
                }
            } else {
                if (i5 != 3) {
                    throw new i3.l();
                }
                x.c cVar3 = this.J;
                int iK2 = cVar3.k() - 1;
                Object[] objArr2 = cVar3.f5856m;
                if (iK2 < objArr2.length) {
                    while (iK2 >= 0) {
                        ((a) objArr2[iK2]).z(nVar, pVar);
                        iK2--;
                    }
                }
            }
            this.J.h();
        } catch (Throwable th) {
            this.J.h();
            throw th;
        }
    }

    @Override // d1.q1
    public void B0() {
        n nVar = this.K;
        if (nVar == null) {
            return;
        }
        List listB = nVar.b();
        int size = listB.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (((w) listB.get(i5)).g()) {
                List listB2 = nVar.b();
                ArrayList arrayList = new ArrayList(listB2.size());
                int size2 = listB2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    w wVar = (w) listB2.get(i6);
                    arrayList.add(new w(wVar.e(), wVar.l(), wVar.f(), false, wVar.h(), wVar.l(), wVar.f(), wVar.g(), wVar.g(), wVar.k(), 0L, 1024, (v3.h) null));
                }
                n nVar2 = new n(arrayList);
                this.G = nVar2;
                x1(nVar2, p.f5933m);
                x1(nVar2, p.f5934n);
                x1(nVar2, p.f5935o);
                this.K = null;
                return;
            }
        }
    }

    @Override // d1.q1
    public void I(n nVar, p pVar, long j5) {
        this.L = j5;
        if (pVar == p.f5933m) {
            this.G = nVar;
        }
        if (this.F == null) {
            this.F = c4.i.b(V0(), null, c4.i0.f1436p, new c(null), 1, null);
        }
        x1(nVar, pVar);
        List listB = nVar.b();
        int size = listB.size();
        boolean z4 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                z4 = true;
                break;
            } else if (!o.b((w) listB.get(i5))) {
                break;
            } else {
                i5++;
            }
        }
        if (z4) {
            nVar = null;
        }
        this.K = nVar;
    }

    @Override // y1.k
    public float J() {
        return d1.k.j(this).Q().J();
    }

    @Override // x0.j0
    public void Q0() {
        k1 k1Var = this.F;
        if (k1Var != null) {
            k1Var.c(new c0());
            this.F = null;
        }
    }

    @Override // i0.k.c
    public void g1() {
        Q0();
        super.g1();
    }

    @Override // y1.d
    public float getDensity() {
        return d1.k.j(this).Q().getDensity();
    }

    @Override // d1.q1
    public void w0() {
        Q0();
    }

    public PointerInputEventHandler y1() {
        return this.E;
    }

    @Override // d1.j
    public void z() {
        Q0();
    }

    public final void z1(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        boolean z4 = !v3.n.a(this.A, obj);
        this.A = obj;
        if (!v3.n.a(this.B, obj2)) {
            z4 = true;
        }
        this.B = obj2;
        Object[] objArr2 = this.C;
        if (objArr2 != null && objArr == null) {
            z4 = true;
        }
        if (objArr2 == null && objArr != null) {
            z4 = true;
        }
        if (objArr2 != null && objArr != null && !Arrays.equals(objArr, objArr2)) {
            z4 = true;
        }
        this.C = objArr;
        if (y1().getClass() == pointerInputEventHandler.getClass() ? z4 : true) {
            Q0();
        }
        this.E = pointerInputEventHandler;
    }
}
