package q0;

import p0.x0;
import p0.z0;
import q0.b;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class l {

    /* renamed from: g, reason: collision with root package name */
    public static final a f4222g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final c f4223a;

    /* renamed from: b, reason: collision with root package name */
    private final c f4224b;

    /* renamed from: c, reason: collision with root package name */
    private final c f4225c;

    /* renamed from: d, reason: collision with root package name */
    private final c f4226d;

    /* renamed from: e, reason: collision with root package name */
    private final int f4227e;

    /* renamed from: f, reason: collision with root package name */
    private final float[] f4228f;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] b(c cVar, c cVar2, int i5) {
            if (!r.e(i5, r.f4250a.a())) {
                return null;
            }
            long jE = cVar.e();
            b.a aVar = q0.b.f4155a;
            boolean zE = q0.b.e(jE, aVar.b());
            boolean zE2 = q0.b.e(cVar2.e(), aVar.b());
            if (zE && zE2) {
                return null;
            }
            if (!zE && !zE2) {
                return null;
            }
            if (!zE) {
                cVar = cVar2;
            }
            v3.n.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            f0 f0Var = (f0) cVar;
            float[] fArrC = zE ? f0Var.B().c() : o.f4233a.c();
            float[] fArrC2 = zE2 ? f0Var.B().c() : o.f4233a.c();
            return new float[]{fArrC[0] / fArrC2[0], fArrC[1] / fArrC2[1], fArrC[2] / fArrC2[2]};
        }

        public final l c(c cVar) {
            return new C0078a(cVar, r.f4250a.c());
        }

        private a() {
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: q0.l$a$a, reason: collision with other inner class name */
        public static final class C0078a extends l {
            C0078a(c cVar, int i5) {
                super(cVar, cVar, i5, null);
            }

            @Override // q0.l
            public long a(long j5) {
                return j5;
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends l {

        /* renamed from: h, reason: collision with root package name */
        private final f0 f4229h;

        /* renamed from: i, reason: collision with root package name */
        private final f0 f4230i;

        /* renamed from: j, reason: collision with root package name */
        private final float[] f4231j;

        public /* synthetic */ b(f0 f0Var, f0 f0Var2, int i5, v3.h hVar) {
            this(f0Var, f0Var2, i5);
        }

        private final float[] b(f0 f0Var, f0 f0Var2, int i5) {
            if (d.f(f0Var.B(), f0Var2.B())) {
                return d.l(f0Var2.x(), f0Var.A());
            }
            float[] fArrA = f0Var.A();
            float[] fArrX = f0Var2.x();
            float[] fArrC = f0Var.B().c();
            float[] fArrC2 = f0Var2.B().c();
            i0 i0VarB = f0Var.B();
            o oVar = o.f4233a;
            if (!d.f(i0VarB, oVar.b())) {
                fArrA = d.l(d.e(q0.a.f4149b.a().b(), fArrC, oVar.f()), f0Var.A());
            }
            if (!d.f(f0Var2.B(), oVar.b())) {
                fArrX = d.k(d.l(d.e(q0.a.f4149b.a().b(), fArrC2, oVar.f()), f0Var2.A()));
            }
            if (r.e(i5, r.f4250a.a())) {
                fArrA = d.m(new float[]{fArrC[0] / fArrC2[0], fArrC[1] / fArrC2[1], fArrC[2] / fArrC2[2]}, fArrA);
            }
            return d.l(fArrX, fArrA);
        }

        @Override // q0.l
        public long a(long j5) {
            float fQ = x0.q(j5);
            float fP = x0.p(j5);
            float fN = x0.n(j5);
            float fM = x0.m(j5);
            float fA = (float) this.f4229h.v().a(fQ);
            float fA2 = (float) this.f4229h.v().a(fP);
            float fA3 = (float) this.f4229h.v().a(fN);
            float[] fArr = this.f4231j;
            return z0.a((float) this.f4230i.y().a((fArr[0] * fA) + (fArr[3] * fA2) + (fArr[6] * fA3)), (float) this.f4230i.y().a((fArr[1] * fA) + (fArr[4] * fA2) + (fArr[7] * fA3)), (float) this.f4230i.y().a((fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3)), fM, this.f4230i);
        }

        private b(f0 f0Var, f0 f0Var2, int i5) {
            super(f0Var, f0Var2, f0Var, f0Var2, i5, null, null);
            this.f4229h = f0Var;
            this.f4230i = f0Var2;
            this.f4231j = b(f0Var, f0Var2, i5);
        }
    }

    public /* synthetic */ l(c cVar, c cVar2, int i5, v3.h hVar) {
        this(cVar, cVar2, i5);
    }

    public long a(long j5) {
        float fQ = x0.q(j5);
        float fP = x0.p(j5);
        float fN = x0.n(j5);
        float fM = x0.m(j5);
        long jH = this.f4225c.h(fQ, fP, fN);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
        float fI = this.f4225c.i(fQ, fP, fN);
        float[] fArr = this.f4228f;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fI *= fArr[2];
        }
        float f5 = fIntBitsToFloat;
        return this.f4226d.j(f5, fIntBitsToFloat2, fI, fM, this.f4224b);
    }

    public /* synthetic */ l(c cVar, c cVar2, c cVar3, c cVar4, int i5, float[] fArr, v3.h hVar) {
        this(cVar, cVar2, cVar3, cVar4, i5, fArr);
    }

    private l(c cVar, c cVar2, c cVar3, c cVar4, int i5, float[] fArr) {
        this.f4223a = cVar;
        this.f4224b = cVar2;
        this.f4225c = cVar3;
        this.f4226d = cVar4;
        this.f4227e = i5;
        this.f4228f = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private l(c cVar, c cVar2, int i5) {
        long jE = cVar.e();
        b.a aVar = q0.b.f4155a;
        this(cVar, cVar2, q0.b.e(jE, aVar.b()) ? d.d(cVar, o.f4233a.b(), null, 2, null) : cVar, q0.b.e(cVar2.e(), aVar.b()) ? d.d(cVar2, o.f4233a.b(), null, 2, null) : cVar2, i5, f4222g.b(cVar, cVar2, i5), null);
    }
}
