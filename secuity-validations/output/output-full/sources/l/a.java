package l;

import b1.k;
import b1.k0;
import b1.k1;
import b1.m0;
import b1.m1;
import b1.n;
import c1.f2;
import c1.w;
import h0.l;
import n0.j;
import n0.q;
import n0.r;
import n0.s;
import n0.t;
import n0.v;
import n0.y;
import p0.f;
import p3.g;
import w1.i;
import x.e;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends l implements n, m1 {

    /* renamed from: r, reason: collision with root package name */
    public long f1869r;

    /* renamed from: s, reason: collision with root package name */
    public y f1870s;

    /* renamed from: t, reason: collision with root package name */
    public long f1871t;

    /* renamed from: u, reason: collision with root package name */
    public i f1872u;

    /* renamed from: v, reason: collision with root package name */
    public t f1873v;

    /* renamed from: w, reason: collision with root package name */
    public y f1874w;

    @Override // b1.m1
    public final void M() {
        this.f1871t = 9205357640488583168L;
        this.f1872u = null;
        this.f1873v = null;
        this.f1874w = null;
        b1.l.i(this);
    }

    @Override // b1.n
    public final void e(m0 m0Var) {
        p0.b bVar = m0Var.f452d;
        if (this.f1870s != v.f2279a) {
            p3.n nVar = new p3.n();
            if (bVar.D() == this.f1871t && bVar.f2496d.f2493b == this.f1872u && g.a(this.f1874w, this.f1870s)) {
                t tVar = this.f1873v;
                g.b(tVar);
                nVar.f2530d = tVar;
            } else {
                b1.l.n(this, new f2(nVar, this, m0Var, 1));
            }
            this.f1873v = (t) nVar.f2530d;
            this.f1871t = bVar.D();
            this.f1872u = bVar.f2496d.f2493b;
            this.f1874w = this.f1870s;
            Object obj = nVar.f2530d;
            g.b(obj);
            t tVar2 = (t) obj;
            if (!n0.l.c(this.f1869r, n0.l.f2270f)) {
                long j4 = this.f1869r;
                boolean z4 = tVar2 instanceof r;
                f fVar = f.f2502b;
                if (z4) {
                    m0.c cVar = ((r) tVar2).f2276a;
                    float f4 = cVar.f2137a;
                    float f5 = cVar.f2138b;
                    long jFloatToRawIntBits = (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
                    float f6 = cVar.f2139c - cVar.f2137a;
                    float f7 = cVar.f2140d - cVar.f2138b;
                    m0Var.t(j4, jFloatToRawIntBits, (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L), fVar, 3);
                } else if (tVar2 instanceof s) {
                    s sVar = (s) tVar2;
                    n0.g gVar = sVar.f2278b;
                    if (gVar != null) {
                        m0Var.b(gVar, j4, fVar);
                    } else {
                        m0.d dVar = sVar.f2277a;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f2148h >> 32));
                        float f8 = dVar.f2141a;
                        float f9 = dVar.f2142b;
                        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
                        float fB = dVar.b();
                        float fA = dVar.a();
                        long jFloatToRawIntBits3 = (Float.floatToRawIntBits(fA) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32);
                        long jFloatToRawIntBits4 = (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                        int i4 = (int) (jFloatToRawIntBits2 >> 32);
                        int i5 = (int) (jFloatToRawIntBits2 & 4294967295L);
                        bVar.f2496d.f2494c.d(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32)) + Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L)) + Float.intBitsToFloat(i5), Float.intBitsToFloat((int) (jFloatToRawIntBits4 >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits4 & 4294967295L)), p0.b.a(bVar, j4, fVar, 3));
                    }
                } else {
                    if (!(tVar2 instanceof q)) {
                        throw new d3.d();
                    }
                    m0Var.b(((q) tVar2).f2275a, j4, fVar);
                }
            }
        } else if (!n0.l.c(this.f1869r, n0.l.f2270f)) {
            p0.d.H(m0Var, this.f1869r, 0L, 126);
        }
        p0.b bVar2 = m0Var.f452d;
        j jVarP = bVar2.f2497e.p();
        b1.j jVar = m0Var.f453e;
        if (jVar == null) {
            throw b1.c.d("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        l lVar = (l) jVar;
        l lVarE = lVar.f1354d.f1359i;
        if (lVarE == null || (lVarE.f1357g & 4) == 0) {
            lVarE = null;
        } else {
            while (lVarE != null) {
                int i6 = lVarE.f1356f;
                if ((i6 & 2) != 0) {
                    break;
                } else if ((i6 & 4) != 0) {
                    break;
                } else {
                    lVarE = lVarE.f1359i;
                }
            }
            lVarE = null;
        }
        if (lVarE == null) {
            k1 k1VarO = b1.l.o(jVar, 4);
            if (k1VarO.s0() == lVar.f1354d) {
                k1VarO = k1VarO.f429r;
                g.b(k1VarO);
            }
            k1VarO.I0(jVarP, (q0.b) bVar2.f2497e.f450b);
            return;
        }
        e eVar = null;
        while (lVarE != null) {
            if (lVarE instanceof n) {
                n nVar2 = (n) lVarE;
                q0.b bVar3 = (q0.b) bVar2.f2497e.f450b;
                k1 k1VarO2 = b1.l.o(nVar2, 4);
                long jZ = o1.b.z(k1VarO2.f3855f);
                k0 k0Var = k1VarO2.f428q;
                k0Var.getClass();
                ((w) b1.l.r(k0Var)).getSharedDrawScope().a(jVarP, jZ, k1VarO2, nVar2, bVar3);
            } else if ((lVarE.f1356f & 4) != 0 && (lVarE instanceof k)) {
                int i7 = 0;
                for (l lVar2 = null; lVar2 != null; lVar2 = lVar2.f1359i) {
                    if ((lVar2.f1356f & 4) != 0) {
                        i7++;
                        if (i7 == 1) {
                            lVarE = lVar2;
                        } else {
                            if (eVar == null) {
                                eVar = new e(new l[16]);
                            }
                            if (lVarE != null) {
                                eVar.b(lVarE);
                                lVarE = null;
                            }
                            eVar.b(lVar2);
                        }
                    }
                }
                if (i7 == 1) {
                }
            }
            lVarE = b1.l.e(eVar);
        }
    }
}
