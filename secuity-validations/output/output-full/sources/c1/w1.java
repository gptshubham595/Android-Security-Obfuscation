package c1;

import android.os.Build;
import android.view.ViewParent;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class w1 implements b1.q1 {

    /* renamed from: d, reason: collision with root package name */
    public q0.b f928d;

    /* renamed from: e, reason: collision with root package name */
    public final n0.n f929e;

    /* renamed from: f, reason: collision with root package name */
    public final w f930f;

    /* renamed from: g, reason: collision with root package name */
    public o3.e f931g;

    /* renamed from: h, reason: collision with root package name */
    public o3.a f932h;

    /* renamed from: i, reason: collision with root package name */
    public long f933i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f934j;

    /* renamed from: l, reason: collision with root package name */
    public float[] f936l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f937m;

    /* renamed from: q, reason: collision with root package name */
    public int f941q;

    /* renamed from: s, reason: collision with root package name */
    public n0.t f943s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f944t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f945u;

    /* renamed from: w, reason: collision with root package name */
    public boolean f947w;

    /* renamed from: k, reason: collision with root package name */
    public final float[] f935k = n0.v.f();

    /* renamed from: n, reason: collision with root package name */
    public w1.c f938n = new w1.d(1.0f, 1.0f);

    /* renamed from: o, reason: collision with root package name */
    public w1.i f939o = w1.i.f3639d;

    /* renamed from: p, reason: collision with root package name */
    public final p0.b f940p = new p0.b();

    /* renamed from: r, reason: collision with root package name */
    public long f942r = n0.a0.f2250a;

    /* renamed from: v, reason: collision with root package name */
    public boolean f946v = true;

    /* renamed from: x, reason: collision with root package name */
    public final b1.a f948x = new b1.a(8, this);

    public w1(q0.b bVar, n0.n nVar, w wVar, o3.e eVar, o3.a aVar) {
        this.f928d = bVar;
        this.f929e = nVar;
        this.f930f = wVar;
        this.f931g = eVar;
        this.f932h = aVar;
        long j4 = Integer.MAX_VALUE;
        this.f933i = (j4 & 4294967295L) | (j4 << 32);
    }

    public final float[] a() {
        float[] fArrF = this.f936l;
        if (fArrF == null) {
            fArrF = n0.v.f();
            this.f936l = fArrF;
        }
        if (this.f945u) {
            this.f945u = false;
            float[] fArrB = b();
            if (this.f946v) {
                return fArrB;
            }
            if (!k0.n(fArrB, fArrF)) {
                fArrF[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrF[0])) {
            return null;
        }
        return fArrF;
    }

    public final float[] b() {
        boolean z4 = this.f944t;
        float[] fArr = this.f935k;
        if (z4) {
            q0.b bVar = this.f928d;
            long jFloatToRawIntBits = bVar.f2564v;
            q0.d dVar = bVar.f2543a;
            if ((9223372034707292159L & jFloatToRawIntBits) == 9205357640488583168L) {
                long jZ = o1.b.z(this.f933i);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jZ >> 32)) / 2.0f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jZ & 4294967295L)) / 2.0f;
                jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
            }
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            float fI = dVar.I();
            float fN = dVar.n();
            float fM = dVar.M();
            float fQ = dVar.q();
            float fD = dVar.D();
            float fH = dVar.h();
            float fY = dVar.y();
            double d5 = fM * 0.017453292519943295d;
            float fSin = (float) Math.sin(d5);
            float fCos = (float) Math.cos(d5);
            float f4 = -fSin;
            float f5 = (fN * fCos) - (1.0f * fSin);
            float f6 = (1.0f * fCos) + (fN * fSin);
            double d6 = fQ * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d6);
            float fCos2 = (float) Math.cos(d6);
            float f7 = -fSin2;
            float f8 = fSin * fSin2;
            float f9 = fSin * fCos2;
            float f10 = fCos * fSin2;
            float f11 = fCos * fCos2;
            float f12 = (f6 * fSin2) + (fI * fCos2);
            float f13 = (f6 * fCos2) + ((-fI) * fSin2);
            double d7 = fD * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d7);
            float fCos3 = (float) Math.cos(d7);
            float f14 = -fSin3;
            float f15 = (fCos3 * f8) + (f14 * fCos2);
            float f16 = ((f8 * fSin3) + (fCos2 * fCos3)) * fH;
            float f17 = fSin3 * fCos * fH;
            float f18 = ((fSin3 * f9) + (fCos3 * f7)) * fH;
            float f19 = f15 * fY;
            float f20 = fCos * fCos3 * fY;
            float f21 = ((fCos3 * f9) + (f14 * f7)) * fY;
            float f22 = f10 * 1.0f;
            float f23 = f4 * 1.0f;
            float f24 = f11 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f16;
                fArr[1] = f17;
                fArr[2] = f18;
                fArr[3] = 0.0f;
                fArr[4] = f19;
                fArr[5] = f20;
                fArr[6] = f21;
                fArr[7] = 0.0f;
                fArr[8] = f22;
                fArr[9] = f23;
                fArr[10] = f24;
                fArr[11] = 0.0f;
                float f25 = -fIntBitsToFloat3;
                fArr[12] = ((f16 * f25) - (fIntBitsToFloat4 * f19)) + f12 + fIntBitsToFloat3;
                fArr[13] = ((f17 * f25) - (fIntBitsToFloat4 * f20)) + f5 + fIntBitsToFloat4;
                fArr[14] = ((f25 * f18) - (fIntBitsToFloat4 * f21)) + f13;
                fArr[15] = 1.0f;
            }
            this.f944t = false;
            this.f946v = n0.v.h(fArr);
        }
        return fArr;
    }

    public final long c(long j4, boolean z4) {
        float[] fArrB;
        if (z4) {
            fArrB = a();
            if (fArrB == null) {
                return 9187343241974906880L;
            }
        } else {
            fArrB = b();
        }
        return this.f946v ? j4 : n0.v.i(fArrB, j4);
    }

    public final void d(long j4) {
        w wVar = this.f930f;
        if (wVar.f881i) {
            wVar.H(-4.0f);
        }
        q0.b bVar = this.f928d;
        if (!o1.b.j(bVar.f2562t, j4)) {
            bVar.f2562t = j4;
            bVar.f2543a.p((int) (j4 >> 32), (int) (j4 & 4294967295L), bVar.f2563u);
        }
        if (Build.VERSION.SDK_INT < 26) {
            wVar.invalidate();
            return;
        }
        ViewParent parent = wVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(wVar, wVar);
        }
    }

    public final void e(long j4) {
        if (o.d.m(j4, this.f933i)) {
            return;
        }
        w wVar = this.f930f;
        if (wVar.f881i) {
            wVar.H(-4.0f);
        }
        this.f933i = j4;
        if (this.f937m || this.f934j) {
            return;
        }
        wVar.invalidate();
        if (true != this.f937m) {
            this.f937m = true;
            wVar.t(this, true);
        }
    }

    public final void f() {
        if (this.f937m) {
            if (this.f942r != n0.a0.f2250a && !o.d.m(this.f928d.f2563u, this.f933i)) {
                q0.b bVar = this.f928d;
                float fA = n0.a0.a(this.f942r) * ((int) (this.f933i >> 32));
                float fB = n0.a0.b(this.f942r) * ((int) (this.f933i & 4294967295L));
                long jFloatToRawIntBits = (Float.floatToRawIntBits(fB) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
                if (!m0.b.a(bVar.f2564v, jFloatToRawIntBits)) {
                    bVar.f2564v = jFloatToRawIntBits;
                    bVar.f2543a.F(jFloatToRawIntBits);
                }
            }
            q0.b bVar2 = this.f928d;
            w1.c cVar = this.f938n;
            w1.i iVar = this.f939o;
            long j4 = this.f933i;
            long j5 = bVar2.f2563u;
            q0.d dVar = bVar2.f2543a;
            if (!o.d.m(j5, j4)) {
                bVar2.f2563u = j4;
                long j6 = bVar2.f2562t;
                dVar.p((int) (j6 >> 32), (int) (4294967295L & j6), j4);
                if (bVar2.f2551i == 9205357640488583168L) {
                    bVar2.f2549g = true;
                    bVar2.a();
                }
            }
            bVar2.f2544b = cVar;
            bVar2.f2545c = iVar;
            bVar2.f2546d = this.f948x;
            dVar.j(cVar, iVar, bVar2, bVar2.f2547e);
            if (this.f937m) {
                this.f937m = false;
                this.f930f.t(this, false);
            }
        }
    }

    @Override // b1.q1
    public final void invalidate() {
        if (this.f937m || this.f934j) {
            return;
        }
        w wVar = this.f930f;
        wVar.invalidate();
        if (true != this.f937m) {
            this.f937m = true;
            wVar.t(this, true);
        }
    }
}
